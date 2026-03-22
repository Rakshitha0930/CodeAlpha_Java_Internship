package com.stock.trading;

import java.io.Serializable;

/**
 * Represents a user of the trading platform.
 */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String username;
    private String password; // In a real app, hash this!
    private double balance;
    private Portfolio portfolio;

    public User(String username, String password, double initialBalance) {
        this.username = username;
        this.password = password;
        this.balance = initialBalance;
        this.portfolio = new Portfolio();
    }

    public String getUsername() {
        return username;
    }

    public boolean verifyPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    public double getBalance() {
        return balance;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public boolean buyStock(Stock stock, int quantity) {
        if (stock == null || quantity <= 0) return false;
        
        double totalCost = stock.getCurrentPrice() * quantity;
        if (balance >= totalCost) {
            balance -= totalCost;
            portfolio.addStock(stock.getSymbol(), quantity);
            portfolio.addTransaction(new Transaction(stock.getSymbol(), Transaction.Type.BUY, quantity, stock.getCurrentPrice()));
            System.out.println("Successfully bought " + quantity + " shares of " + stock.getSymbol() + " for $" + String.format("%.2f", totalCost));
            return true;
        } else {
            System.out.println("Insufficient funds to buy " + quantity + " shares of " + stock.getSymbol());
            return false;
        }
    }

    public boolean sellStock(Stock stock, int quantity) {
        if (stock == null || quantity <= 0) return false;

        int currentOwning = portfolio.getHoldings().getOrDefault(stock.getSymbol(), 0);
        if (currentOwning >= quantity) {
            double totalRevenue = stock.getCurrentPrice() * quantity;
            balance += totalRevenue;
            portfolio.removeStock(stock.getSymbol(), quantity);
            portfolio.addTransaction(new Transaction(stock.getSymbol(), Transaction.Type.SELL, quantity, stock.getCurrentPrice()));
            System.out.println("Successfully sold " + quantity + " shares of " + stock.getSymbol() + " for $" + String.format("%.2f", totalRevenue));
            return true;
        } else {
            System.out.println("You do not own enough shares of " + stock.getSymbol() + " to sell.");
            return false;
        }
    }
}
