package com.stock.trading;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Main application class providing a menu-driven interface.
 */
public class Main {
    private static Map<String, User> users = new HashMap<>();
    private static Market market = new Market();
    private static Scanner scanner = new Scanner(System.in);
    private static final String DATA_FILE = "trading_users.dat";
    private static User loggedInUser = null;

    public static void main(String[] args) {
        loadData();

        boolean running = true;
        while (running) {
            System.out.println("\n======================================");
            System.out.println("  VIRTUAL STOCK TRADING PLATFORM");
            System.out.println("======================================");
            
            if (loggedInUser == null) {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Select an option: ");
                
                int choice = parseInput();
                switch (choice) {
                    case 1:
                        registerUser();
                        break;
                    case 2:
                        loginUser();
                        break;
                    case 3:
                        saveData();
                        running = false;
                        System.out.println("Exiting application.");
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } else {
                System.out.println("Welcome, " + loggedInUser.getUsername() + " | Cash: $" + String.format("%.2f", loggedInUser.getBalance()));
                System.out.println("1. View Market Prices");
                System.out.println("2. Buy Stock");
                System.out.println("3. Sell Stock");
                System.out.println("4. View Portfolio");
                System.out.println("5. View Transaction History");
                System.out.println("6. Logout");
                System.out.print("Select an option: ");

                int choice = parseInput();
                switch (choice) {
                    case 1:
                        market.displayMarket();
                        break;
                    case 2:
                        buyStockFlow();
                        market.updateMarketPrices(); // Simulate time passing
                        break;
                    case 3:
                        sellStockFlow();
                        market.updateMarketPrices(); // Simulate time passing
                        break;
                    case 4:
                        loggedInUser.getPortfolio().displayPortfolio(market, loggedInUser.getBalance());
                        break;
                    case 5:
                        loggedInUser.getPortfolio().displayTransactionHistory();
                        break;
                    case 6:
                        System.out.println("Logging out...");
                        saveData();
                        loggedInUser = null;
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            }
        }
        scanner.close();
    }

    private static int parseInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void registerUser() {
        System.out.print("Enter new username: ");
        String username = scanner.nextLine().trim();
        
        if (users.containsKey(username)) {
            System.out.println("Username already exists.");
            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        System.out.print("Enter initial deposit amount ($): ");
        double balance;
        try {
            balance = Double.parseDouble(scanner.nextLine().trim());
            if (balance < 0) {
                System.out.println("Deposit cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return;
        }

        users.put(username, new User(username, password, balance));
        System.out.println("Registration successful! You can now login.");
    }

    private static void loginUser() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        User user = users.get(username);
        if (user != null && user.verifyPassword(password)) {
            loggedInUser = user;
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    private static void buyStockFlow() {
        System.out.print("Enter stock symbol to buy: ");
        String symbol = scanner.nextLine().trim().toUpperCase();
        
        Stock stock = market.getStock(symbol);
        if (stock == null) {
            System.out.println("Stock not found in market.");
            return;
        }

        System.out.println("Current Price of " + symbol + ": $" + String.format("%.2f", stock.getCurrentPrice()));
        System.out.print("Enter quantity to buy: ");
        int qty = parseInput();
        
        if (qty > 0) {
            loggedInUser.buyStock(stock, qty);
        } else {
            System.out.println("Invalid quantity.");
        }
    }

    private static void sellStockFlow() {
        System.out.print("Enter stock symbol to sell: ");
        String symbol = scanner.nextLine().trim().toUpperCase();
        
        int owned = loggedInUser.getPortfolio().getHoldings().getOrDefault(symbol, 0);
        if (owned == 0) {
            System.out.println("You do not own any shares of " + symbol);
            return;
        }
        
        Stock stock = market.getStock(symbol);
        if (stock == null) {
            System.out.println("Stock not found in market anymore.");
            return;
        }

        System.out.println("You own " + owned + " shares of " + symbol);
        System.out.println("Current Market Price: $" + String.format("%.2f", stock.getCurrentPrice()));
        System.out.print("Enter quantity to sell: ");
        int qty = parseInput();

        if (qty > 0) {
            loggedInUser.sellStock(stock, qty);
        } else {
            System.out.println("Invalid quantity.");
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadData() {
        System.out.println("Loading user data...");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            Object obj = ois.readObject();
            if (obj instanceof Map) {
                users = (Map<String, User>) obj;
                System.out.println("Data successfully loaded.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("No previous data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    private static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(users);
            System.out.println("User data successfully saved.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}
