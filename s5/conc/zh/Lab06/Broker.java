import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class Broker implements Runnable {
    private static final int ITERATION = 10_000;
    private final Map<Stock, Double> stockMarket;
    private final ThreadLocalRandom rng = ThreadLocalRandom.current();

    public Broker(Map<Stock, Double> stockMarket) {
        this.stockMarket = stockMarket;
    }

    @Override
    public void run() {
        for (int i = 0; i < ITERATION; ++i) {
            int stockIdx = rng.nextInt(Stock.values().length);
            Stock stock = Stock.values()[stockIdx];

            if (rng.nextBoolean()) {
                stockMarket.replace(stock, stockMarket.get(stock) * 1.01);
            }
            else {
                stockMarket.replace(stock, stockMarket.get(stock) * 0.99);
            }
        }
    }
}
