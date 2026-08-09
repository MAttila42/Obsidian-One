public class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized void decrement() {
        count--;
        if (count == 0) {
            notifyAll();
        }
    }

    public synchronized void waitUntilDone() throws InterruptedException {
        while (count > 0) {
            wait();
        }
    }
}
