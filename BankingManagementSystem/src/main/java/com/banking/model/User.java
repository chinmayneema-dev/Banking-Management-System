package com.banking.model;

/**
 * MODEL CLASS: User
 * 
 * CONCEPT: A Model class (also called POJO) mirrors a database table.
 * Each field here matches a column in the 'users' table.
 * 
 * It has:
 * - Private fields (data hiding / encapsulation)
 * - Public getters and setters (to access the data safely)
 */
public class User {

    // These fields match columns in the 'users' table
    private int userId;
    private String fullName;
    private String email;
    private String password;
    private String phone;
    private String createdAt;

    // ─── Default Constructor ──────────────────────────────
    public User() {}

    // ─── Parameterized Constructor ────────────────────────
    public User(String fullName, String email, String password, String phone) {
        this.fullName = fullName;
        this.email    = email;
        this.password = password;
        this.phone    = phone;
    }

    // ─── Getters (read data) ──────────────────────────────
    public int getUserId()      { return userId; }
    public String getFullName() { return fullName; }
    public String getEmail()    { return email; }
    public String getPassword() { return password; }
    public String getPhone()    { return phone; }
    public String getCreatedAt(){ return createdAt; }

    // ─── Setters (write data) ─────────────────────────────
    public void setUserId(int userId)       { this.userId = userId; }
    public void setFullName(String fullName){ this.fullName = fullName; }
    public void setEmail(String email)      { this.email = email; }
    public void setPassword(String password){ this.password = password; }
    public void setPhone(String phone)      { this.phone = phone; }
    public void setCreatedAt(String createdAt){ this.createdAt = createdAt; }
}
