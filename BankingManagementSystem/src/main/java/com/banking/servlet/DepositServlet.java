package com.banking.servlet;

import com.banking.dao.AccountDAO;
import com.banking.dao.TransactionDAO;
import com.banking.model.Account;
import com.banking.model.Transaction;
import com.banking.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * SERVLET: DepositServlet
 * 
 * Handles money deposits.
 * 
 * FLOW (POST):
 *  1. Check user is logged in
 *  2. Get the deposit amount from the form
 *  3. Validate: amount must be > 0
 *  4. Add amount to current balance
 *  5. Update balance in DB (AccountDAO)
 *  6. Save a DEPOSIT transaction record (TransactionDAO)
 *  7. Update session with new balance
 *  8. Redirect to dashboard with success message
 */
@WebServlet("/deposit")
public class DepositServlet extends HttpServlet {

    private AccountDAO     accountDAO     = new AccountDAO();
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
        request.getRequestDispatcher("deposit.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Auth check
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User    user    = (User)    session.getAttribute("user");
        Account account = (Account) session.getAttribute("account");

        try {
            double amount = Double.parseDouble(request.getParameter("amount"));

            // Validate amount
            if (amount <= 0) {
                request.setAttribute("error", "Deposit amount must be greater than 0.");
                request.getRequestDispatcher("deposit.jsp").forward(request, response);
                return;
            }

            // Calculate new balance
            double newBalance = account.getBalance() + amount;

            // Update DB balance
            accountDAO.updateBalance(account.getAccountId(), newBalance);

            // Save transaction record
            Transaction txn = new Transaction(
                account.getAccountId(),
                "DEPOSIT",
                amount,
                newBalance,
                "Deposit of ₹" + String.format("%.2f", amount)
            );
            transactionDAO.saveTransaction(txn);

            // Update session with new balance
            account.setBalance(newBalance);
            session.setAttribute("account", account);

            // Redirect with success
            response.sendRedirect("dashboard?success=Deposited+₹" +
                String.format("%.2f", amount) + "+successfully!");

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid amount entered.");
            request.getRequestDispatcher("deposit.jsp").forward(request, response);
        }
    }
}
