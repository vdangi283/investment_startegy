import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        try {
            ArrayList<StockData> prices =
                    StockDataLoader.loadStockPrices("data/sample_prices.csv");

            double initialInvestment = 10000;

            Strategy[] strategies = {
                new BuyAndHold(),
                new DollarCostAveraging(),
                new MovingAverage()
            };

            for (Strategy strategy : strategies) {

                ArrayList<Double> values =
                        strategy.simulate(prices, initialInvestment);

                PerformanceMetrics metrics =
                        new PerformanceMetrics(values, initialInvestment);

                System.out.println(strategy.getName());
                System.out.println("Final value: " + metrics.getFinalValue());
                System.out.println("Return: " + metrics.getTotalReturn() + "%");
                System.out.println("Drawdown: " + metrics.getMaxDrawdown() + "%");
                System.out.println();
            }

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}