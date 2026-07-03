public class InsufficientFundsException extends Exception {
    private double requested;
    private double balance;

    public InsufficientFundsException(double requested, double balance) {
        super("Insufficient funds! Requested: " + requested + ", Balance: " + balance);
        this.requested = requested;
        this.balance = balance;
    }
}
