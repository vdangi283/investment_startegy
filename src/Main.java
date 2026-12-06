import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Investment Strategy Simulator =====");
        System.out.print("Enter CSV file path: ");

        if (!scanner.hasNextLine()) {
            System.out.println("No file path provided.");
            scanner.close();
            return;
        }

        String filePath = scanner.nextLine().trim();

        if (filePath.isEmpty()) {
            filePath = "data/sample_prices.csv";
        }

        try {
            ArrayList<StockData> prices =
                    StockDataLoader.loadStockPrices(filePath);

            System.out.println("Trading days loaded: " + prices.size());
            System.out.println("Start date: " + prices.get(0).getDate());
            System.out.println("End date: " +
                    prices.get(prices.size() - 1).getDate());

            System.out.print("Enter initial investment: $");

            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid investment amount.");
                scanner.close();
                return;
            }

            double initialInvestment = scanner.nextDouble();

            if (initialInvestment <= 0
                    || !Double.isFinite(initialInvestment)) {
                System.out.println("Investment must be a positive number.");
                scanner.close();
                return;
            }

            System.out.print("Enter investment interval (trading days): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Interval must be a whole number.");
                scanner.close();
                return;
            }

            int interval = scanner.nextInt();

            if (interval <= 0) {
                System.out.println("Interval must be positive.");
                scanner.close();
                return;
            }

            System.out.print("Enter moving average period (trading days): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Period must be a whole number.");
                scanner.close();
                return;
            }

            int period = scanner.nextInt();

            if (period < 2) {
                System.out.println("Period must be at least 2 days.");
                scanner.close();
                return;
            }

            InvestmentSimulator simulator =
                    new InvestmentSimulator(prices, initialInvestment,
                            interval, period);

            simulator.runSimulation();

        } catch (IOException e) {
            System.out.println("Error loading stock data: " + e.getMessage());
        }

        scanner.close();
    }
}