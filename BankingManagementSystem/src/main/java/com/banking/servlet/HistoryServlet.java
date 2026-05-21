package com.banking.servlet;

import com.banking.dao.TransactionDAO;
import com.banking.model.Account;
import com.banking.model.Transaction;
import com.banking.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * SERVLET: HistoryServlet
 * 
 * Fetches and displays all transactions for the logged-in user.
 * 
 * CONCEPT: request.setAttribute() passes data from Servlet → JSP.
 * In JSP, we read it with ${transactions} or JSTL <c:forEach>.
 */
@WebServlet("/history")
public class HistoryServlet extends HttpServlet {

    private TransactionDAO transactionDAO = new TransactionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Auth check
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Account account = (Account) session.getAttribute("account");

        // Fetch all transactions from DB
        List<Transaction> transactions = transactionDAO.getTransactionsByAccountId(account.getAccountId());

        // Pass the list to JSP using request attribute
        request.setAttribute("transactions", transactions);

        // Forward to transaction history JSP
        request.getRequestDispatcher("transaction-history.jsp").forward(request, response);
    }
}
