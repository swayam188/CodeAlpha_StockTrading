package stocksimulator;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Transaction {
    public enum Type {
        BUY, SELL
    }

    private String symbol;
    private Type type;
    private int quantity;
    private double price;
    private long timestamp;

    public Transaction(String symbol, Type type, int quantity, double price) {
        this.symbol = symbol;
        this.type = type;
        this.quantity = quantity;
        this.price = price;
        this.timestamp = System.currentTimeMillis();
    }

    public Transaction(String symbol, Type type, int quantity, double price, long timestamp) {
        this.symbol = symbol;
        this.type = type;
        this.quantity = quantity;
        this.price = price;
        this.timestamp = timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public Type getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public long getTimestamp() {
        return timestamp;
    }
    
    public double getTotalCost() {
        return price * quantity;
    }

    public String getFormattedDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(new Date(timestamp));
    }

    @Override
    public String toString() {
        return String.format("%s | %-4s | %4d shares @ $%.2f", getFormattedDate(), type, quantity, price);
    }
}
