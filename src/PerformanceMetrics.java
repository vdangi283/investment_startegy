import java.util.ArrayList;

public class PerformanceMetrics {

    private double finalValue;
    private double totalReturn;
    private double maxDrawdown;

    public PerformanceMetrics(ArrayList<Double> dailyValues,
                              double initialInvestment) {

        if (dailyValues == null || dailyValues.isEmpty()) {
            throw new IllegalArgumentException("No portfolio values available");
        }

        if (initialInvestment <= 0 || !Double.isFinite(initialInvestment)) {
            throw new IllegalArgumentException("Invalid initial investment");
        }

        finalValue = dailyValues.get(dailyValues.size() - 1);

        totalReturn = (finalValue - initialInvestment)
                / initialInvestment * 100;

        maxDrawdown = calculateMaxDrawdown(dailyValues, initialInvestment);
    }

    private double calculateMaxDrawdown(ArrayList<Double> dailyValues,
                                        double initialInvestment) {

        double peak = initialInvestment;
        double largestDrawdown = 0;

        for (double value : dailyValues) {

            if (value > peak) {
                peak = value;
            }

            // Measure losses relative to the highest value reached so far.
            double drawdown = (peak - value) / peak * 100;

            if (drawdown > largestDrawdown) {
                largestDrawdown = drawdown;
            }
        }

        return largestDrawdown;
    }

    public double getFinalValue() {
        return finalValue;
    }

    public double getTotalReturn() {
        return totalReturn;
    }

    public double getMaxDrawdown() {
        return maxDrawdown;
    }
}