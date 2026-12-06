# Investment Strategy Simulator

A Java command-line application that compares investment
strategies using historical stock market data.

CS 193 Final Project | Vedika Dangi

## The Problem

I am interested in investing and understanding how different
investment strategies perform over time. However, manually
comparing strategies using historical stock prices is
time-consuming and makes it difficult to evaluate their
performance under different market conditions.

This project allows users to compare investment strategies
using the same historical data and initial capital while
evaluating both returns and risk.

## How It Works

The program reads historical stock prices from a CSV file
and accepts an initial investment amount, an investment
interval, and a moving average period from the user.

It then runs three investment strategies independently:

- **Buy and Hold:** Invest the entire initial investment
  on the first trading day and hold until the end.
- **Dollar-Cost Averaging:** Divide the initial investment
  into equal purchases made at regular trading intervals.
- **Moving Average Trading:** Buy when the previous closing
  price is above its moving average and sell when it is
  below its moving average.

Each strategy maintains its own portfolio and records its
daily portfolio values.

The program compares the strategies using three metrics:

- Final portfolio value
- Total percentage return
- Maximum drawdown

### System Diagram

```mermaid
flowchart TD
    A([START: Main.java])
    B[Command-Line Interface]
    C[(Historical CSV Files)]
    D[StockDataLoader.java]
    E[StockData.java]
    F[InvestmentSimulator.java]
    G[Strategy Interface]
    H[BuyAndHold.java]
    I[DollarCostAveraging.java]
    J[MovingAverage.java]
    K[Portfolio.java]
    L[PerformanceMetrics.java]
    M([END: Display Results])

    A -->|Launch program| B
    B -->|CSV file path| D
    C -->|Historical prices| D
    D -->|Create stock records| E
    E -->|Chronological stock data| F
    B -->|Investment amount and parameters| F
    F -->|Run strategies| G
    G -->|Execute| H
    G -->|Execute| I
    G -->|Execute| J
    H -->|Purchase shares| K
    I -->|Periodic purchases| K
    J -->|Buy and sell shares| K
    K -->|Portfolio values| H
    K -->|Portfolio values| I
    K -->|Portfolio values| J
    H -->|Daily values| F
    I -->|Daily values| F
    J -->|Daily values| F
    F -->|Daily values and initial capital| L
    L -->|Performance metrics| F
    F -->|Display comparison| M
```

Each strategy creates a separate Portfolio object so that
all strategies begin with the same initial investment
and operate independently.

## Tech Stack

- **Java:** Primary programming language.
- **java.io:** Reading historical CSV files.
- **java.util:** Managing data structures, sorting,
  and user input.
- **java.time:** Handling historical trading dates.
- **IntelliJ IDEA:** Development and debugging.
- **Git and GitHub:** Version control.
- **CSV:** Local historical stock data storage.
- **Mermaid:** System architecture diagram.

No external libraries, databases, API keys, or live
internet connections are required to run the simulator.

## Setup Instructions

### 1. Install Java and Git

Install Java Development Kit (JDK 8 or newer) and Git
if they are not already installed.

Java: https://www.oracle.com/java/technologies/downloads/

Git: https://git-scm.com/downloads

Verify that both are installed:

```bash
java -version
javac -version
git --version
```

### 2. Clone the Repository

```bash
git clone https://github.com/vdangi283/investment_startegy.git
cd investment_startegy
```

### 3. Compile the Program

```bash
mkdir -p out
javac -d out src/*.java
```

### 4. Run the Program

```bash
java -cp out Main
```

### 5. Enter Simulation Parameters

The program will ask for:

1. Historical stock CSV file path.
2. Initial investment amount.
3. Dollar-cost averaging investment interval.
4. Moving average period.

Both the investment interval and moving average period
are measured in trading days.

Press Enter at the CSV file path prompt to use the
default sample dataset.

## Example Usage

Using the synthetic sample dataset:

### Example Input

```text
Enter CSV file path: data/sample_prices.csv
Enter initial investment: $10000
Enter investment interval (trading days): 5
Enter moving average period (trading days): 3
```

### Example Output

```text
===== Strategy Comparison =====

Buy and Hold
------------------------------
Final portfolio value: $11000.00
Total return: 10.00%
Maximum drawdown: 9.52%

Dollar-Cost Averaging (5 days)
------------------------------
Final portfolio value: $11289.47
Total return: 12.89%
Maximum drawdown: 4.88%

Moving Average (3 days)
------------------------------
Final portfolio value: $10063.48
Total return: 0.63%
Maximum drawdown: 4.85%
```

To run a simulation using historical Apple stock prices,
enter `data/AAPL.csv` as the file path.

## Historical Data

Historical stock prices were obtained from the Stock
Market Dataset on Kaggle:

https://www.kaggle.com/datasets/jacksoncrow/stock-market-dataset

The program supports both simplified CSV files containing
Date and Close columns and historical datasets containing
additional columns.

Adjusted closing prices are preferred when available
because they account for historical stock splits and
dividend adjustments.

### Available Datasets

| File | Company |
| --- | --- |
| data/AAPL.csv | Apple |
| data/KO.csv | Coca-Cola |
| data/NVDA.csv | NVIDIA |
| data/TSLA.csv | Tesla |
| data/sample_prices.csv | Synthetic sample data |

## Project Structure

    investment_startegy/
    ├── data/
    │   ├── AAPL.csv
    │   ├── KO.csv
    │   ├── NVDA.csv
    │   ├── TSLA.csv
    │   └── sample_prices.csv
    ├── src/
    │   ├── Main.java
    │   ├── StockData.java
    │   ├── StockDataLoader.java
    │   ├── Portfolio.java
    │   ├── Strategy.java
    │   ├── BuyAndHold.java
    │   ├── DollarCostAveraging.java
    │   ├── MovingAverage.java
    │   ├── InvestmentSimulator.java
    │   └── PerformanceMetrics.java
    └── README.md

## Roadmap

### Completed MVP Features

- [x] Read historical stock prices from CSV files.
- [x] Validate and chronologically sort stock data.
- [x] Implement portfolio management.
- [x] Support fractional share purchases.
- [x] Implement buy and hold.
- [x] Implement dollar-cost averaging.
- [x] Implement moving average trading.
- [x] Track daily portfolio values.
- [x] Calculate final portfolio value.
- [x] Calculate percentage returns.
- [x] Calculate maximum drawdown.
- [x] Build a command-line interface.
- [x] Handle invalid inputs and missing files.
- [x] Include real historical stock datasets.
- [x] Support multiple CSV column formats.

### Completed Schedule Features

- [x] Custom investment intervals.
- [x] Custom moving average periods.

Both features were implemented on the
`custom-strategy-parameters` branch and merged into `main`.

### Future Features

- [ ] User-selected historical date ranges.
- [ ] Individual transaction history.
- [ ] Graphs of portfolio performance over time.
- [ ] Export simulation results to CSV.
- [ ] Include transaction fees.
- [ ] Compare performance across multiple stocks.
- [ ] Create a basic Java Swing interface.

## Eisenhower Matrix

The following matrix represents the original project plan.

| Do | Schedule |
| --- | --- |
| Read historical CSV data | Custom investment intervals |
| Implement three investment strategies | Custom moving average periods |
| Track portfolio balances | Select historical date ranges |
| Calculate performance metrics | Track individual transactions |
| Display strategy comparison | Graph portfolio performance |
| Handle invalid inputs | Export results to CSV |
| Test strategy calculations | Include transaction fees |
| Accept initial investment amount | Compare multiple stocks |
| | Create a Swing interface |

| Delegate | Delete |
| --- | --- |
| Obtain data from public datasets | Real-time market data |
| Use Java date-handling libraries | AI-powered stock predictions |
| Use JUnit for testing | Automated real-money trading |
| Use Java sorting utilities | Brokerage account integration |
| Use GitHub for version control | User accounts and authentication |
| | Cloud databases |
| | Mobile application |
| | News sentiment analysis |
| | Complex portfolio optimization |
| | Options and cryptocurrency trading |

## Changes from Original Design

- Expanded CSV support to accommodate real historical
  stock datasets.
- Used adjusted closing prices when available.
- Implemented customizable investment intervals and
  moving average periods as stretch features.
- Combined related strategy and performance metric
  milestones into one Git commit.
- Replaced planned automated JUnit testing with
  manual testing.

## Assumptions and Limitations

- Each simulation uses one stock at a time.
- All strategies begin with the same initial capital.
- Fractional shares are allowed.
- Transaction fees, taxes, and cash interest are excluded.
- Dividends are not modeled as separate cash payments.
- Moving average decisions use the previous trading day's
  signal to avoid look-ahead bias.
- Historical performance does not guarantee future returns.
- The program is intended for educational purposes and
  does not execute real trades.

## Demo

Video walkthrough: [Watch the demo](https://youtu.be/kieWD7ymYts)

## Author

Vedika Dangi

Purdue University | CS 19300 | Fall 2026