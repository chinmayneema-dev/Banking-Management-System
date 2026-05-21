package com.banking.servlet;

import com.banking.dao.AccountDAO;
import com.banking.dao.UserDAO;
import com.banking.model.Account;
import com.banking.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * SERVLET: LoginServlet
 * 
 * CONCEPT: SESSION MANAGEMENT
 * After a user logs in, we store their info in an HttpSession.
 * A Session is like a temporary memory box on the server that 
 * remembers who you are between page requests.
 * 
 * session.setAttribute("user", user)  → Store the logged-in user
 * session.getAttribute("user")        → Retrieve it on any other page
 * session.invalidate()                → Clear session on logout
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserDAO    userDAO    = new UserDAO();
    private AccountDAO accountDAO = new AccountDAO();

    /**
     * GET: Show the login page
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    /**
     * POST: Validate login credentials
     * 
     * FLOW:
     *  1. Read email and password from form
     *  2. Query DB to check if they match
     *  3. If valid → create session, redirect to dashboard
     *  4. If invalid → show error on login page
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String email    = request.getParameter("email").trim();
            String password = request.getParameter("password").trim();

            // Query the database
            User user = userDAO.loginUser(email, password);

            if (user != null) {
                // Valid credentials! Fetch the user's bank account
                Account account = accountDAO.getAccountByUserId(user.getUserId());

                // Create a SESSION and store user + account info
                HttpSession session = request.getSession();
                session.setAttribute("user",    user);
                session.setAttribute("account", account);
                session.setMaxInactiveInterval(30 * 60);  // Session expires after 30 minutes

                // Redirect to dashboard
                response.sendRedirect("dashboard");
            } else {
                // Invalid credentials
                request.setAttribute("error", "Invalid email or password. Please try again.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (Throwable t) {
            // Diagnostic Output: show exact stack trace to help diagnose 500 errors!
            response.setContentType("text/plain");
            java.io.PrintWriter out = response.getWriter();
            out.println("CRITICAL ERROR IN LOGIN SERVLET POST:");
            t.printStackTrace(out);
            out.flush();
        }
    }
}
