import java.util.concurrent.ThreadLocalRandom;

public class Client implements Runnable {
    private final Bank bank;
    private final int id;
    private final int[] clients;
    private int loan;

    public Client(Bank bank, int id, int[] clients) {
        this.bank = bank;
        this.id = id;
        this.clients = clients;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10_000; ++i) {
            int currentLoan = ThreadLocalRandom.current().nextInt(100, 1001);

            this.loan += currentLoan;
            bank.takeLoan(currentLoan);
        }

        clients[id] = loan;
    }
}
