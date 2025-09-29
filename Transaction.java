import java.time.LocalDateTime;
public class Transaction {
    private final LocalDateTime time;
    private final String type; // "deposit" or "withdraw"
    private final double amount;
    private final double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.time = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %.2f, balance=%.2f", time, type.toUpperCase(), amount, balanceAfter);
    }
}
