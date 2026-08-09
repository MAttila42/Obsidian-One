import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class Restaurant {
    private static final BlockingQueue<String> counter = new ArrayBlockingQueue<>(5);
    private static final AtomicBoolean isRestaurantOpen = new AtomicBoolean(true);
    private static final ExecutorService executorService = Executors.newCachedThreadPool();

    public static void main(String[] args) throws Exception {

        for (int i = 0; i < 3; ++i) {
            executorService.submit(new Chef(i, isRestaurantOpen, counter));
        }

        for (int i = 0; i < 5; ++i) {
            executorService.submit(new Waiter(i, isRestaurantOpen, counter));
        }

        while(isRestaurantOpen.get()) {
            Thread.sleep(2000);
        }

        executorService.shutdown();
        if (!executorService.awaitTermination(3, TimeUnit.SECONDS)) {
            executorService.shutdownNow();
        }
    }
}