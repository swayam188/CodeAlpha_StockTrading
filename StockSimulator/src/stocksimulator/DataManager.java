package stocksimulator;

import java.io.*;
import java.util.*;

public class DataManager {
    private static final String PORTFOLIO_FILE = "portfolio_data.csv";
    private static final String TRANSACTIONS_FILE = "transactions_data.csv";
    private static final double DEFAULT_INITIAL_BALANCE = 100000.0;

    public void savePortfolio(Portfolio portfolio) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PORTFOLIO_FILE))) {
            // Write cash balance and initial balance
            writer.println("BALANCE," + portfolio.getCashBalance() + "," + portfolio.getInitialBalance());
            
            // Write owned stocks
            for (Map.Entry<String, Integer> entry : portfolio.getOwnedStocks().entrySet()) {
                writer.println("STOCK," + entry.getKey() + "," + entry.getValue());
            }
        } catch (IOException e) {
            System.err.println("Error saving portfolio: " + e.getMessage());
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(TRANSACTIONS_FILE))) {
            for (Transaction t : portfolio.getTransactionHistory()) {
                writer.println(t.getSymbol() + "," + t.getType() + "," + t.getQuantity() + "," + t.getPrice() + "," + t.getTimestamp());
            }
        } catch (IOException e) {
            System.err.println("Error saving transactions: " + e.getMessage());
        }
    }

    public Portfolio loadPortfolio() {
        Portfolio portfolio = null;
        File pFile = new File(PORTFOLIO_FILE);
        
        if (!pFile.exists()) {
            // New user, return default portfolio
            return new Portfolio(DEFAULT_INITIAL_BALANCE);
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(pFile))) {
            String line;
            Map<String, Integer> ownedStocks = new HashMap<>();
            double cashBalance = DEFAULT_INITIAL_BALANCE;
            double initialBalance = DEFAULT_INITIAL_BALANCE;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[0].equals("BALANCE")) {
                    cashBalance = Double.parseDouble(parts[1]);
                    initialBalance = Double.parseDouble(parts[2]);
                    portfolio = new Portfolio(initialBalance);
                    portfolio.setCashBalance(cashBalance);
                } else if (parts.length >= 3 && parts[0].equals("STOCK")) {
                    ownedStocks.put(parts[1], Integer.parseInt(parts[2]));
                }
            }
            if (portfolio == null) {
                portfolio = new Portfolio(DEFAULT_INITIAL_BALANCE);
            }
            portfolio.setOwnedStocks(ownedStocks);

        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading portfolio: " + e.getMessage());
            return new Portfolio(DEFAULT_INITIAL_BALANCE);
        }

        File tFile = new File(TRANSACTIONS_FILE);
        List<Transaction> history = new ArrayList<>();
        if (tFile.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(tFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 5) {
                        String symbol = parts[0];
                        Transaction.Type type = Transaction.Type.valueOf(parts[1]);
                        int quantity = Integer.parseInt(parts[2]);
                        double price = Double.parseDouble(parts[3]);
                        long timestamp = Long.parseLong(parts[4]);
                        history.add(new Transaction(symbol, type, quantity, price, timestamp));
                    }
                }
            } catch (IOException | IllegalArgumentException e) {
                 System.err.println("Error loading transactions: " + e.getMessage());
            }
        }
        portfolio.setTransactionHistory(history);

        return portfolio;
    }
}
