public class Main {
    private static int startCountersAndGetCounterValue() throws InterruptedException {
        Counter counter = new Counter();

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10_000; ++i) {
                counter.increment();
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 10_000; ++i) {
                counter.increment();
            }
        });

        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        return counter.getCount();
    }

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < 5; ++i) {
            System.out.println(startCountersAndGetCounterValue());
        }
    }
}