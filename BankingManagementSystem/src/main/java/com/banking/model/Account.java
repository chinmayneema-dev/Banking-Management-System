package com.banking.model;

/**
 * MODEL CLASS: Account
 * 
 * Represents one bank account belonging to a user.
 * Maps to the 'accounts' table in the database.
 */
public class Account {

    private int    accountId;
    private int    userId;
    private String accountNumber;
    private double balance;
    private String accountType;  // SAVINGS or CURRENT
    private String createdAt;

    // ─── Default Constructor ──────────────────────────────
    public Account() {}

    // ─── Parameterized Constructor ────────────────────────
    public Account(int userId, String accountNumber, double balance, String accountType) {
        this.userId        = userId;
        this.accountNumber = accountNumber;
        this.balance       = balance;
        this.accountType   = accountType;
    }

    // ─── Getters ──────────────────────────────────────────
    public int    getAccountId()     { return accountId; }
    public int    getUserId()        { return userId; }
    public String getAccountNumber() { return accountNumber; }
    public double getBalance()       { return balance; }
    public String getAccountType()   { return accountType; }
    public String getCreatedAt()     { return createdAt; }

    // ─── Setters ──────────────────────────────────────────
    public void setAccountId(int accountId)         { this.accountId = accountId; }
    public void setUserId(int userId)               { this.userId = userId; }
    public void setAccountNumber(String accountNumber){ this.accountNumber = accountNumber; }
    public void setBalance(double balance)          { this.balance = balance; }
    public void setAccountType(String accountType)  { this.accountType = accountType; }
    public void setCreatedAt(String createdAt)      { this.createdAt = createdAt; }
}
