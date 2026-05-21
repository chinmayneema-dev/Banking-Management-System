package com.banking.dao;

import com.banking.model.Account;
import java.sql.*;

/**
 * DAO CLASS: AccountDAO
 * 
 * Handles all database operations for the 'accounts' table.
 * 
 * Methods:
 *   createAccount()      → Create a new account for a user after registration
 *   getAccountByUserId() → Fetch account linked to a user
 *   updateBalance()      → Update balance after deposit/withdraw/transfer
 *   getAccountByNumber() → Find account by its account number (used in transfer)
 */
public class AccountDAO {

    /**
     * CREATE: Creates a new bank account for a newly registered user.
     * 
     * Account number format: BMS + userId (e.g., BMS10001)
     * This makes each account number unique.
     */
    public boolean createAccount(int userId) {
        // Generate a unique account number using userId
        String accountNumber = "BMS" + String.format("%05d", userId);  // e.g., BMS00001
        String sql = "INSERT INTO accounts (user_id, account_number, balance, account_type) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, accountNumber);
            ps.setDouble(3, 0.00);        // New accounts start with 0 balance
            ps.setString(4, "SAVINGS");   // Default account type

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * GET ACCOUNT: Fetch the account belonging to a specific user.
     * 
     * CONCEPT: We JOIN users and accounts tables to get all info at once.
     * But here we simply fetch by user_id since each user has 1 account.
     */
    public Account getAccountByUserId(int userId) {
        String sql = "SELECT * FROM accounts WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Account account = new Account();
                account.setAccountId(rs.getInt("account_id"));
                account.setUserId(rs.getInt("user_id"));
                account.setAccountNumber(rs.getString("account_number"));
                account.setBalance(rs.getDouble("balance"));
                account.setAccountType(rs.getString("account_type"));
                account.setCreatedAt(rs.getString("created_at"));
                return account;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * GET BY ACCOUNT NUMBER: Find an account using its account number.
     * Used during fund transfer to find the recipient's account.
     */
    public Account getAccountByNumber(String accountNumber) {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Account account = new Account();
                account.setAccountId(rs.getInt("account_id"));
                account.setUserId(rs.getInt("user_id"));
                account.setAccountNumber(rs.getString("account_number"));
                account.setBalance(rs.getDouble("balance"));
                account.setAccountType(rs.getString("account_type"));
                return account;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * UPDATE BALANCE: Update the account's balance.
     * Called after every deposit, withdraw, or transfer.
     */
    public boolean updateBalance(int accountId, double newBalance) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, newBalance);
            ps.setInt(2, accountId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
