package com.banking.servlet;

import com.banking.dao.AccountDAO;
import com.banking.dao.DBConnection;
import com.banking.dao.UserDAO;
import com.banking.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * SERVLET: RegisterServlet
 *
 * @WebServlet("/register") maps this to URL /register
 * doGet()  → Show register page
 * doPost() → Process registration form
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserDAO    userDAO    = new UserDAO();
    private AccountDAO accountDAO = new AccountDAO();

    /** GET: Show the registration page */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

    /** POST: Handle the registration form submission */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ── Step 1: Test DB connection FIRST ──────────────────────────────
        // This will tell us immediately if the problem is the DB connection
        try {
            Connection testConn = DBConnection.getConnection();
            testConn.close();
        } catch (SQLException e) {
            // DB connection itself failed — show exact reason to user
            request.setAttribute("error",
                "❌ Cannot connect to database! Reason: " + e.getMessage() +
                " | Please check: 1) MySQL is running  2) Password is correct  3) banking_db exists");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // ── Step 2: Read form data ─────────────────────────────────────────
        String fullName = request.getParameter("fullName");
        String email    = request.getParameter("email");
        String password = request.getParameter("password");
        String phone    = request.getParameter("phone");

        // Null safety check
        if (fullName == null || email == null || password == null) {
            request.setAttribute("error", "All fields are required.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        fullName = fullName.trim();
        email    = email.trim();
        password = password.trim();
        phone    = (phone != null) ? phone.trim() : "";

        // ── Step 3: Check if email already exists ──────────────────────────
        if (userDAO.emailExists(email)) {
            request.setAttribute("error", "This email is already registered. Please login.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // ── Step 4: Create User object and save ────────────────────────────
        User newUser = new User(fullName, email, password, phone);
        boolean userSaved = userDAO.registerUser(newUser);

        if (userSaved) {
            // ── Step 5: Get userId to create account ───────────────────────
            User savedUser = userDAO.loginUser(email, password);

            if (savedUser != null) {
                accountDAO.createAccount(savedUser.getUserId());
            }

            // ── Step 6: Redirect to login with success ─────────────────────
            response.sendRedirect("login.jsp?success=Account+created+successfully!+Please+login.");

        } else {
            // Show the REAL error from DAO (DB error message)
            String dbError = userDAO.getLastError();
            String displayError = "Registration failed.";
            if (dbError != null && !dbError.isEmpty()) {
                displayError += " " + dbError;
            }
            request.setAttribute("error", displayError);
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
