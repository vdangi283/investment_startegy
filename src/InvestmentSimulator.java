import java.util.ArrayList;

public class InvestmentSimulator {

    private ArrayList<StockData> prices;
    private double initialInvestment;
    private int interval;
    private int period;

    public InvestmentSimulator(ArrayList<StockData> prices,
                               double initialInvestment,
                               int interval, int period) {

        this.prices = prices;
        this.initialInvestment = initialInvestment;
        this.interval = interval;
        this.period = period;
    }

    public void runSimulation() {
        Strategy[] strategies = {
            new BuyAndHold(),
            new DollarCostAveraging(interval),
            new MovingAverage(period)
        };

        System.out.println();
        System.out.println("===== Strategy Comparison =====");

        for (Strategy strategy : strategies) {
            try {
                ArrayList<Double> dailyValues =
                        strategy.simulate(prices, initialInvestment);

                PerformanceMetrics metrics =
                        new PerformanceMetrics(dailyValues, initialInvestment);

                displayResults(strategy.getName(), metrics);

            } catch (IllegalArgumentException e) {
                System.out.println(strategy.getName() + ": " + e.getMessage());
                System.out.println();
            }
        }
    }

    private void displayResults(String name, PerformanceMetrics metrics) {
        System.out.println();
        System.out.println(name);
        System.out.println("------------------------------");

        System.out.println("Final portfolio value: $" +
                String.format("%.2f", metrics.getFinalValue()));

        System.out.println("Total return: " +
                String.format("%.2f", metrics.getTotalReturn()) + "%");

        System.out.println("Maximum drawdown: " +
                String.format("%.2f", metrics.getMaxDrawdown()) + "%");
    }
}