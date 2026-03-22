# Virtual Stock Trading Platform

A comprehensive, console-based Java application simulating a stock trading market environment. It supports multiple users creating accounts, managing portfolios, and executing trades against live, fluctuating stock prices.

## Key Features

- **Market Simulation:** Simulates realistic stock price fluctuations using randomized percentage changes every time an action is taken.
- **User Accounts:** Supports multi-user registration and login with a virtual cash balance tracking system.
- **Portfolio Management:** Tracks bought shares in a portfolio and calculates live total equity and holdings value.
- **Buy and Sell Operations:** Enables users to purchase and sell shares against the live market price, validating transactions against their cash balance or current stock holdings.
- **Transaction History:** Logs every individual buy and sell operation (including timestamp, stock symbol, quantity, and execution price).
- **Data Persistence:** Automatically serializes user data (`trading_users.dat`) to ensure all account balances and portfolios persist between sessions.

## Folder Structure

- `src/com/stock/trading/`: Contains the `.java` source code files.
  - `Stock.java`: Contains stock symbols, company names, current prices, and fluctuation logic.
  - `Market.java`: Pre-populates a list of dummy stocks (like AAPL, GOOGL) and manages their lifecycle/updates.
  - `Transaction.java`: Represents a single atomic Buy/Sell log.
  - `Portfolio.java`: Tracks holdings (`HashMap`) and logs transaction history (`ArrayList`).
  - `User.java`: The account holder; interacts directly with stock purchases and manages user cash balance.
  - `Main.java`: Handles the CLI menu and authentication flow.
- `bin/`: Contains the compiled `.class` files.

## How to Compile & Run

### Prerequisites
Make sure you have the Java Development Kit (JDK) installed and configured in your system's PATH.

### Step 1: Compilation
Open your terminal, navigate to this project's root folder, and compile the code into the `bin/` directory:

```bash
mkdir -p bin
javac -d bin src/com/stock/trading/*.java
```

### Step 2: Execution
Execute the `Main` application from the `bin/` directory:

```bash
java -cp bin com.stock.trading.Main
```

## Technologies Used
- Java (Core concepts: OOP Encapsulation, Multi-Class Relationships, HashMaps, Enums, File I/O Serialization)
