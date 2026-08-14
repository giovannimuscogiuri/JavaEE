package com.ekoclub.gestion.servlet;

import com.ekoclub.gestion.dao.PersonDAO;
import com.ekoclub.gestion.model.Person;
import com.ekoclub.gestion.util.SecurityUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet(urlPatterns = {"/api/auth/login", "/api/auth/logout", "/api/auth/me"})
public class AuthServlet extends HttpServlet {
    private PersonDAO dao = new PersonDAO();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getServletPath();
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        if ("/api/auth/login".equals(path)) {
            BufferedReader r = req.getReader();
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = r.readLine()) != null) sb.append(line);

            JsonObject credentials = gson.fromJson(sb.toString(), JsonObject.class);
            String email = credentials.get("email").getAsString();
            String plainPassword = credentials.get("password").getAsString();
            String hashed = SecurityUtils.hashSHA256(plainPassword);

            Person p = dao.authenticate(email, hashed);
            if (p != null) {
                HttpSession session = req.getSession(true);
                session.setAttribute("user", p);
                resp.getWriter().print(gson.toJson(p));
            } else {
                resp.setStatus(401);
                resp.getWriter().print("{\"error\":\"Credenziali non valide\"}");
            }
        } else if ("/api/auth/logout".equals(path)) {
            HttpSession session = req.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            resp.getWriter().print("{\"success\":true}");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if ("/api/auth/me".equals(req.getServletPath())) {
            resp.setContentType("application/json");
            resp.setCharacterEncoding("UTF-8");
            HttpSession session = req.getSession(false);
            if (session != null && session.getAttribute("user") != null) {
                Person p = (Person) session.getAttribute("user");
                resp.getWriter().print(gson.toJson(p));
            } else {
                resp.setStatus(401);
                resp.getWriter().print("{\"error\":\"Non autenticato\"}");
            }
        }
    }
}
