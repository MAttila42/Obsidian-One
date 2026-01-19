import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

public class Chef implements Runnable {
    private final int id;
    private final AtomicBoolean isRestaurantOpen;
    private final BlockingQueue<String> counter;

    public Chef(int id, AtomicBoolean isRestaurantOpen, BlockingQueue<String> counter) {
        this.id = id;
        this.isRestaurantOpen = isRestaurantOpen;
        this.counter = counter;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 20; ++i) {
                String plate = "Plate " + i;
                System.out.println("Chef" + id + " made " + plate);
                counter.put(plate);
                Thread.sleep(1000);
            }
            isRestaurantOpen.set(false);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
