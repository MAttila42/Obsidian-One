public class MyThread extends Thread {
    public static long sum = 0;

    private int from;
    private int to;

    public MyThread(int from, int to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public void run() {
        for (int i = from; i <= to; i++) {
            sum += i;
        }
    }
}
