package bankflow.exception;

public class AccountNotFoundException extends Exception {

    public AccountNotFoundException(int accountId) {
        super("No account found with ID: " + accountId);
    }
}
