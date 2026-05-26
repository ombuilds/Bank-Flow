package bankflow.exception;

public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(double requested, double available) {
        super(String.format(
            "Insufficient funds. Requested: Rs. %.2f | Available: Rs. %.2f",
            requested, available));
    }
}
