package com.ekoclub.gestion.servlet;
import com.ekoclub.gestion.dao.*;
import com.ekoclub.gestion.model.*;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/api/persons")
public class PersonServlet extends HttpServlet {
    private PersonDAO dao = new PersonDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().print(gson.toJson(dao.getAllPersons()));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        BufferedReader r=req.getReader();
        StringBuilder sb=new StringBuilder();
        String l;
        while((l=r.readLine())!=null)sb.append(l);

        JsonObject json = gson.fromJson(sb.toString(), JsonObject.class);
        Person p = gson.fromJson(json, Person.class);

        Long roleId = 2L; // default UTENTE
        if (json.has("roleId") && !json.get("roleId").isJsonNull()) {
            roleId = json.get("roleId").getAsLong();
        }

        dao.savePerson(p, roleId);

        // Reload person to return with roles
        Person savedP = null;
        for (Person np : dao.getAllPersons()) {
            if (np.getId().equals(p.getId())) {
                savedP = np;
                break;
            }
        }

        resp.setContentType("application/json");
        resp.getWriter().print(gson.toJson(savedP != null ? savedP : p));
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idStr = req.getParameter("id");
        String roleIdStr = req.getParameter("roleId");

        if (idStr == null || roleIdStr == null) {
            resp.setStatus(400);
            return;
        }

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

            resp.setStatus(200);
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(500);
        }
    }
}
