package com.ekoclub.gestion.servlet;
import com.ekoclub.gestion.dao.*;
import com.ekoclub.gestion.model.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.time.LocalDate;

@WebServlet("/projects")
public class ProjectServlet extends HttpServlet {
    private ProjectDAO dao = new ProjectDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("projects", dao.getAllProjects());
        req.getRequestDispatcher("/WEB-INF/views/projects.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Project p = new Project();
        p.setName(req.getParameter("name"));
        p.setDescription(req.getParameter("description"));
        p.setStatus(req.getParameter("status"));
        p.setStartDate(LocalDate.now());

        dao.saveProject(p);
        resp.sendRedirect(req.getContextPath() + "/projects");
    }
}
