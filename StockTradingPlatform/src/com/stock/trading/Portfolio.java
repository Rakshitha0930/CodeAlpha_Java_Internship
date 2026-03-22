package com.stock.trading;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages user's holdings and transaction history.
 */
public class Portfolio implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Maps stock symbol to quantity
    private Map<String, Integer> holdings;
    private List<Transaction> transactionHistory;

    public Portfolio() {
        this.holdings = new HashMap<>();
        this.transactionHistory = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        transactionHistory.add(transaction);
    }

    public void addStock(String symbol, int quantity) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + quantity);
    }

    public void removeStock(String symbol, int quantity) {
        if (holdings.containsKey(symbol)) {
            int currentQty = holdings.get(symbol);
            if (currentQty > quantity) {
                holdings.put(symbol, currentQty - quantity);
            } else {
                holdings.remove(symbol);
            }
        }
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void displayPortfolio(Market market, double currentBalance) {
        System.out.println("\n--- My Portfolio ---");
        System.out.printf("Available Cash Balance: $%.2f\n", currentBalance);
        System.out.println("\nHoldings:");
        
        if (holdings.isEmpty()) {
            System.out.println("No stocks currently owned.");
        } else {
            double totalHoldingsValue = 0;
            System.out.printf("%-6s | %-10s | %-12s | %-12s\n", "SYMBOL", "QUANTITY", "CURRENT P.", "TOTAL VAL.");
            for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
                String symbol = entry.getKey();
                int qty = entry.getValue();
                Stock stock = market.getStock(symbol);
                if (stock != null) {
                    double currentPrice = stock.getCurrentPrice();
                    double totalValue = currentPrice * qty;
                    totalHoldingsValue += totalValue;
                    System.out.printf("%-6s | %-10d | $%-11.2f | $%-11.2f\n", symbol, qty, currentPrice, totalValue);
                }
            }
            System.out.println("-".repeat(50));
            System.out.printf("Total Holdings Value: $%.2f\n", totalHoldingsValue);
            System.out.printf("Total Portfolio Value (Cash + Holdings): $%.2f\n", (currentBalance + totalHoldingsValue));
        }
    }

    public void displayTransactionHistory() {
        System.out.println("\n--- Transaction History ---");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
    }
}
