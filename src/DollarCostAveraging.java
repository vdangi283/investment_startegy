import java.util.ArrayList;

public class DollarCostAveraging implements Strategy {

    private int interval;

    public DollarCostAveraging() {
        this.interval = 5;
    }

    public DollarCostAveraging(int interval) {
        if (interval <= 0) {
            throw new IllegalArgumentException("Invalid investment interval");
        }

        this.interval = interval;
    }

    @Override
    public String getName() {
        return "Dollar-Cost Averaging (" + interval + " days)";
    }

    @Override
    public ArrayList<Double> simulate(ArrayList<StockData> prices,
                                      double initialInvestment) {

        if (prices == null || prices.isEmpty()) {
            throw new IllegalArgumentException("No stock prices available");
        }

        Portfolio portfolio = new Portfolio(initialInvestment);
        ArrayList<Double> dailyValues = new ArrayList<>();

        int numberOfPurchases = (prices.size() - 1) / interval + 1;
        double investmentAmount = initialInvestment / numberOfPurchases;

        for (int i = 0; i < prices.size(); i++) {
            double price = prices.get(i).getClosingPrice();

            if (i % interval == 0 && portfolio.getCash() > 0) {

                // Prevent rounding errors from exceeding available cash.
                double amount = Math.min(investmentAmount, portfolio.getCash());

                if (i / interval == numberOfPurchases - 1) {
                    amount = portfolio.getCash();
                }

                portfolio.buy(amount, price);
            }

            dailyValues.add(portfolio.getValue(price));
        }

        return dailyValues;
    }
}