package bankflow.model;

import java.time.LocalDateTime;

public class Transaction {

    private int           transactionId;
    private int           accountId;
    private String        type;   // "DEPOSIT" or "WITHDRAWAL"
    private double        amount;
    private LocalDateTime timestamp;

    public Transaction(int accountId, String type, double amount, LocalDateTime timestamp) {
        this.accountId = accountId;
        this.type      = type;
        this.amount    = amount;
        this.timestamp = timestamp;
    }

    public Transaction(int transactionId, int accountId, String type,
                       double amount, LocalDateTime timestamp) {
        this.transactionId = transactionId;
        this.accountId     = accountId;
        this.type          = type;
        this.amount        = amount;
        this.timestamp     = timestamp;
    }

    public int           getTransactionId() { return transactionId; }
    public int           getAccountId()     { return accountId; }
    public String        getType()          { return type; }
    public double        getAmount()        { return amount; }
    public LocalDateTime getTimestamp()     { return timestamp; }

    @Override
    public String toString() {
        return String.format("[%s] %-12s Rs. %.2f  (Account ID: %d)",
                timestamp, type, amount, accountId);
    }
}
