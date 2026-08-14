package com.ekoclub.gestion.filter;

import com.ekoclub.gestion.model.Person;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/api/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String path = req.getServletPath();

        // Allow auth endpoints
        if (path.startsWith("/api/auth")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.setStatus(401);
            res.setContentType("application/json");
            res.getWriter().print("{\"error\":\"Accesso negato. Effettua il login.\"}");
            return;
        }

        Person user = (Person) session.getAttribute("user");
        String method = req.getMethod();

        boolean isAdmin = user.hasRole("AMMINISTRATORE");
        boolean isAccountant = user.hasRole("AMMINISTRATIVO");

        // RBAC logic for viewing (GET)
        if ("GET".equalsIgnoreCase(method)) {
            if (path.startsWith("/api/persons") && !isAdmin) {
                res.setStatus(403);
                res.getWriter().print("{\"error\":\"Solo gli Amministratori possono visualizzare i membri\"}");
                return;
            }
            if (path.startsWith("/api/transactions") && !isAdmin && !isAccountant) {
                res.setStatus(403);
                res.getWriter().print("{\"error\":\"Solo Amministratori o Amministrativi possono visualizzare la contabilità\"}");
                return;
            }
        }
        // RBAC logic for POST/PUT/DELETE
        else {
            if (path.startsWith("/api/transactions") && !isAdmin && !isAccountant) {
                res.setStatus(403);
                res.getWriter().print("{\"error\":\"Solo Amministratori o Amministrativi possono modificare la contabilità\"}");
                return;
            } else if (!path.startsWith("/api/transactions") && !isAdmin) {
                res.setStatus(403);
                res.getWriter().print("{\"error\":\"Solo gli Amministratori possono modificare questi dati\"}");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
