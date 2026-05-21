<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.banking.model.User, com.banking.model.Account, com.banking.model.Transaction, java.util.List" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Transaction History — BMS Bank</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="page-wrapper">

<%
    User    user    = (User)    session.getAttribute("user");
    Account account = (Account) session.getAttribute("account");
    if (user == null) { response.sendRedirect("login.jsp"); return; }
    
    // HistoryServlet passes the list via request.setAttribute("transactions", list)
    // We retrieve it here and cast it to the correct type
    List<Transaction> transactions = (List<Transaction>) request.getAttribute("transactions");
    String avatarLetter = user.getFullName().substring(0, 1).toUpperCase();
%>

<!-- Navbar -->
<nav class="navbar">
    <div class="navbar-brand">
        <div class="logo-icon">🏦</div>
        BMS Bank
    </div>
    <ul class="navbar-nav">
        <li><a href="dashboard" id="nav-dashboard">🏠 Dashboard</a></li>
        <li><a href="deposit"   id="nav-deposit">💰 Deposit</a></li>
        <li><a href="withdraw"  id="nav-withdraw">💸 Withdraw</a></li>
        <li><a href="transfer"  id="nav-transfer">🔄 Transfer</a></li>
        <li><a href="history"   class="active" id="nav-history">📜 History</a></li>
    </ul>
    <div class="navbar-user">
        <div class="user-avatar"><%= avatarLetter %></div>
        <a href="logout" class="btn btn-danger" style="padding:8px 16px;font-size:0.85rem;" id="btn-logout">Logout</a>
    </div>
</nav>

<main class="main-content">

    <div class="page-header fade-in">
        <h2>📜 Transaction History</h2>
        <p>Account: <strong><%= account.getAccountNumber() %></strong> &bull;
           Current Balance: <strong style="color:var(--accent-green);">₹<%= String.format("%,.2f", account.getBalance()) %></strong>
        </p>
    </div>

    <!-- Transaction Table -->
    <div class="table-wrapper fade-in">

        <% if (transactions == null || transactions.isEmpty()) { %>
            <!-- Empty State: No transactions yet -->
            <div class="empty-state">
                <div class="empty-icon">📭</div>
                <h3 style="color:var(--text-secondary); margin-bottom:8px;">No Transactions Yet</h3>
                <p>Make your first deposit to get started!</p>
                <br>
                <a href="deposit" class="btn btn-primary" style="width:auto; padding:12px 28px;" id="btn-first-deposit">
                    💰 Make First Deposit
                </a>
            </div>

        <% } else { %>
            <!-- CONCEPT: JSP Scriptlet Loop
                 We use Java's for-each loop to iterate through the list
                 and generate one <tr> row per transaction.
            -->
            <table class="data-table" id="transactions-table">
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Date & Time</th>
                        <th>Type</th>
                        <th>Description</th>
                        <th>Amount</th>
                        <th>Balance After</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        int srNo = 1;
                        for (Transaction txn : transactions) {

                            // Determine CSS badge class and sign (+/-) based on transaction type
                            String badgeClass, amountClass, sign;
                            if (txn.getTxnType().equals("DEPOSIT") || txn.getTxnType().equals("TRANSFER_IN")) {
                                badgeClass  = txn.getTxnType().equals("DEPOSIT") ? "badge-deposit" : "badge-transfer-in";
                                amountClass = "amount-positive";
                                sign        = "+";
                            } else {
                                badgeClass  = txn.getTxnType().equals("WITHDRAWAL") ? "badge-withdrawal" : "badge-transfer-out";
                                amountClass = "amount-negative";
                                sign        = "-";
                            }

                            // Format type display name
                            String typeDisplay = txn.getTxnType().replace("_", " ");

                            // Truncate date to readable format
                            String dateStr = txn.getTxnDate() != null ? txn.getTxnDate().substring(0, 16) : "N/A";
                    %>
                    <tr>
                        <td style="color:var(--text-muted);"><%= srNo++ %></td>
                        <td style="font-size:0.85rem;"><%= dateStr %></td>
                        <td>
                            <span class="badge <%= badgeClass %>">
                                <%= typeDisplay %>
                            </span>
                        </td>
                        <td style="max-width:200px; overflow:hidden; text-overflow:ellipsis; white-space:nowrap;">
                            <%= txn.getDescription() != null ? txn.getDescription() : "—" %>
                        </td>
                        <td class="<%= amountClass %>">
                            <%= sign %>₹<%= String.format("%,.2f", txn.getAmount()) %>
                        </td>
                        <td style="font-weight:600; color:var(--text-primary);">
                            ₹<%= String.format("%,.2f", txn.getBalanceAfter()) %>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        <% } %>

    </div>

    <div style="margin-top:1.5rem;">
        <a href="dashboard" class="btn btn-secondary" id="btn-back">← Back to Dashboard</a>
    </div>

</main>

<footer class="footer">
    &copy; 2025 BMS Bank &mdash; Banking Management System
</footer>

</body>
</html>
