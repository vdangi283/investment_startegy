import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        try {
            ArrayList<StockData> prices =
                    StockDataLoader.loadStockPrices("data/sample_prices.csv");

            Strategy strategy = new BuyAndHold();

            ArrayList<Double> values = strategy.simulate(prices, 10000);

            System.out.println(strategy.getName());

            for (double value : values) {
                System.out.println(value);
            }

            System.out.println("Final value: " +
                    values.get(values.size() - 1));

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}