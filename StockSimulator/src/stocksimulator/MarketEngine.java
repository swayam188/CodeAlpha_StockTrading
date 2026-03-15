package stocksimulator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class MarketEngine implements Runnable {
    private Map<String, Stock> marketStocks;
    private boolean running;
    private Random random;
    private List<MarketUpdateListener> listeners;
    private Thread marketThread;

    public interface MarketUpdateListener {
        void onMarketUpdated();
    }

    public MarketEngine() {
        this.marketStocks = new HashMap<>();
        this.random = new Random();
        this.listeners = new ArrayList<>();
        this.running = false;
        initializeMarket();
    }

    private void initializeMarket() {
        addStock(new Stock("AAPL", "Apple Inc.", 150.00));
        addStock(new Stock("GOOGL", "Alphabet Inc.", 2800.00));
        addStock(new Stock("TSLA", "Tesla, Inc.", 700.00));
        addStock(new Stock("AMZN", "Amazon.com, Inc.", 3300.00));
        addStock(new Stock("MSFT", "Microsoft Corp.", 300.00));
        addStock(new Stock("META", "Meta Platforms", 330.00));
        addStock(new Stock("NVDA", "NVIDIA Corp.", 220.00));
        addStock(new Stock("AMD", "Advanced Micro Devices", 110.00));
        addStock(new Stock("INTC", "Intel Corp.", 55.00));
        addStock(new Stock("NFLX", "Netflix, Inc.", 500.00));
    }

    public void addStock(Stock stock) {
        marketStocks.put(stock.getSymbol(), stock);
    }

    public Stock getStock(String symbol) {
        return marketStocks.get(symbol);
    }

    public List<Stock> getAllStocks() {
        return new ArrayList<>(marketStocks.values());
    }

    public void addMarketUpdateListener(MarketUpdateListener listener) {
        listeners.add(listener);
    }

    public void start() {
        if (!running) {
            running = true;
            marketThread = new Thread(this);
            marketThread.setDaemon(true);
            marketThread.start();
        }
    }

    public void stop() {
        running = false;
        if (marketThread != null) {
            marketThread.interrupt();
        }
    }

    @Override
    public void run() {
        while (running) {
            try {
                // Update every 2 seconds
                Thread.sleep(2000);
                fluctuatePrices();
                notifyListeners();
            } catch (InterruptedException e) {
                // Thread interrupted, exit gracefully
                running = false;
            }
        }
    }

    private void fluctuatePrices() {
        for (Stock stock : marketStocks.values()) {
            double currentPrice = stock.getCurrentPrice();
            
            // Random volatility between -2% and +2% (approximate)
            double volatility = 0.02; 
            
            // Generate a random multiplier between 1 - volatility and 1 + volatility
            double changePercent = (random.nextDouble() * 2 * volatility) - volatility;
            
            // Add some momentum/trend factor occasionally
            if (random.nextDouble() > 0.8) {
               // 20% chance of a steeper drop or spike
               changePercent *= 3.0;
            }

            double newPrice = currentPrice * (1.0 + changePercent);
            
            // Prevent price from going to zero or negative
            if (newPrice < 1.0) {
                newPrice = 1.0 + random.nextDouble() * 5.0; 
            }
            
            // Round to 2 decimal places
            newPrice = Math.round(newPrice * 100.0) / 100.0;
            
            stock.updatePrice(newPrice);
        }
    }

    private void notifyListeners() {
        for (MarketUpdateListener listener : listeners) {
            listener.onMarketUpdated();
        }
    }
}
