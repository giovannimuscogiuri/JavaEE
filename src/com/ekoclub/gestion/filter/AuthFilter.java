package com.ekoclub.gestion.filter;

import com.ekoclub.gestion.model.Person;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String path = req.getServletPath();

        // Allow static resources and auth endpoints
        if (path.startsWith("/css/") || path.equals("/login.jsp") || path.equals("/login") || path.equals("/logout")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        Person user = (Person) session.getAttribute("user");
        String method = req.getMethod();

        boolean isAdmin = user.hasRole("AMMINISTRATORE");
        boolean isAccountant = user.hasRole("AMMINISTRATIVO");

        // Set user attributes for JSP rendering
        req.setAttribute("currentUser", user);
        req.setAttribute("isAdmin", isAdmin);
        req.setAttribute("isAccountant", isAccountant);

        // RBAC logic for viewing (GET)
        if ("GET".equalsIgnoreCase(method)) {
            if (path.equals("/persons") && !isAdmin) {
                res.sendError(HttpServletResponse.SC_FORBIDDEN, "Solo gli Amministratori possono visualizzare i membri");
                return;
            }
            if (path.equals("/transactions") && !isAdmin && !isAccountant) {
                res.sendError(HttpServletResponse.SC_FORBIDDEN, "Solo Amministratori o Amministrativi possono visualizzare la contabilità");
                return;
            }
        }
        // RBAC logic for POST (Modifications)
        else if ("POST".equalsIgnoreCase(method)) {
            if (path.equals("/transactions") && !isAdmin && !isAccountant) {
                res.sendError(HttpServletResponse.SC_FORBIDDEN, "Solo Amministratori o Amministrativi possono modificare la contabilità");
                return;
            } else if (!path.equals("/transactions") && !isAdmin) {
                res.sendError(HttpServletResponse.SC_FORBIDDEN, "Solo gli Amministratori possono modificare questi dati");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
