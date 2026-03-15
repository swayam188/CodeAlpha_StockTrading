package stocksimulator;

import java.util.ArrayList;
import java.util.List;

public class Stock {
    private String symbol;
    private String name;
    private double currentPrice;
    private double previousPrice;
    private List<Double> priceHistory;

    public Stock(String symbol, String name, double initialPrice) {
        this.symbol = symbol;
        this.name = name;
        this.currentPrice = initialPrice;
        this.previousPrice = initialPrice;
        this.priceHistory = new ArrayList<>();
        this.priceHistory.add(initialPrice);
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public double getPreviousPrice() {
        return previousPrice;
    }
    
    public double getChangePercent() {
        if (previousPrice == 0) return 0.0;
        return ((currentPrice - previousPrice) / previousPrice) * 100;
    }

    public void updatePrice(double newPrice) {
        this.previousPrice = this.currentPrice;
        this.currentPrice = newPrice;
        this.priceHistory.add(newPrice);
        // keep history size manageable
        if (priceHistory.size() > 100) {
            priceHistory.remove(0);
        }
    }

    public List<Double> getPriceHistory() {
        return new ArrayList<>(priceHistory);
    }
    
    @Override
    public String toString() {
        return String.format("%s (%.2f)", symbol, currentPrice);
    }
}
