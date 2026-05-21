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
 * SERVLET: TransferServlet
 * 
 * Handles fund transfer between two accounts.
 * 
 * CONCEPT: This is the most complex operation:
 *  - We need to update TWO accounts atomically
 *  - Sender's balance decreases
 *  - Receiver's balance increases
 *  - We record TWO transactions (TRANSFER_OUT and TRANSFER_IN)
 * 
 * FLOW:
 *  1. Get sender's account from session
 *  2. Get recipient's account number from form
 *  3. Find recipient's account in DB
 *  4. Validate: not transferring to yourself, sufficient balance
 *  5. Deduct from sender, add to receiver
 *  6. Save two transaction records
 */
@WebServlet("/transfer")
public class TransferServlet extends HttpServlet {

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
        request.getRequestDispatcher("transfer.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Account senderAccount = (Account) session.getAttribute("account");
        String  toAccountNum  = request.getParameter("toAccountNumber").trim().toUpperCase();
        String  description   = request.getParameter("description").trim();

        try {
            double amount = Double.parseDouble(request.getParameter("amount"));

            // ── Validation 1: Amount must be positive ────────────────
            if (amount <= 0) {
                request.setAttribute("error", "Transfer amount must be greater than 0.");
                request.getRequestDispatcher("transfer.jsp").forward(request, response);
                return;
            }

            // ── Validation 2: Can't transfer to yourself ─────────────
            if (toAccountNum.equals(senderAccount.getAccountNumber())) {
                request.setAttribute("error", "You cannot transfer money to your own account.");
                request.getRequestDispatcher("transfer.jsp").forward(request, response);
                return;
            }

            // ── Validation 3: Check sufficient balance ───────────────
            if (amount > senderAccount.getBalance()) {
                request.setAttribute("error",
                    "Insufficient balance! Available: ₹" +
                    String.format("%.2f", senderAccount.getBalance()));
                request.getRequestDispatcher("transfer.jsp").forward(request, response);
                return;
            }

            // ── Find recipient's account ─────────────────────────────
            Account receiverAccount = accountDAO.getAccountByNumber(toAccountNum);
            if (receiverAccount == null) {
                request.setAttribute("error", "Account number '" + toAccountNum + "' not found.");
                request.getRequestDispatcher("transfer.jsp").forward(request, response);
                return;
            }

            // ── Perform the Transfer ─────────────────────────────────
            double senderNewBalance   = senderAccount.getBalance() - amount;
            double receiverNewBalance = receiverAccount.getBalance() + amount;

            // Update both accounts in DB
            accountDAO.updateBalance(senderAccount.getAccountId(),   senderNewBalance);
            accountDAO.updateBalance(receiverAccount.getAccountId(), receiverNewBalance);

            // Save TRANSFER_OUT record for sender
            String note = (description.isEmpty() ? "Fund Transfer" : description);
            transactionDAO.saveTransaction(new Transaction(
                senderAccount.getAccountId(), "TRANSFER_OUT",
                amount, senderNewBalance,
                "Transfer to " + toAccountNum + " | " + note
            ));

            // Save TRANSFER_IN record for receiver
            transactionDAO.saveTransaction(new Transaction(
                receiverAccount.getAccountId(), "TRANSFER_IN",
                amount, receiverNewBalance,
                "Transfer from " + senderAccount.getAccountNumber() + " | " + note
            ));

            // Update session
            senderAccount.setBalance(senderNewBalance);
            session.setAttribute("account", senderAccount);

            response.sendRedirect("dashboard?success=₹" +
                String.format("%.2f", amount) + "+transferred+to+" + toAccountNum + "+successfully!");

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid amount entered.");
            request.getRequestDispatcher("transfer.jsp").forward(request, response);
        }
    }
}
