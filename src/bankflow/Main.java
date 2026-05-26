package bankflow;

import bankflow.exception.AccountNotFoundException;
import bankflow.exception.InsufficientFundsException;
import bankflow.service.BankService;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static final BankService bank    = new BankService();
    private static final Scanner     scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=============================");
        System.out.println("      Welcome to BankFlow    ");
        System.out.println("=============================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> checkBalance();
                    case 5 -> transactionHistory();
                    case 6 -> transactionSummary();
                    case 7 -> bank.listAllAccounts();
                    case 8 -> { System.out.println("Goodbye!"); running = false; }
                    default -> System.out.println("Invalid option. Please choose 1-8.");
                }
            } catch (AccountNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("--- Menu ---");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Check Balance");
        System.out.println("5. Transaction History");
        System.out.println("6. Transaction Summary");
        System.out.println("7. List All Accounts");
        System.out.println("8. Exit");
    }

    private static void createAccount() throws SQLException {
        System.out.print("Enter holder name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Account type (SAVINGS / CURRENT): ");
        String type = scanner.nextLine().trim().toUpperCase();

        double deposit = readDouble("Initial deposit amount: Rs. ");
        bank.createAccount(name, type, deposit);
    }

    private static void deposit() throws SQLException, AccountNotFoundException {
        int    id     = readInt("Enter Account ID: ");
        double amount = readDouble("Enter deposit amount: Rs. ");
        bank.deposit(id, amount);
    }

    private static void withdraw()
            throws SQLException, AccountNotFoundException, InsufficientFundsException {
        int    id     = readInt("Enter Account ID: ");
        double amount = readDouble("Enter withdrawal amount: Rs. ");
        bank.withdraw(id, amount);
    }

    private static void checkBalance() throws SQLException, AccountNotFoundException {
        int id = readInt("Enter Account ID: ");
        bank.checkBalance(id);
    }

    private static void transactionHistory() throws SQLException, AccountNotFoundException {
        int id = readInt("Enter Account ID: ");
        bank.printTransactionHistory(id);
    }

    private static void transactionSummary() throws SQLException, AccountNotFoundException {
        int id = readInt("Enter Account ID: ");
        bank.printTransactionSummary(id);
    }

    // Reads an integer safely
    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a number: ");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return val;
    }

    // Reads a double safely
    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid amount: ");
            scanner.next();
        }
        double val = scanner.nextDouble();
        scanner.nextLine();
        return val;
    }
}
