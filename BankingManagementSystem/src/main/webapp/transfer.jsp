<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.banking.model.User, com.banking.model.Account" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Transfer — BMS Bank</title>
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
        <li><a href="dashboard" id="nav-dashboard">🏠 Dashboard</a></li>
        <li><a href="deposit"   id="nav-deposit">💰 Deposit</a></li>
        <li><a href="withdraw"  id="nav-withdraw">💸 Withdraw</a></li>
        <li><a href="transfer"  class="active" id="nav-transfer">🔄 Transfer</a></li>
        <li><a href="history"   id="nav-history">📜 History</a></li>
    </ul>
    <div class="navbar-user">
        <div class="user-avatar"><%= avatarLetter %></div>
        <a href="logout" class="btn btn-danger" style="padding:8px 16px;font-size:0.85rem;" id="btn-logout">Logout</a>
    </div>
</nav>

<main style="display:flex; align-items:flex-start; justify-content:center; padding:2.5rem 1rem; min-height:calc(100vh - 70px);">
    <div style="width:100%; max-width:520px;">

        <div class="page-header fade-in">
            <h2>🔄 Transfer Funds</h2>
            <p>Send money to another BMS Bank account</p>
        </div>

        <!-- Sender info card -->
        <div class="card fade-in" style="margin-bottom:1rem; padding:1.25rem;">
            <div style="display:flex; align-items:center; gap:12px;">
                <div class="user-avatar" style="width:44px;height:44px;font-size:1rem;"><%= avatarLetter %></div>
                <div>
                    <div style="font-weight:600;"><%= user.getFullName() %></div>
                    <div style="font-size:0.85rem; color:var(--text-muted);">
                        <%= account.getAccountNumber() %> &bull;
                        Balance: <span style="color:var(--accent-green);">₹<%= String.format("%,.2f", account.getBalance()) %></span>
                    </div>
                </div>
            </div>
        </div>

        <!-- Error -->
        <% if (errorMsg != null && !errorMsg.isEmpty()) { %>
            <div class="alert alert-error" id="alert-error">⚠️ <%= errorMsg %></div>
        <% } %>

        <div class="card fade-in">
            <div class="form-card-header">
                <h3>Transfer Details</h3>
                <p class="text-muted text-small">Enter the recipient's account number and amount</p>
            </div>

            <form action="transfer" method="post" id="transfer-form">

                <div class="form-group">
                    <label for="toAccountNumber">Recipient Account Number</label>
                    <input
                        type="text"
                        id="toAccountNumber"
                        name="toAccountNumber"
                        class="form-control"
                        placeholder="e.g., BMS00002"
                        required
                        style="text-transform: uppercase;"
                    >
                    <span style="font-size:0.78rem; color:var(--text-muted); margin-top:4px; display:block;">
                        Your account: <strong><%= account.getAccountNumber() %></strong>
                    </span>
                </div>

                <div class="form-group">
                    <label for="amount">Transfer Amount (₹)</label>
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

                <div class="form-group">
                    <label for="description">Note / Description (Optional)</label>
                    <input
                        type="text"
                        id="description"
                        name="description"
                        class="form-control"
                        placeholder="e.g., Rent payment, Birthday gift..."
                        maxlength="100"
                    >
                </div>

                <!-- Transfer Summary (shown when user fills fields) -->
                <div id="transfer-summary" style="display:none; background:rgba(59,130,246,0.08); border:1px solid rgba(59,130,246,0.2); border-radius:8px; padding:14px; margin-bottom:1.25rem; font-size:0.9rem;">
                    <div style="display:flex; justify-content:space-between; margin-bottom:6px;">
                        <span style="color:var(--text-muted);">Sending To</span>
                        <span id="summary-to" style="font-weight:600;"></span>
                    </div>
                    <div style="display:flex; justify-content:space-between;">
                        <span style="color:var(--text-muted);">Amount</span>
                        <span id="summary-amount" style="font-weight:700; color:var(--accent-gold);"></span>
                    </div>
                </div>

                <button type="submit" class="btn btn-primary" id="btn-transfer-submit" style="background:linear-gradient(135deg,#3b82f6,#1d4ed8); color:white;">
                    🔄 Transfer Now
                </button>

            </form>

            <hr class="divider">
            <a href="dashboard" class="btn btn-secondary" style="width:100%;" id="btn-back">← Back to Dashboard</a>
        </div>

    </div>
</main>

<script>
    const toInput  = document.getElementById('toAccountNumber');
    const amtInput = document.getElementById('amount');
    const summary  = document.getElementById('transfer-summary');
    const sumTo    = document.getElementById('summary-to');
    const sumAmt   = document.getElementById('summary-amount');

    function updateSummary() {
        const to  = toInput.value.trim().toUpperCase();
        const amt = parseFloat(amtInput.value);
        if (to && amt > 0) {
            sumTo.textContent  = to;
            sumAmt.textContent = '₹' + amt.toLocaleString('en-IN', {minimumFractionDigits:2});
            summary.style.display = 'block';
        } else {
            summary.style.display = 'none';
        }
    }

    toInput.addEventListener('input', function() {
        this.value = this.value.toUpperCase();
        updateSummary();
    });
    amtInput.addEventListener('input', updateSummary);
</script>

</body>
</html>
