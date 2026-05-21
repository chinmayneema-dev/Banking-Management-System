package com.banking.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * SERVLET: LogoutServlet
 * 
 * CONCEPT: To log out a user, we simply destroy their session.
 * session.invalidate() removes ALL session attributes and ends the session.
 * After this, if they try to access any protected page, 
 * the auth check will fail and redirect them to login.
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get existing session (don't create a new one)
        HttpSession session = request.getSession(false);

        // Destroy the session if it exists
        if (session != null) {
            session.invalidate();  // Clears user, account, and all other session data
        }

        // Redirect to login page
        response.sendRedirect("login.jsp?success=You+have+been+logged+out+successfully.");
    }
}
