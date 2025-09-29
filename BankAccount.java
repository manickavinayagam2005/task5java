import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String owner;
    private double balance;
    private final List<Transaction> history;

    public BankAccount(String owner, double initial) {
        this.owner = owner;
        this.balance = initial;
        this.history = new ArrayList<>();
        history.add(new Transaction("open", initial, balance));
    }

    public synchronized void deposit(double amt) {
        if (amt <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        balance += amt;
        history.add(new Transaction("deposit", amt, balance));
    }

    public synchronized boolean withdraw(double amt) {
        if (amt <= 0) {
            System.out.println("Amount must be positive.");
            return false;
        }
        if (amt > balance) {
            System.out.println("Insufficient funds.");
            return false;
        }
        balance -= amt;
        history.add(new Transaction("withdraw", amt, balance));
        return true;
    }

    public double getBalance() { return balance; }

    public void printHistory() {
        System.out.println("Transaction history for " + owner + ":");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}
