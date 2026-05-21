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
 * SERVLET: WithdrawServlet
 * 
 * Handles money withdrawals.
 * 
 * KEY VALIDATION: Check if user has sufficient balance!
 * If balance < withdrawal amount → reject with error.
 */
@WebServlet("/withdraw")
public class WithdrawServlet extends HttpServlet {

    private AccountDAO     accountDAO     = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.getRequestDispatcher("withdraw.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User    user    = (User)    session.getAttribute("user");
        Account account = (Account) session.getAttribute("account");

        try {
            double amount = Double.parseDouble(request.getParameter("amount"));

            // Validate: must be positive
            if (amount <= 0) {
                request.setAttribute("error", "Withdrawal amount must be greater than 0.");
                request.getRequestDispatcher("withdraw.jsp").forward(request, response);
                return;
            }

            // Validate: check sufficient balance
            if (amount > account.getBalance()) {
                request.setAttribute("error",
                    "Insufficient balance! Your current balance is ₹" +
                    String.format("%.2f", account.getBalance()));
                request.getRequestDispatcher("withdraw.jsp").forward(request, response);
                return;
            }

            // Calculate new balance
            double newBalance = account.getBalance() - amount;

            // Update DB
            accountDAO.updateBalance(account.getAccountId(), newBalance);

            // Save transaction
            Transaction txn = new Transaction(
                account.getAccountId(),
                "WITHDRAWAL",
                amount,
                newBalance,
                "Withdrawal of ₹" + String.format("%.2f", amount)
            );
            transactionDAO.saveTransaction(txn);

            // Update session
            account.setBalance(newBalance);
            session.setAttribute("account", account);

            response.sendRedirect("dashboard?success=Withdrawn+₹" +
                String.format("%.2f", amount) + "+successfully!");

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid amount entered.");
            request.getRequestDispatcher("withdraw.jsp").forward(request, response);
        }
    }
}
