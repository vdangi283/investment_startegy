import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class StockDataLoader {

    public static ArrayList<StockData> loadStockPrices(String filePath)
            throws IOException {

        ArrayList<StockData> prices = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String header = reader.readLine();

            if (header == null || !header.trim().equalsIgnoreCase("Date,Close")) {
                throw new IOException("Expected CSV header: Date,Close");
            }

            String line;
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);

                if (parts.length != 2) {
                    throw new IOException("Invalid row at line " + lineNumber);
                }

                try {
                    LocalDate date = LocalDate.parse(parts[0].trim());
                    double closingPrice = Double.parseDouble(parts[1].trim());

                    prices.add(new StockData(date, closingPrice));

                } catch (RuntimeException e) {
                    throw new IOException(
                            "Invalid stock data at line " + lineNumber);
                }
            }
        }

        if (prices.isEmpty()) {
            throw new IOException("No stock prices found");
        }

        // Strategies must process prices in chronological order.
        prices.sort(Comparator.comparing(StockData::getDate));

        for (int i = 1; i < prices.size(); i++) {
            if (prices.get(i).getDate().equals(prices.get(i - 1).getDate())) {
                throw new IOException("Duplicate trading date found");
            }
        }

        return prices;
    }
}