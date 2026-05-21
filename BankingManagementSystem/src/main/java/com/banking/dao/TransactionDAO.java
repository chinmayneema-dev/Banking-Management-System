package com.banking.dao;

import com.banking.model.Transaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO CLASS: TransactionDAO
 * 
 * Handles all database operations for the 'transactions' table.
 * 
 * Methods:
 *   saveTransaction()         → INSERT a transaction record
 *   getTransactionsByAccountId() → SELECT all transactions for an account
 */
public class TransactionDAO {

    /**
     * SAVE: Records a transaction in the database.
     * Called every time deposit, withdraw, or transfer happens.
     */
    public boolean saveTransaction(Transaction txn) {
        String sql = "INSERT INTO transactions (account_id, txn_type, amount, balance_after, description) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, txn.getAccountId());
            ps.setString(2, txn.getTxnType());
            ps.setDouble(3, txn.getAmount());
            ps.setDouble(4, txn.getBalanceAfter());
            ps.setString(5, txn.getDescription());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * GET HISTORY: Retrieves all transactions for a given account.
     * 
     * CONCEPT: We use List<Transaction> to hold multiple rows from the DB.
     * ORDER BY txn_date DESC → newest transactions appear first.
     */
    public List<Transaction> getTransactionsByAccountId(int accountId) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE account_id = ? ORDER BY txn_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            // Loop through each row and create a Transaction object
            while (rs.next()) {
                Transaction txn = new Transaction();
                txn.setTxnId(rs.getInt("txn_id"));
                txn.setAccountId(rs.getInt("account_id"));
                txn.setTxnType(rs.getString("txn_type"));
                txn.setAmount(rs.getDouble("amount"));
                txn.setBalanceAfter(rs.getDouble("balance_after"));
                txn.setDescription(rs.getString("description"));
                txn.setTxnDate(rs.getString("txn_date"));
                transactions.add(txn);  // Add to list
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;  // Return the full list
    }
}
