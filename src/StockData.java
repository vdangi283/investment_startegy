import java.time.LocalDate;

public class StockData {
    private LocalDate date;
    private double closingPrice;

    public StockData(LocalDate date, double closingPrice) {
        if (date == null || closingPrice <= 0
                || !Double.isFinite(closingPrice)) {
            throw new IllegalArgumentException("Invalid stock data");
        }

        this.date = date;
        this.closingPrice = closingPrice;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getClosingPrice() {
        return closingPrice;
    }
}