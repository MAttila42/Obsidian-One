import java.util.concurrent.atomic.AtomicLong;

public class Main {
    public static void main(String[] args) {
        new Thread(() -> {
            long sum = 0;
            long startTime = System.nanoTime();
            for (int i = 1; i <= 1000000000; i++) {
                sum += i;
            }
            long elapsedNanos = System.nanoTime() - startTime;
            System.out.println(sum);
            System.out.println(elapsedNanos);
        }).start();

        long startTime = System.nanoTime();
        new MyThread(1, 100000000).start();
        new MyThread(100000001, 200000000).start();
        new MyThread(200000001, 300000000).start();
        new MyThread(300000001, 400000000).start();
        new MyThread(400000001, 500000000).start();
        new MyThread(500000001, 600000000).start();
        new MyThread(600000001, 700000000).start();
        new MyThread(700000001, 800000000).start();
        new MyThread(800000001, 900000000).start();
        new MyThread(900000001, 1000000000).start();
        long elapsedNanos = System.nanoTime() - startTime;
        System.out.println(elapsedNanos);
    }
}