public class Portfolio {
    private double cash;
    private double shares;

    public Portfolio(double initialInvestment) {
        if (initialInvestment <= 0 || !Double.isFinite(initialInvestment)) {
            throw new IllegalArgumentException("Invalid initial investment");
        }

        this.cash = initialInvestment;
        this.shares = 0;
    }

    public void buy(double amount, double stockPrice) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Invalid purchase amount");
        }

        if (stockPrice <= 0 || !Double.isFinite(stockPrice)) {
            throw new IllegalArgumentException("Invalid stock price");
        }

        if (amount > cash) {
            throw new IllegalArgumentException("Insufficient cash");
        }

        // Fractional shares allow strategies to invest exact dollar amounts.
        shares += amount / stockPrice;
        cash -= amount;
    }

    public void sellAll(double stockPrice) {
        if (stockPrice <= 0 || !Double.isFinite(stockPrice)) {
            throw new IllegalArgumentException("Invalid stock price");
        }

        cash += shares * stockPrice;
        shares = 0;
    }

    public double getValue(double stockPrice) {
        if (stockPrice <= 0 || !Double.isFinite(stockPrice)) {
            throw new IllegalArgumentException("Invalid stock price");
        }

        return cash + shares * stockPrice;
    }

    public double getCash() {
        return cash;
    }

    public double getShares() {
        return shares;
    }
}