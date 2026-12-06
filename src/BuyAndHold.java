import java.util.ArrayList;

public class BuyAndHold implements Strategy {

    @Override
    public String getName() {
        return "Buy and Hold";
    }

    @Override
    public ArrayList<Double> simulate(ArrayList<StockData> prices,
                                      double initialInvestment) {

        if (prices == null || prices.isEmpty()) {
            throw new IllegalArgumentException("No stock prices available");
        }

        Portfolio portfolio = new Portfolio(initialInvestment);
        ArrayList<Double> dailyValues = new ArrayList<>();

        double firstPrice = prices.get(0).getClosingPrice();

        portfolio.buy(initialInvestment, firstPrice);

        // Record daily values so we can measure risk as well as final returns.
        for (StockData stock : prices) {
            double value = portfolio.getValue(stock.getClosingPrice());
            dailyValues.add(value);
        }

        return dailyValues;
    }
}