public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Alice", 1000.00);

        acc.deposit(500);
        acc.withdraw(200);
        acc.withdraw(2000); // will fail

        System.out.println("Current balance: " + acc.getBalance());

        acc.printHistory();
    }
}
