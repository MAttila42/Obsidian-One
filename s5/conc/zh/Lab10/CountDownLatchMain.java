import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;

public class CountDownLatchMain {
    public static void main(String[] args) throws InterruptedException {
        final CountDownLatch cdl = new CountDownLatch(10);
        //final MyCountDownLatch cdl = new MyCountDownLatch(10);

        for (int i = 0; i < 10; ++i) {
            int fi = i;
            new Thread(() -> {
                try {
                    Thread.sleep(ThreadLocalRandom.current().nextLong(5000));
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                System.out.println("Thread " + fi + " finished!" + " Remaining count: " + cdl.getCount());
                cdl.countDown();
            }).start();
        }

        System.out.println("Waiting for other tasks.");
        cdl.await();
        System.out.println("Main finished!");
    }
}
