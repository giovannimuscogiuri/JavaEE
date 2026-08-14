package com.ekoclub.gestion.servlet;
import com.ekoclub.gestion.dao.*;
import com.ekoclub.gestion.model.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

@WebServlet("/persons")
public class PersonServlet extends HttpServlet {
    private PersonDAO dao = new PersonDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("persons", dao.getAllPersons());
        req.getRequestDispatcher("/WEB-INF/views/persons.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String action = req.getParameter("action");

        if ("updateRole".equals(action)) {
            updateRole(req, resp);
            return;
        }

        Person p = new Person();
        p.setFirstName(req.getParameter("firstName"));
        p.setLastName(req.getParameter("lastName"));
        p.setEmail(req.getParameter("email"));
        p.setPassword(req.getParameter("password"));
        p.setJoinedDate(LocalDate.now());

        Long roleId = 2L;
        String roleParam = req.getParameter("roleId");
        if (roleParam != null && !roleParam.isEmpty()) {
            roleId = Long.parseLong(roleParam);
        }

        dao.savePerson(p, roleId);
        resp.sendRedirect(req.getContextPath() + "/persons");
    }

    private void updateRole(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idStr = req.getParameter("id");
        String roleIdStr = req.getParameter("roleId");

        if (idStr != null && roleIdStr != null) {
            try (Connection c = DatabaseConnection.getConnection();
                 PreparedStatement del = c.prepareStatement("DELETE FROM person_role WHERE person_id = ?");
                 PreparedStatement ins = c.prepareStatement("INSERT INTO person_role (person_id, role_id) VALUES (?, ?)")) {

                long pId = Long.parseLong(idStr);
                long rId = Long.parseLong(roleIdStr);

                del.setLong(1, pId);
                del.executeUpdate();

                ins.setLong(1, pId);
                ins.setLong(2, rId);
                ins.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        resp.sendRedirect(req.getContextPath() + "/persons");
    }
}
