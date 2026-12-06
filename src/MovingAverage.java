import java.util.ArrayList;

public class MovingAverage implements Strategy {

    private int period;

    public MovingAverage() {
        this.period = 3;
    }

    public MovingAverage(int period) {
        if (period < 2) {
            throw new IllegalArgumentException("Invalid moving average period");
        }

        this.period = period;
    }

    @Override
    public String getName() {
        return "Moving Average (" + period + " days)";
    }

    @Override
    public ArrayList<Double> simulate(ArrayList<StockData> prices,
                                      double initialInvestment) {

        if (prices == null || prices.size() <= period) {
            throw new IllegalArgumentException("Insufficient stock data");
        }

        Portfolio portfolio = new Portfolio(initialInvestment);
        ArrayList<Double> dailyValues = new ArrayList<>();

        for (int i = 0; i < prices.size(); i++) {
            double price = prices.get(i).getClosingPrice();

            // Use the previous day's signal to avoid using future information.
            if (i >= period) {
                double average = calculateAverage(prices, i - 1);
                double previousPrice = prices.get(i - 1).getClosingPrice();

                if (previousPrice > average && portfolio.getCash() > 0) {
                    portfolio.buy(portfolio.getCash(), price);
                } else if (previousPrice < average && portfolio.getShares() > 0) {
                    portfolio.sellAll(price);
                }
            }

            dailyValues.add(portfolio.getValue(price));
        }

        return dailyValues;
    }

    private double calculateAverage(ArrayList<StockData> prices, int index) {
        double sum = 0;

        for (int i = index - period + 1; i <= index; i++) {
            sum += prices.get(i).getClosingPrice();
        }

        return sum / period;
    }
}