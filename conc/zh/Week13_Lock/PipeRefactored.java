import java.io.*;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.SynchronousQueue;

public class PipeRefactored {

    private static final ConcurrentSkipListSet<Integer> primes = new ConcurrentSkipListSet<>();

    private static final SynchronousQueue<Object> allDone = new SynchronousQueue<>();

    static class Node implements Runnable {

        private final DataInputStream in;

        public Node(InputStream in) {
            this.in = new DataInputStream(in);
        }

        @Override
        public void run() {

            try {

                int first;
                try {
                    first = in.readInt();
                } catch (EOFException e) {
                    System.out.printf("Last thread (%s) finished.\n", Thread.currentThread().getName());
                    // I'm last -> signal main
                    try {
                        allDone.put(new Object());
                    } catch (InterruptedException ex) {
                        e.printStackTrace();
                    }
                    return; // finish early, still closes `in`
                } catch (IOException e) {
                    e.printStackTrace(); // something went wrong
                    return; // finish early, still closes `in`
                }

//            System.out.println("Next prime: " + first);
                primes.add(first);

                PipedInputStream nextIn = new PipedInputStream(); // not mine to close
                try (DataOutputStream nextOut = new DataOutputStream(new PipedOutputStream(nextIn))) { // close automatically

                    // create node
                    new Thread(new Node(nextIn)).start();

                    while (true) {
                        int next = in.readInt();
                        if (next % first == 0) {
                            continue;
                        }
                        // send prime to next Node
                        nextOut.writeInt(next);
                        nextOut.flush();
                    }
                } catch (EOFException e) {
                    System.out.printf("Thread %s finished.\n", Thread.currentThread().getName());
                } catch (IOException e) {
                    e.printStackTrace(); // something went wrong
                }

            } finally {
                try {
                    in.close(); // last step: closing my pipe
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {

        int n = 5000;

        PipedInputStream in = new PipedInputStream();
        try (DataOutputStream out = new DataOutputStream(new PipedOutputStream(in))) {

            new Thread(new Node(in)).start();

            for (int i = 2; i <= n; i++) {
                /// send i to next
                out.writeInt(i);
                out.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // wait for last thread's signal
        try {
            allDone.take();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(primes);
//
//        for (var p : primes) {
//            System.out.println(p);
//        }
    }
}
