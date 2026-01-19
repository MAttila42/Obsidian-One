public class MyCountDownLatch {
    private int count;

    public MyCountDownLatch(int count) {
        this.count = count;
    }

    public synchronized void countDown() {
        --count;

        if (count == 0) {
            this.notifyAll();
        }
    }

    public synchronized void await() {
        try {
            this.wait();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized int getCount() {
        return count;
    }
}
