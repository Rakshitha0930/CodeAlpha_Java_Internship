package com.stock.trading;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single buy or sell transaction.
 */
public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Type {
        BUY, SELL
    }

    private String timestamp;
    private String stockSymbol;
    private Type type;
    private int quantity;
    private double priceAtTransaction;

    public Transaction(String stockSymbol, Type type, int quantity, double priceAtTransaction) {
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.stockSymbol = stockSymbol;
        this.type = type;
        this.quantity = quantity;
        this.priceAtTransaction = priceAtTransaction;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-4s | %-6s | Qty: %-4d | Price: $%.2f | Total: $%.2f", 
            timestamp, type, stockSymbol, quantity, priceAtTransaction, (quantity * priceAtTransaction));
    }
}
