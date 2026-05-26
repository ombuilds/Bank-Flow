package bankflow.model;

public class Account {

    private int    accountId;
    private String holderName;
    private String accountType; // "SAVINGS" or "CURRENT"
    private double balance;

    // Constructor used when creating a new account (no ID yet)
    public Account(String holderName, String accountType, double balance) {
        this.holderName  = holderName;
        this.accountType = accountType;
        this.balance     = balance;
    }

    // Constructor used when reading from database (ID known)
    public Account(int accountId, String holderName, String accountType, double balance) {
        this.accountId   = accountId;
        this.holderName  = holderName;
        this.accountType = accountType;
        this.balance     = balance;
    }

    // Getters
    public int    getAccountId()   { return accountId; }
    public String getHolderName()  { return holderName; }
    public String getAccountType() { return accountType; }
    public double getBalance()     { return balance; }

    // Setter — only balance changes after account creation
    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return String.format("Account [ID: %d | Name: %s | Type: %s | Balance: %.2f]",
                accountId, holderName, accountType, balance);
    }
}
