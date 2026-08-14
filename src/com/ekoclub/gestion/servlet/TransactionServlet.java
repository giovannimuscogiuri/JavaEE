package com.ekoclub.gestion.servlet;
import com.ekoclub.gestion.dao.*;
import com.ekoclub.gestion.model.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@WebServlet("/transactions")
public class TransactionServlet extends HttpServlet {
    private TransactionDAO dao = new TransactionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("transactions", dao.getAllTransactions());
        req.getRequestDispatcher("/WEB-INF/views/transactions.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Transaction t = new Transaction();
        t.setType(req.getParameter("type"));
        t.setDescription(req.getParameter("description"));

        String amountStr = req.getParameter("amount");
        if(amountStr != null && !amountStr.isEmpty()) {
            t.setAmount(new BigDecimal(amountStr));
        }

        t.setTransactionDate(LocalDate.now());

        dao.saveTransaction(t);
        resp.sendRedirect(req.getContextPath() + "/transactions");
    }
}
