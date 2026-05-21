package com.banking.servlet;

import com.banking.dao.AccountDAO;
import com.banking.model.Account;
import com.banking.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * SERVLET: DashboardServlet
 * 
 * CONCEPT: AUTHENTICATION CHECK
 * Every protected page must check if the user is logged in.
 * If not, redirect them to the login page.
 * 
 * We check this by looking for "user" in the session.
 * If it's null → user is NOT logged in → redirect to login.
 */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private AccountDAO accountDAO = new AccountDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // ─── Authentication Check ─────────────────────────────
            HttpSession session = request.getSession(false);  // false = don't create new session
            if (session == null || session.getAttribute("user") == null) {
                response.sendRedirect("login.jsp?error=Please+login+to+continue");
                return;
            }

            // User is logged in — get fresh account data from DB
            User user = (User) session.getAttribute("user");
            Account account = accountDAO.getAccountByUserId(user.getUserId());

            // Update session with fresh balance info
            session.setAttribute("account", account);

            // Forward to dashboard JSP page
            request.getRequestDispatcher("dashboard.jsp").forward(request, response);
        } catch (Throwable t) {
            // Diagnostic Output: show exact stack trace to help diagnose 500 errors!
            response.setContentType("text/plain");
            java.io.PrintWriter out = response.getWriter();
            out.println("CRITICAL ERROR IN DASHBOARD SERVLET:");
            t.printStackTrace(out);
            out.flush();
        }
    }
}
