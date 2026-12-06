# investment_startegy
CS 193 Final Project

# Investment Strategy Simulator

## Project Goal

I am interested in investing and understanding how different investment strategies perform over time. However, manually comparing strategies using historical stock prices is time-consuming. The goal of this project is to build a Java program that simulates different investment strategies using historical stock data and compares their returns and risk.

## Project Description

The Investment Strategy Simulator is a Java command-line program that reads historical stock prices from a CSV file and simulates three investment strategies. It compares their performance using the same historical data and initial investment amount.

## Minimum Viable Product (MVP)

- Read historical stock prices from a CSV file.
- Allow the user to enter an initial investment amount.
- Implement three investment strategies:
  - Buy and Hold: Invest all available capital at the beginning and hold until the end.
  - Dollar-Cost Averaging: Invest equal amounts at regular intervals.
  - Moving Average Trading: Buy and sell based on price crossovers with a moving average.
- Track cash balances, shares, and portfolio values.
- Calculate final portfolio value, percentage return, and maximum drawdown.
- Display a comparison of all three strategies in the terminal.
- Handle invalid inputs and missing data.
- Test investment strategies and calculations using JUnit.

## Future Plans

If time permits, I would like to implement the following features:

- Custom investment intervals.
- Custom moving average periods.
- User-selected historical date ranges.
- Individual transaction history.
- Graphs of portfolio performance over time.
- Export simulation results to a CSV file.
- Include transaction fees in calculations.
- Compare performance across multiple stocks.
- Create a basic Java Swing interface.

## Tech Stack

- **Java:** Primary programming language.
- **java.io:** Reading historical stock data from CSV files.
- **java.util:** Managing data structures, sorting, and user input.
- **java.time:** Handling historical trading dates.
- **JUnit 5:** Testing investment strategies and calculations.
- **IntelliJ IDEA:** Development and debugging.
- **Git and GitHub:** Version control.
- **CSV:** Storage of historical stock prices.

No database or live API is required for the MVP.

## Data Source

Historical stock prices will be obtained from a publicly available dataset, such as Kaggle, and stored locally in CSV files. The program will read trading dates and closing prices from these files.

The specific dataset will be selected and validated before implementation.

## Project Structure

    InvestmentStrategySimulator/
    ├── src/
    ├── tests/
    ├── data/
    ├── docs/
    ├── .gitignore
    └── README.md

- `src/`: Java source code.
- `tests/`: JUnit tests.
- `data/`: Historical stock price CSV files.
- `docs/`: Project planning and design documentation.

## Eisenhower Matrix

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

## Development Milestones

1. Set up the Git repository and development environment.
2. Implement historical stock data loading and validation.
3. Create the portfolio management class.
4. Implement the buy and hold strategy.
5. Implement the dollar-cost averaging strategy.
6. Implement the moving average strategy.
7. Implement performance metric calculations.
8. Build the command-line interface and integrate all components.
9. Complete testing, debugging, and documentation.

Each milestone will correspond to a separate Git commit. Each
component will be tested before moving on to the next milestone.

## Assumptions and Limitations

- Each simulation uses one stock at a time.
- All strategies begin with the same initial investment amount.
- Fractional shares are allowed.
- Transaction fees, taxes, dividends, and interest are excluded.
- Moving average signals are executed on the next available trading day.
- Historical performance does not guarantee future returns.
- The program is intended for educational purposes and does not
  execute real trades.

## Author

Vedika Dangi

Purdue University | CS 193 | Fall 2026