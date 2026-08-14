<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ekoclub.gestion.model.Person" %>
<%@ page import="com.ekoclub.gestion.model.Role" %>
<%@ page import="java.util.stream.Collectors" %>
<jsp:include page="header.jsp" />

<div class="container" style="padding-top: 80px;">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="text-success fw-bold"><i class="bi bi-people-fill me-2"></i>Elenco Membri</h2>
    </div>

    <% if ((Boolean) request.getAttribute("isAdmin")) { %>
    <div class="card mb-5 shadow border-0 rounded-3">
        <div class="card-header card-header-custom rounded-top-3">
            <h5 class="card-title mb-0"><i class="bi bi-person-plus-fill me-2"></i>Aggiungi Nuovo Membro</h5>
        </div>
        <div class="card-body p-4">
            <form action="${pageContext.request.contextPath}/persons" method="POST" class="row g-3">
                <input type="hidden" name="action" value="add">
                <div class="col-md-3">
                    <label class="form-label text-muted">Nome</label>
                    <input type="text" name="firstName" class="form-control" placeholder="Inserisci nome" required>
                </div>
                <div class="col-md-3">
                    <label class="form-label text-muted">Cognome</label>
                    <input type="text" name="lastName" class="form-control" placeholder="Inserisci cognome" required>
                </div>
                <div class="col-md-3">
                    <label class="form-label text-muted">Email</label>
                    <input type="email" name="email" class="form-control" placeholder="nome@esempio.com" required>
                </div>
                <div class="col-md-3">
                    <label class="form-label text-muted">Password Temporanea</label>
                    <input type="password" name="password" class="form-control" placeholder="password123" required>
                </div>
                <div class="col-md-4 mt-3">
                    <label class="form-label text-muted">Ruolo</label>
                    <select name="roleId" class="form-select border-success">
                        <option value="2" selected>👤 UTENTE (Solo Lettura Progetti)</option>
                        <option value="3">💶 AMMINISTRATIVO (Gestione Contabilità)</option>
                        <option value="1">👑 AMMINISTRATORE (Accesso Totale)</option>
                    </select>
                </div>
                <div class="col-12 mt-4 text-end">
                    <button type="submit" class="btn btn-success px-4"><i class="bi bi-save me-2"></i>Salva Membro</button>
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
                        <th>Nome</th>
                        <th>Cognome</th>
                        <th><i class="bi bi-envelope"></i> Email</th>
                        <th>Ruolo</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                    List<Person> persons = (List<Person>) request.getAttribute("persons");
                    if (persons != null) {
                        for (Person p : persons) {
                            long roleId = (p.getRoles() != null && !p.getRoles().isEmpty()) ? p.getRoles().get(0).getId() : 2;
                    %>
                    <tr>
                        <td><%= p.getId() %></td>
                        <td class="fw-medium"><%= p.getFirstName() %></td>
                        <td class="fw-medium"><%= p.getLastName() %></td>
                        <td class="text-muted"><%= p.getEmail() != null ? p.getEmail() : "<span class='fst-italic'>Non specificata</span>" %></td>
                        <td>
                            <% if ((Boolean) request.getAttribute("isAdmin")) { %>
                            <form action="${pageContext.request.contextPath}/persons" method="POST" style="margin: 0;">
                                <input type="hidden" name="action" value="updateRole">
                                <input type="hidden" name="id" value="<%= p.getId() %>">
                                <select name="roleId" class="form-select form-select-sm" onchange="this.form.submit()">
                                    <option value="1" <%= roleId == 1 ? "selected" : "" %>>👑 AMMINISTRATORE</option>
                                    <option value="2" <%= roleId == 2 ? "selected" : "" %>>👤 UTENTE</option>
                                    <option value="3" <%= roleId == 3 ? "selected" : "" %>>💶 AMMINISTRATIVO</option>
                                </select>
                            </form>
                            <% } else { %>
                                <span class="badge bg-secondary"><%= p.getRoles().stream().map(Role::getName).collect(Collectors.joining(", ")) %></span>
                            <% } %>
                        </td>
                    </tr>
                    <%  }
                    } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />
