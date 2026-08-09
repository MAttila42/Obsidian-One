import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    private static final int CLIENT_COUNT = 10;

    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(CLIENT_COUNT);
        int[] clients = new  int[CLIENT_COUNT];
        Bank bank = new Bank();

        for  (int i = 0; i < CLIENT_COUNT; ++i) {
            int id = i;
            executor.submit(new Client(bank, id, clients));
        }

        executor.shutdown();
        if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
            executor.shutdownNow();
        }

        int sum = 0;
        for (int i = 0; i < CLIENT_COUNT; ++i) {
            System.out.println(i + " - " + clients[i]);
            sum += clients[i];
        }

        System.out.println(bank.getTotalLoan() + " = " + sum);
    }
}
