<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register — BMS Bank</title>
    <meta name="description" content="Create your BMS Bank account and start managing your finances today.">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<!-- =========================================================
     REGISTER PAGE
     
     CONCEPT: This form sends data to RegisterServlet (/register)
     which:
       1. Reads form fields
       2. Validates them
       3. Saves to 'users' table
       4. Creates an entry in 'accounts' table
       5. Redirects to login
     ========================================================= -->

<%
    // Already logged in? Go to dashboard
    if (session.getAttribute("user") != null) {
        response.sendRedirect("dashboard");
        return;
    }
    String errorMsg = (String) request.getAttribute("error");
%>

<div class="auth-page">
    <div class="auth-container" style="max-width: 500px;">

        <!-- Brand -->
        <div class="auth-logo">
            <div class="logo-badge">✨</div>
            <h1>Create Account</h1>
            <p>Join BMS Bank — it's completely free</p>
        </div>

        <!-- Error message -->
        <% if (errorMsg != null && !errorMsg.isEmpty()) { %>
            <div class="alert alert-error" id="alert-error">
                ⚠️ <%= errorMsg %>
            </div>
        <% } %>

        <!-- Registration Form -->
        <div class="card">
            <form action="register" method="post" id="register-form">

                <div class="form-group">
                    <label for="fullName">Full Name</label>
                    <input
                        type="text"
                        id="fullName"
                        name="fullName"
                        class="form-control"
                        placeholder="Nilesh Sharma"
                        required
                        minlength="2"
                    >
                </div>

                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input
                        type="email"
                        id="email"
                        name="email"
                        class="form-control"
                        placeholder="you@example.com"
                        required
                    >
                </div>

                <div class="form-group">
                    <label for="phone">Phone Number</label>
                    <input
                        type="tel"
                        id="phone"
                        name="phone"
                        class="form-control"
                        placeholder="+91 98765 43210"
                        pattern="[0-9+\- ]{7,15}"
                    >
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input
                        type="password"
                        id="password"
                        name="password"
                        class="form-control"
                        placeholder="Create a strong password"
                        required
                        minlength="6"
                    >
                </div>

                <div class="form-group">
                    <label for="confirmPassword">Confirm Password</label>
                    <input
                        type="password"
                        id="confirmPassword"
                        name="confirmPassword"
                        class="form-control"
                        placeholder="Repeat your password"
                        required
                    >
                    <span id="password-match-msg" style="font-size:0.8rem; margin-top:4px; display:block;"></span>
                </div>

                <br>
                <button type="submit" class="btn btn-primary" id="btn-register-submit">
                    🚀 Create My Account
                </button>

            </form>

            <hr class="divider">

            <p class="text-center text-small text-muted">
                Already have an account?
                <a href="login" id="link-to-login">Sign in here →</a>
            </p>
        </div>

        <p class="text-center text-small" style="margin-top:1.5rem;">
            <a href="index.jsp" style="color: var(--text-muted);">← Back to Home</a>
        </p>

    </div>
</div>

<!-- Client-side password match validation -->
<script>
    const password        = document.getElementById('password');
    const confirmPassword = document.getElementById('confirmPassword');
    const matchMsg        = document.getElementById('password-match-msg');
    const form            = document.getElementById('register-form');

    function checkPasswordMatch() {
        if (confirmPassword.value === '') {
            matchMsg.textContent = '';
            return;
        }
        if (password.value === confirmPassword.value) {
            matchMsg.textContent = '✅ Passwords match';
            matchMsg.style.color = '#10b981';
        } else {
            matchMsg.textContent = '❌ Passwords do not match';
            matchMsg.style.color = '#ef4444';
        }
    }

    confirmPassword.addEventListener('input', checkPasswordMatch);

    form.addEventListener('submit', function(e) {
        if (password.value !== confirmPassword.value) {
            e.preventDefault();
            matchMsg.textContent = '❌ Passwords do not match!';
            matchMsg.style.color = '#ef4444';
        }
    });
</script>

</body>
</html>
