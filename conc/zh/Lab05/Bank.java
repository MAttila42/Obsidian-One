public class Bank {
    private int totalLoan = 0;

    public synchronized int getTotalLoan() {
        return totalLoan;
    }

    public synchronized void takeLoan(int loan) {
        totalLoan += loan;
    }
}
