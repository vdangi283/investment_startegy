import java.util.ArrayList;

public interface Strategy {

    String getName();

    ArrayList<Double> simulate(ArrayList<StockData> prices,
                               double initialInvestment);
}