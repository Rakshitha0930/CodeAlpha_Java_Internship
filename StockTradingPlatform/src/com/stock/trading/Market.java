package com.stock.trading;

import java.util.HashMap;
import java.util.Map;

/**
 * Simulates a stock market.
 */
public class Market {
    private Map<String, Stock> availableStocks;

    public Market() {
        this.availableStocks = new HashMap<>();
        initializeMarket();
    }

    private void initializeMarket() {
        availableStocks.put("AAPL", new Stock("AAPL", "Apple Inc.", 150.00));
        availableStocks.put("GOOGL", new Stock("GOOGL", "Alphabet Inc.", 2800.00));
        availableStocks.put("AMZN", new Stock("AMZN", "Amazon.com Inc.", 3400.00));
        availableStocks.put("TSLA", new Stock("TSLA", "Tesla Inc.", 900.00));
        availableStocks.put("MSFT", new Stock("MSFT", "Microsoft Corp.", 300.00));
    }

    public void updateMarketPrices() {
        for (Stock stock : availableStocks.values()) {
            stock.updatePrice();
        }
        System.out.println("\n[Market Update] Stock prices have been updated.");
    }

    public void displayMarket() {
        System.out.println("\n--- Current Market Prices ---");
        for (Stock stock : availableStocks.values()) {
            System.out.println(stock);
        }
    }

    public Stock getStock(String symbol) {
        return availableStocks.get(symbol.toUpperCase());
    }

    public Map<String, Stock> getAvailableStocks() {
        return availableStocks;
    }
}
