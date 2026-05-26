package bankflow.dao;

import bankflow.model.Transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // Record a transaction in the database
    public void recordTransaction(Transaction transaction) throws SQLException {
        String sql = "INSERT INTO transactions (account_id, type, amount, timestamp) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, transaction.getAccountId());
            stmt.setString(2, transaction.getType());
            stmt.setDouble(3, transaction.getAmount());
            stmt.setTimestamp(4, Timestamp.valueOf(transaction.getTimestamp()));
            stmt.executeUpdate();
        }
    }

    // Fetch all transactions for a given account
    public List<Transaction> getTransactionsByAccount(int accountId) throws SQLException {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE account_id = ? ORDER BY timestamp DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, accountId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new Transaction(
                    rs.getInt("transaction_id"),
                    rs.getInt("account_id"),
                    rs.getString("type"),
                    rs.getDouble("amount"),
                    rs.getTimestamp("timestamp").toLocalDateTime()
                ));
            }
        }
        return list;
    }

    // Total deposited and withdrawn per account — uses GROUP BY
    public void printAccountSummary(int accountId) throws SQLException {
        String sql = "SELECT type, SUM(amount) AS total " +
                     "FROM transactions WHERE account_id = ? " +
                     "GROUP BY type";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, accountId);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\n--- Transaction Summary for Account " + accountId + " ---");
            while (rs.next()) {
                System.out.printf("%-12s : Rs. %.2f%n",
                    rs.getString("type"), rs.getDouble("total"));
            }
        }
    }
}
