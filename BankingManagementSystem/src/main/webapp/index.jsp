<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>BMS Bank — Secure Online Banking</title>
    <meta name="description" content="Modern Banking Management System. Manage your account, transfer funds, and track transactions securely.">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<!-- =========================================================
     LANDING PAGE (index.jsp)
     
     CONCEPT: This is the first page a user sees.
     If the user is already logged in (session exists),
     we redirect them directly to the dashboard.
     ========================================================= -->

<%
    // Check if user is already logged in
    // If yes, skip landing page and go straight to dashboard
    if (session.getAttribute("user") != null) {
        response.sendRedirect("dashboard");
        return;
    }
%>

<div class="hero-section">

    <!-- Animated badge -->
    <div class="hero-badge">
        🏦 Trusted Banking Platform
    </div>

    <!-- Main headline -->
    <h1 class="hero-title">
        Banking Made<br>
        <span>Simple & Secure</span>
    </h1>

    <!-- Subtitle -->
    <p class="hero-subtitle">
        Manage your finances with ease. Deposit, withdraw, transfer funds, 
        and track every transaction — all in one beautiful dashboard.
    </p>

    <!-- CTA Buttons -->
    <div class="hero-buttons">
        <a href="register" class="btn btn-primary" id="btn-get-started">
            🚀 Get Started — It's Free
        </a>
        <a href="login" class="btn btn-secondary" id="btn-login">
            Sign In to Your Account
        </a>
    </div>

    <!-- Trust features -->
    <div class="hero-features">
        <div class="hero-feature">
            <span class="dot"></span>
            Instant Deposits
        </div>
        <div class="hero-feature">
            <span class="dot"></span>
            Secure Transfers
        </div>
        <div class="hero-feature">
            <span class="dot"></span>
            Full Transaction History
        </div>
        <div class="hero-feature">
            <span class="dot"></span>
            24/7 Access
        </div>
    </div>

</div>

<footer class="footer">
    &copy; 2025 BMS Bank &mdash; Banking Management System &bull; Built with Java &amp; JSP
</footer>

</body>
</html>
