package com.ekoclub.gestion.servlet;

import com.ekoclub.gestion.dao.PersonDAO;
import com.ekoclub.gestion.model.Person;
import com.ekoclub.gestion.util.SecurityUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = {"/login", "/logout"})
public class AuthServlet extends HttpServlet {
    private PersonDAO dao = new PersonDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        if ("/logout".equals(path)) {
            HttpSession session = req.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/login".equals(path)) {
            String email = req.getParameter("email");
            String plainPassword = req.getParameter("password");

            if (email == null || plainPassword == null) {
                resp.sendRedirect("login.jsp?error=Missing+credentials");
                return;
            }

            String hashed = SecurityUtils.hashSHA256(plainPassword);
            Person p = dao.authenticate(email, hashed);

            if (p != null) {
                HttpSession session = req.getSession(true);
                session.setAttribute("user", p);
                resp.sendRedirect(req.getContextPath() + "/");
            } else {
                resp.sendRedirect("login.jsp?error=Invalid+credentials");
            }
        }
    }
}
