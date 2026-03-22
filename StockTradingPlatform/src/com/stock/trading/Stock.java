package com.stock.trading;

import java.io.Serializable;
import java.util.Random;

/**
 * Represents a stock in the market.
 */
public class Stock implements Serializable {
    private static final long serialVersionUID = 1L;
    private String symbol;
    private String companyName;
    private double currentPrice;

    public Stock(String symbol, String companyName, double initialPrice) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.currentPrice = initialPrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    /**
     * Simulates a market price update by randomly fluctuating the price by -5% to +5%.
     */
    public void updatePrice() {
        Random random = new Random();
        double fluctuationPercentage = -0.05 + (0.10 * random.nextDouble());
        this.currentPrice += this.currentPrice * fluctuationPercentage;
        // Keep price bounded to >= 0.01
        if (this.currentPrice < 0.01) {
            this.currentPrice = 0.01;
        }
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-20s | $%.2f", symbol, companyName, currentPrice);
    }
}
