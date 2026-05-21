<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login — BMS Bank</title>
    <meta name="description" content="Sign in to your BMS Bank account to manage your finances.">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<!-- =========================================================
     LOGIN PAGE
     
     CONCEPT: This page shows a form.
     When submitted, the form sends a POST request to /login
     (handled by LoginServlet.java)
     
     HOW ERROR MESSAGES WORK:
     - LoginServlet sets: request.setAttribute("error", "msg")
     - JSP reads it with: <%= request.getAttribute("error") %>
     ========================================================= -->

<%
    // If already logged in, redirect to dashboard
    if (session.getAttribute("user") != null) {
        response.sendRedirect("dashboard");
        return;
    }

    // Read success message (from registration redirect) and error
    String successMsg = request.getParameter("success");
    String errorMsg   = (String) request.getAttribute("error");
    String errorParam = request.getParameter("error");
%>

<div class="auth-page">
    <div class="auth-container">

        <!-- Logo / Brand -->
        <div class="auth-logo">
            <div class="logo-badge">🏦</div>
            <h1>Welcome Back</h1>
            <p>Sign in to access your account</p>
        </div>

        <!-- Success alert (shown after registration) -->
        <% if (successMsg != null && !successMsg.isEmpty()) { %>
            <div class="alert alert-success" id="alert-success">
                ✅ <%= successMsg %>
            </div>
        <% } %>

        <!-- Error alert (shown for bad login) -->
        <% if (errorMsg != null && !errorMsg.isEmpty()) { %>
            <div class="alert alert-error" id="alert-error">
                ⚠️ <%= errorMsg %>
            </div>
        <% } %>
        <% if (errorParam != null && !errorParam.isEmpty()) { %>
            <div class="alert alert-error" id="alert-error-param">
                ⚠️ <%= errorParam %>
            </div>
        <% } %>

        <!-- Login Form -->
        <div class="card">
            <!--
                ACTION="/login" → sends request to LoginServlet
                METHOD="post"   → calls doPost() in LoginServlet
            -->
            <form action="login" method="post" id="login-form">

                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input
                        type="email"
                        id="email"
                        name="email"
                        class="form-control"
                        placeholder="you@example.com"
                        required
                        autocomplete="email"
                    >
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input
                        type="password"
                        id="password"
                        name="password"
                        class="form-control"
                        placeholder="Enter your password"
                        required
                        autocomplete="current-password"
                    >
                </div>

                <br>
                <button type="submit" class="btn btn-primary" id="btn-login-submit">
                    🔐 Sign In
                </button>

            </form>

            <hr class="divider">

            <p class="text-center text-small text-muted">
                Don't have an account?
                <a href="register" id="link-register">Create one here →</a>
            </p>
        </div>

        <p class="text-center text-small" style="margin-top:1.5rem;">
            <a href="index.jsp" style="color: var(--text-muted);">← Back to Home</a>
        </p>

    </div>
</div>

</body>
</html>
