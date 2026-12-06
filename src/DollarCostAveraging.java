import java.util.ArrayList;

public class DollarCostAveraging implements Strategy {

    private static final int INTERVAL = 5;

    @Override
    public String getName() {
        return "Dollar-Cost Averaging";
    }

    @Override
    public ArrayList<Double> simulate(ArrayList<StockData> prices,
                                      double initialInvestment) {

        if (prices == null || prices.isEmpty()) {
            throw new IllegalArgumentException("No stock prices available");
        }

        Portfolio portfolio = new Portfolio(initialInvestment);
        ArrayList<Double> dailyValues = new ArrayList<>();

        int numberOfPurchases = (prices.size() - 1) / INTERVAL + 1;
        double investmentAmount = initialInvestment / numberOfPurchases;

        for (int i = 0; i < prices.size(); i++) {
            double price = prices.get(i).getClosingPrice();

            if (i % INTERVAL == 0 && portfolio.getCash() > 0) {

                // Prevent rounding errors from causing an insufficient cash error.
                double amount = Math.min(investmentAmount, portfolio.getCash());

                if (i / INTERVAL == numberOfPurchases - 1) {
                    amount = portfolio.getCash();
                }

                portfolio.buy(amount, price);
            }

            dailyValues.add(portfolio.getValue(price));
        }

        return dailyValues;
    }
}