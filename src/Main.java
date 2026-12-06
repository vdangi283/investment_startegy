public class Main {
    public static void main(String[] args) {
        Portfolio portfolio = new Portfolio(10000);

        portfolio.buy(5000, 100);

        System.out.println("Cash: " + portfolio.getCash());
        System.out.println("Shares: " + portfolio.getShares());
        System.out.println("Portfolio value: " + portfolio.getValue(120));

        portfolio.sellAll(120);

        System.out.println("Cash after selling: " + portfolio.getCash());
        System.out.println("Shares after selling: " + portfolio.getShares());
    }
}