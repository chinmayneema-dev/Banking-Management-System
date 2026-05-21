<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.banking.model.User, com.banking.model.Account" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Deposit — BMS Bank</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="page-wrapper">

<%
    User    user    = (User)    session.getAttribute("user");
    Account account = (Account) session.getAttribute("account");
    if (user == null) { response.sendRedirect("login.jsp"); return; }
    String errorMsg = (String) request.getAttribute("error");
    String avatarLetter = user.getFullName().substring(0, 1).toUpperCase();
%>

<!-- Navbar -->
<nav class="navbar">
    <div class="navbar-brand">
        <div class="logo-icon">🏦</div>
        BMS Bank
    </div>
    <ul class="navbar-nav">
        <li><a href="dashboard"  id="nav-dashboard">🏠 Dashboard</a></li>
        <li><a href="deposit"    class="active" id="nav-deposit">💰 Deposit</a></li>
        <li><a href="withdraw"   id="nav-withdraw">💸 Withdraw</a></li>
        <li><a href="transfer"   id="nav-transfer">🔄 Transfer</a></li>
        <li><a href="history"    id="nav-history">📜 History</a></li>
    </ul>
    <div class="navbar-user">
        <div class="user-avatar"><%= avatarLetter %></div>
        <a href="logout" class="btn btn-danger" style="padding:8px 16px;font-size:0.85rem;" id="btn-logout">Logout</a>
    </div>
</nav>

<main style="display:flex; align-items:flex-start; justify-content:center; padding:2.5rem 1rem; min-height:calc(100vh - 70px);">
    <div style="width:100%; max-width:500px;">

        <!-- Header -->
        <div class="page-header fade-in">
            <h2>💰 Deposit Funds</h2>
            <p>Add money to your account instantly</p>
        </div>

        <!-- Current Balance Info -->
        <div class="alert alert-info fade-in" id="balance-info">
            💳 Current Balance: <strong>₹<%= String.format("%,.2f", account.getBalance()) %></strong>
        </div>

        <!-- Error message -->
        <% if (errorMsg != null && !errorMsg.isEmpty()) { %>
            <div class="alert alert-error" id="alert-error">⚠️ <%= errorMsg %></div>
        <% } %>

        <!-- Deposit Form -->
        <div class="card fade-in">
            <div class="form-card-header">
                <h3>Enter Deposit Amount</h3>
                <p class="text-muted text-small">Minimum deposit: ₹1.00</p>
            </div>

            <!--
                form action="deposit" → sends to DepositServlet
                method="post"         → calls doPost()
            -->
            <form action="deposit" method="post" id="deposit-form">

                <div class="form-group">
                    <label for="amount">Amount (₹)</label>
                    <div class="input-group">
                        <span class="input-prefix">₹</span>
                        <input
                            type="number"
                            id="amount"
                            name="amount"
                            class="form-control"
                            placeholder="0.00"
                            min="1"
                            step="0.01"
                            required
                        >
                    </div>
                </div>

                <!-- Quick amount buttons -->
                <div style="display:flex; gap:8px; margin-bottom:1.25rem; flex-wrap:wrap;">
                    <button type="button" class="btn btn-secondary" onclick="setAmount(500)"   style="flex:1; padding:10px; font-size:0.85rem;">₹500</button>
                    <button type="button" class="btn btn-secondary" onclick="setAmount(1000)"  style="flex:1; padding:10px; font-size:0.85rem;">₹1,000</button>
                    <button type="button" class="btn btn-secondary" onclick="setAmount(5000)"  style="flex:1; padding:10px; font-size:0.85rem;">₹5,000</button>
                    <button type="button" class="btn btn-secondary" onclick="setAmount(10000)" style="flex:1; padding:10px; font-size:0.85rem;">₹10,000</button>
                </div>

                <button type="submit" class="btn btn-primary" id="btn-deposit-submit">
                    💰 Deposit Now
                </button>

            </form>

            <hr class="divider">
            <div class="text-center">
                <a href="dashboard" class="btn btn-secondary" style="width:100%;" id="btn-back">← Back to Dashboard</a>
            </div>
        </div>

    </div>
</main>

<script>
    // Quick amount selection
    function setAmount(value) {
        document.getElementById('amount').value = value;
    }
</script>

</body>
</html>
