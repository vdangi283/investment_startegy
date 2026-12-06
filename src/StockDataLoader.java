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

            if (header == null) {
                throw new IOException("CSV file is empty");
            }

            String[] columns = header.split(",");

            int dateIndex = -1;
            int closeIndex = -1;
            int adjustedCloseIndex = -1;

            for (int i = 0; i < columns.length; i++) {
                String column = columns[i].trim();

                if (column.equalsIgnoreCase("Date")) {
                    dateIndex = i;
                } else if (column.equalsIgnoreCase("Close")) {
                    closeIndex = i;
                } else if (column.equalsIgnoreCase("Adj Close")) {
                    adjustedCloseIndex = i;
                }
            }

            // Adjusted prices account for historical splits and dividends.
            if (adjustedCloseIndex != -1) {
                closeIndex = adjustedCloseIndex;
            }

            if (dateIndex == -1 || closeIndex == -1) {
                throw new IOException("Required CSV columns are missing");
            }

            String line;
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);

                if (parts.length != columns.length) {
                    throw new IOException("Invalid row at line " + lineNumber);
                }

                try {
                    LocalDate date = LocalDate.parse(parts[dateIndex].trim());

                    double closingPrice =
                            Double.parseDouble(parts[closeIndex].trim());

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