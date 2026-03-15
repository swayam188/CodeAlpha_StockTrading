package stocksimulator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Portfolio {
    private double cashBalance;
    private double initialBalance;
    private Map<String, Integer> ownedStocks;
    private List<Transaction> transactionHistory;

    public Portfolio(double initialBalance) {
        this.cashBalance = initialBalance;
        this.initialBalance = initialBalance;
        this.ownedStocks = new HashMap<>();
        this.transactionHistory = new ArrayList<>();
    }

    public double getCashBalance() {
        return cashBalance;
    }

    public void setCashBalance(double cashBalance) {
        this.cashBalance = cashBalance;
    }

    public double getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(double initialBalance) {
        this.initialBalance = initialBalance;
    }

    public Map<String, Integer> getOwnedStocks() {
        return new HashMap<>(ownedStocks);
    }
    
    public void setOwnedStocks(Map<String, Integer> stocks) {
        this.ownedStocks = new HashMap<>(stocks);
    }

    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }

    public void setTransactionHistory(List<Transaction> history) {
        this.transactionHistory = new ArrayList<>(history);
    }

    public boolean buyStock(Stock stock, int quantity) {
        if (quantity <= 0) return false;
        double cost = stock.getCurrentPrice() * quantity;
        if (cashBalance >= cost) {
            cashBalance -= cost;
            ownedStocks.put(stock.getSymbol(), ownedStocks.getOrDefault(stock.getSymbol(), 0) + quantity);
            transactionHistory.add(new Transaction(stock.getSymbol(), Transaction.Type.BUY, quantity, stock.getCurrentPrice()));
            return true;
        }
        return false;
    }

    public boolean sellStock(Stock stock, int quantity) {
        if (quantity <= 0) return false;
        int currentOwned = ownedStocks.getOrDefault(stock.getSymbol(), 0);
        if (currentOwned >= quantity) {
            double revenue = stock.getCurrentPrice() * quantity;
            cashBalance += revenue;
            if (currentOwned == quantity) {
                ownedStocks.remove(stock.getSymbol());
            } else {
                ownedStocks.put(stock.getSymbol(), currentOwned - quantity);
            }
            transactionHistory.add(new Transaction(stock.getSymbol(), Transaction.Type.SELL, quantity, stock.getCurrentPrice()));
            return true;
        }
        return false;
    }

    // Pass the current market engine to evaluate the real-time value
    public double getTotalValue(MarketEngine marketEngine) {
        double total = cashBalance;
        for (Map.Entry<String, Integer> entry : ownedStocks.entrySet()) {
            Stock stock = marketEngine.getStock(entry.getKey());
            if (stock != null) {
                total += stock.getCurrentPrice() * entry.getValue();
            }
        }
        return total;
    }

    public double getROI(MarketEngine marketEngine) {
        double currentTotal = getTotalValue(marketEngine);
        return ((currentTotal - initialBalance) / initialBalance) * 100.0;
    }
}
