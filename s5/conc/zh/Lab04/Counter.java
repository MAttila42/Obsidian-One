public class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
        //tmp = count;
        //tmp = tmp + 1;
        //count = tmp;
    }

    public int getCount() {
        return count;
    }
}
