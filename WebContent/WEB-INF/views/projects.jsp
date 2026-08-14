<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ekoclub.gestion.model.Project" %>
<jsp:include page="header.jsp" />

<div class="container" style="padding-top: 80px;">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="text-success fw-bold"><i class="bi bi-diagram-3-fill me-2"></i>Elenco Progetti</h2>
    </div>

    <% if ((Boolean) request.getAttribute("isAdmin")) { %>
    <div class="card mb-5 shadow border-0 rounded-3">
        <div class="card-header card-header-custom rounded-top-3">
            <h5 class="card-title mb-0"><i class="bi bi-folder-plus me-2"></i>Crea Nuovo Progetto</h5>
        </div>
        <div class="card-body p-4">
            <form action="${pageContext.request.contextPath}/projects" method="POST" class="row g-3">
                <div class="col-md-6">
                    <label class="form-label text-muted">Nome Progetto</label>
                    <input type="text" name="name" class="form-control" placeholder="Es. Pulizia Spiaggia" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label text-muted">Stato Attuale</label>
                    <select name="status" class="form-select">
                        <option value="ATTIVO">🟢 Attivo</option>
                        <option value="COMPLETATO">🔵 Completato</option>
                        <option value="IN_PAUSA">🟠 In Pausa</option>
                    </select>
                </div>
                <div class="col-12 mt-3">
                    <label class="form-label text-muted">Descrizione</label>
                    <input type="text" name="description" class="form-control" placeholder="Breve descrizione delle attività previste...">
                </div>
                <div class="col-12 mt-4 text-end">
                    <button type="submit" class="btn btn-success px-4"><i class="bi bi-save me-2"></i>Salva Progetto</button>
                </div>
            </form>
        </div>
    </div>
    <% } %>

    <div class="card shadow border-0 rounded-3 overflow-hidden">
        <div class="table-responsive">
            <table class="table table-hover mb-0">
                <thead class="table-success">
                    <tr>
                        <th><i class="bi bi-hash"></i> ID</th>
                        <th><i class="bi bi-tag"></i> Nome</th>
                        <th>Stato</th>
                        <th><i class="bi bi-card-text"></i> Descrizione</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                    List<Project> projects = (List<Project>) request.getAttribute("projects");
                    if (projects != null) {
                        for (Project p : projects) {
                            String status = p.getStatus() != null ? p.getStatus() : "N/D";
                            String badgeClass = "bg-secondary";
                            if ("ATTIVO".equals(status)) badgeClass = "bg-success";
                            if ("COMPLETATO".equals(status)) badgeClass = "bg-primary";
                            if ("IN_PAUSA".equals(status)) badgeClass = "bg-warning text-dark";
                    %>
                    <tr>
                        <td><%= p.getId() %></td>
                        <td class="fw-bold"><%= p.getName() %></td>
                        <td><span class="badge <%= badgeClass %>"><%= status %></span></td>
                        <td class="text-muted"><%= p.getDescription() != null ? p.getDescription() : "<span class='fst-italic'>-</span>" %></td>
                    </tr>
                    <%  }
                    } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />
