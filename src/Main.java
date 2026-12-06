import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        try {
            ArrayList<StockData> prices =
                    StockDataLoader.loadStockPrices("data/sample_prices.csv");

            for (StockData stock : prices) {
                System.out.println(stock.getDate() + " " +
                        stock.getClosingPrice());
            }

            System.out.println("Total trading days: " + prices.size());

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}