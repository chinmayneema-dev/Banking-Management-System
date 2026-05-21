<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.banking.model.User, com.banking.model.Account" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard — BMS Bank</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="page-wrapper">

<%-- =========================================================
     DASHBOARD PAGE
     
     CONCEPT: JSP EXPRESSION LANGUAGE (EL)
     ${sessionScope.user.fullName} reads 'user' from session.
     
     CONCEPT: JSP SCRIPTLETS
     Let us write Java code directly in the HTML.
     
     This page is PROTECTED — DashboardServlet checks login.
     ========================================================= --%>

<%
    // Safety check: if session is invalid, go to login
    // (DashboardServlet already checks, but this is a double safety)
    User    user    = (User)    session.getAttribute("user");
    Account account = (Account) session.getAttribute("account");

    if (user == null || account == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    // Read success message from URL (e.g., after deposit)
    String successMsg = request.getParameter("success");

    // Get first letter of name for avatar
    String avatarLetter = user.getFullName().substring(0, 1).toUpperCase();
%>

<!-- ─── NAVBAR ──────────────────────────────────────────── -->
<nav class="navbar">
    <div class="navbar-brand">
        <div class="logo-icon">🏦</div>
        BMS Bank
    </div>

    <ul class="navbar-nav">
        <li><a href="dashboard" class="active" id="nav-dashboard">🏠 Dashboard</a></li>
        <li><a href="deposit"   id="nav-deposit">💰 Deposit</a></li>
        <li><a href="withdraw"  id="nav-withdraw">💸 Withdraw</a></li>
        <li><a href="transfer"  id="nav-transfer">🔄 Transfer</a></li>
        <li><a href="history"   id="nav-history">📜 History</a></li>
    </ul>

    <div class="navbar-user">
        <!-- Show user's first letter in avatar -->
        <div class="user-avatar"><%= avatarLetter %></div>
        <span style="color: var(--text-secondary); font-size: 0.9rem;">
            <%= user.getFullName().split(" ")[0] %>
        </span>
        <a href="logout" class="btn btn-danger" style="padding: 8px 16px; font-size:0.85rem;" id="btn-logout">
            Logout
        </a>
    </div>
</nav>

<!-- ─── MAIN CONTENT ─────────────────────────────────────── -->
<main class="main-content">

    <!-- Success message (after deposit/withdraw/transfer) -->
    <% if (successMsg != null && !successMsg.isEmpty()) { %>
        <div class="alert alert-success slide-in" id="alert-success">
            ✅ <%= successMsg %>
        </div>
    <% } %>

    <!-- Page Header -->
    <div class="page-header fade-in">
        <h2>Good day, <%= user.getFullName() %>! 👋</h2>
        <p>Here's an overview of your account</p>
    </div>

    <!-- ── Balance Card ──────────────────────────────────── -->
    <div class="balance-card fade-in">
        <div class="balance-label">💳 Available Balance</div>
        <div class="balance-amount">
            <span class="currency">₹</span>
            <%= String.format("%,.2f", account.getBalance()) %>
        </div>
        <div class="balance-meta">
            <div class="balance-meta-item">
                <label>Account Number</label>
                <span><%= account.getAccountNumber() %></span>
            </div>
            <div class="balance-meta-item">
                <label>Account Type</label>
                <span><%= account.getAccountType() %></span>
            </div>
            <div class="balance-meta-item">
                <label>Account Holder</label>
                <span><%= user.getFullName() %></span>
            </div>
        </div>
    </div>

    <!-- ── Quick Actions Grid ────────────────────────────── -->
    <h3 style="margin: 2rem 0 0.5rem; color: var(--text-secondary); font-size:0.85rem; text-transform:uppercase; letter-spacing:0.1em;">
        Quick Actions
    </h3>
    <div class="actions-grid">

        <a href="deposit" class="action-card" id="action-deposit">
            <div class="action-icon green">💰</div>
            <div>
                <div class="action-label">Deposit</div>
                <div class="action-desc">Add money to your account</div>
            </div>
        </a>

        <a href="withdraw" class="action-card" id="action-withdraw">
            <div class="action-icon red">💸</div>
            <div>
                <div class="action-label">Withdraw</div>
                <div class="action-desc">Take money from your account</div>
            </div>
        </a>

        <a href="transfer" class="action-card" id="action-transfer">
            <div class="action-icon blue">🔄</div>
            <div>
                <div class="action-label">Transfer</div>
                <div class="action-desc">Send money to another account</div>
            </div>
        </a>

        <a href="history" class="action-card" id="action-history">
            <div class="action-icon purple">📜</div>
            <div>
                <div class="action-label">History</div>
                <div class="action-desc">View all your transactions</div>
            </div>
        </a>

    </div>

    <!-- ── Account Details Card ──────────────────────────── -->
    <div style="margin-top: 2rem;">
        <h3 style="color: var(--text-secondary); font-size:0.85rem; text-transform:uppercase; letter-spacing:0.1em; margin-bottom:0.75rem;">
            Account Details
        </h3>
        <div class="card fade-in">
            <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem;">
                <div>
                    <div style="font-size:0.8rem; color:var(--text-muted); text-transform:uppercase; letter-spacing:0.08em;">Full Name</div>
                    <div style="margin-top:4px; font-weight:600;"><%= user.getFullName() %></div>
                </div>
                <div>
                    <div style="font-size:0.8rem; color:var(--text-muted); text-transform:uppercase; letter-spacing:0.08em;">Email</div>
                    <div style="margin-top:4px; font-weight:600;"><%= user.getEmail() %></div>
                </div>
                <div>
                    <div style="font-size:0.8rem; color:var(--text-muted); text-transform:uppercase; letter-spacing:0.08em;">Phone</div>
                    <div style="margin-top:4px; font-weight:600;"><%= (user.getPhone() != null ? user.getPhone() : "Not provided") %></div>
                </div>
                <div>
                    <div style="font-size:0.8rem; color:var(--text-muted); text-transform:uppercase; letter-spacing:0.08em;">Member Since</div>
                    <div style="margin-top:4px; font-weight:600;"><%= (account.getCreatedAt() != null ? account.getCreatedAt().substring(0, 10) : "N/A") %></div>
                </div>
            </div>
        </div>
    </div>

</main>

<footer class="footer">
    &copy; 2025 BMS Bank &mdash; Banking Management System
</footer>

</body>
</html>
