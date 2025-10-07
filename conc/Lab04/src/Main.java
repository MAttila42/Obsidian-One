public class Main {
    public static void main(String[] args) {
        MyList myList = new MyList();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1_000_000; i += 2) {
                myList.addNumber(i);
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 1; i < 1_000_000; i += 2) {
                myList.addNumber(i);
            }
        });
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();

            System.out.println(myList.getLength());
            for (int i : myList.getFirstHundred()) {
                System.out.println(i);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}