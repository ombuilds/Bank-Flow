package bankflow.service;

import bankflow.dao.AccountDAO;
import bankflow.dao.TransactionDAO;
import bankflow.exception.AccountNotFoundException;
import bankflow.exception.InsufficientFundsException;
import bankflow.model.Account;
import bankflow.model.Transaction;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class BankService {

    private final AccountDAO     accountDAO     = new AccountDAO();
    private final TransactionDAO transactionDAO = new TransactionDAO();

    // Create a new account
    public int createAccount(String name, String type, double initialDeposit) throws SQLException {
        Account account = new Account(name, type, initialDeposit);
        int id = accountDAO.createAccount(account);
        System.out.println("Account created successfully. Your Account ID: " + id);
        return id;
    }

    // Deposit money into an account
    public void deposit(int accountId, double amount)
            throws SQLException, AccountNotFoundException {

        Account account = getAccountOrThrow(accountId);

        double newBalance = account.getBalance() + amount;
        accountDAO.updateBalance(accountId, newBalance);

        transactionDAO.recordTransaction(
            new Transaction(accountId, "DEPOSIT", amount, LocalDateTime.now()));

        System.out.printf("Deposited Rs. %.2f. New Balance: Rs. %.2f%n", amount, newBalance);
    }

    // Withdraw money from an account
    public void withdraw(int accountId, double amount)
            throws SQLException, AccountNotFoundException, InsufficientFundsException {

        Account account = getAccountOrThrow(accountId);

        if (amount > account.getBalance()) {
            throw new InsufficientFundsException(amount, account.getBalance());
        }

        double newBalance = account.getBalance() - amount;
        accountDAO.updateBalance(accountId, newBalance);

        transactionDAO.recordTransaction(
            new Transaction(accountId, "WITHDRAWAL", amount, LocalDateTime.now()));

        System.out.printf("Withdrawn Rs. %.2f. New Balance: Rs. %.2f%n", amount, newBalance);
    }

    // Check balance
    public void checkBalance(int accountId)
            throws SQLException, AccountNotFoundException {

        Account account = getAccountOrThrow(accountId);
        System.out.printf("Account: %s | Balance: Rs. %.2f%n",
                account.getHolderName(), account.getBalance());
    }

    // Print all transactions for an account
    public void printTransactionHistory(int accountId)
            throws SQLException, AccountNotFoundException {

        getAccountOrThrow(accountId); // validate account exists first

        List<Transaction> history = transactionDAO.getTransactionsByAccount(accountId);
        if (history.isEmpty()) {
            System.out.println("No transactions found for Account ID: " + accountId);
            return;
        }
        System.out.println("\n--- Transaction History ---");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }

    // Print deposit/withdrawal totals using GROUP BY summary
    public void printTransactionSummary(int accountId)
            throws SQLException, AccountNotFoundException {

        getAccountOrThrow(accountId);
        transactionDAO.printAccountSummary(accountId);
    }

    // Print all accounts
    public void listAllAccounts() throws SQLException {
        List<Account> accounts = accountDAO.getAllAccounts();
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("\n--- All Accounts ---");
        for (Account a : accounts) {
            System.out.println(a);
        }
    }

    // Helper — fetch account or throw a clean exception
    private Account getAccountOrThrow(int accountId)
            throws SQLException, AccountNotFoundException {

        Account account = accountDAO.getAccountById(accountId);
        if (account == null) {
            throw new AccountNotFoundException(accountId);
        }
        return account;
    }
}
