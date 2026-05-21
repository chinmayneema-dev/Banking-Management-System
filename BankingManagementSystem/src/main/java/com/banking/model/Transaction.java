package com.banking.model;

/**
 * MODEL CLASS: Transaction
 * 
 * Represents one transaction record.
 * Maps to the 'transactions' table in the database.
 */
public class Transaction {

    private int    txnId;
    private int    accountId;
    private String txnType;       // DEPOSIT / WITHDRAWAL / TRANSFER_IN / TRANSFER_OUT
    private double amount;
    private double balanceAfter;
    private String description;
    private String txnDate;

    // ─── Default Constructor ──────────────────────────────
    public Transaction() {}

    // ─── Parameterized Constructor ────────────────────────
    public Transaction(int accountId, String txnType, double amount,
                       double balanceAfter, String description) {
        this.accountId    = accountId;
        this.txnType      = txnType;
        this.amount       = amount;
        this.balanceAfter = balanceAfter;
        this.description  = description;
    }

    // ─── Getters ──────────────────────────────────────────
    public int    getTxnId()       { return txnId; }
    public int    getAccountId()   { return accountId; }
    public String getTxnType()     { return txnType; }
    public double getAmount()      { return amount; }
    public double getBalanceAfter(){ return balanceAfter; }
    public String getDescription() { return description; }
    public String getTxnDate()     { return txnDate; }

    // ─── Setters ──────────────────────────────────────────
    public void setTxnId(int txnId)             { this.txnId = txnId; }
    public void setAccountId(int accountId)     { this.accountId = accountId; }
    public void setTxnType(String txnType)      { this.txnType = txnType; }
    public void setAmount(double amount)        { this.amount = amount; }
    public void setBalanceAfter(double b)       { this.balanceAfter = b; }
    public void setDescription(String d)        { this.description = d; }
    public void setTxnDate(String txnDate)      { this.txnDate = txnDate; }
}
