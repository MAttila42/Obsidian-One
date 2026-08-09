public class Main {
    public static void main(String[] args) {
//        Thread thread = new Thread(() -> {
//            for (int i = 0; i < 10; i++) {
//                System.out.println("Running! " + i);
//
//                try {
//                    Thread.sleep(200);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        });
//        thread.start();
//
//        for (int i = 1; i < 10; i++) {
//            System.out.println("Running main! " + i);
//
//            try {
//                Thread.sleep(100);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
//
//        try {
//            thread.join();
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        System.out.println("Done!");
//
//        // thread.interrupt();
//        // thread.start();

        // 5. Feladat
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                System.out.println("hello");
                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    return;
                }
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                System.out.println("world");
                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    return;
                }
            }
        });
        t1.start();
        t2.start();
        try {
            Thread.sleep(1000);
            t1.interrupt();
            t2.interrupt();
            System.out.println("done!");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
//        try {
//            t1.join();
//            t2.join();
//            System.out.println("Done!");
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
    }
}
