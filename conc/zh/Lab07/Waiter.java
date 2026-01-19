import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

public class Waiter implements Runnable {
    private final int id;
    private final AtomicBoolean isRestaurantOpen;
    private final BlockingQueue<String> counter;

    public Waiter(int id, AtomicBoolean isRestaurantOpen, BlockingQueue<String> counter) {
        this.id = id;
        this.isRestaurantOpen = isRestaurantOpen;
        this.counter = counter;
    }

    @Override
    public void run() {
        try {
            while (isRestaurantOpen.get()) {
                String plate = counter.take();
                System.out.println("Waiter" + id + " served " + plate);
                Thread.sleep(500);
            }

            System.out.println("The restaurant is closed! Waiter" + id + " going home!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
