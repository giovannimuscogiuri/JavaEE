<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ekoclub.gestion.model.Transaction" %>
<jsp:include page="header.jsp" />

<div class="container" style="padding-top: 80px;">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="text-success fw-bold"><i class="bi bi-wallet2 me-2"></i>Registro Contabile</h2>
    </div>

    <% if ((Boolean) request.getAttribute("isAdmin") || (Boolean) request.getAttribute("isAccountant")) { %>
    <div class="card mb-5 shadow border-0 rounded-3">
        <div class="card-header card-header-custom rounded-top-3">
            <h5 class="card-title mb-0"><i class="bi bi-plus-circle me-2"></i>Aggiungi Movimento</h5>
        </div>
        <div class="card-body p-4">
            <form action="${pageContext.request.contextPath}/transactions" method="POST" class="row g-3">
                <div class="col-md-3">
                    <label class="form-label text-muted">Tipo Operazione</label>
                    <select name="type" class="form-select border-success">
                        <option value="INCOME">🟢 ENTRATA</option>
                        <option value="EXPENSE">🔴 USCITA</option>
                    </select>
                </div>
                <div class="col-md-3">
                    <label class="form-label text-muted">Importo</label>
                    <div class="input-group">
                        <span class="input-group-text bg-success text-white"><i class="bi bi-currency-euro"></i></span>
                        <input type="number" name="amount" class="form-control" placeholder="0.00" step="0.01" required>
                    </div>
                </div>
                <div class="col-md-6">
                    <label class="form-label text-muted">Causale</label>
                    <input type="text" name="description" class="form-control" placeholder="Es. Quota associativa, Acquisto materiali..." required>
                </div>
                <div class="col-12 mt-4 text-end">
                    <button type="submit" class="btn btn-success px-4"><i class="bi bi-save me-2"></i>Registra Movimento</button>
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
                        <th><i class="bi bi-calendar3"></i> Data</th>
                        <th>Tipo</th>
                        <th><i class="bi bi-card-text"></i> Causale</th>
                        <th class="text-end">Importo (<i class="bi bi-currency-euro"></i>)</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                    List<Transaction> transactions = (List<Transaction>) request.getAttribute("transactions");
                    if (transactions != null) {
                        for (Transaction t : transactions) {
                            boolean isIncome = "INCOME".equals(t.getType());
                            String badgeHTML = isIncome ? "<span class=\"badge bg-success bg-opacity-75\"><i class=\"bi bi-arrow-down-left-circle me-1\"></i>ENTRATA</span>" : "<span class=\"badge bg-danger bg-opacity-75\"><i class=\"bi bi-arrow-up-right-circle me-1\"></i>USCITA</span>";
                            String amountClass = isIncome ? "text-success fw-bold" : "text-danger fw-bold";
                            String amountSign = isIncome ? "+" : "-";
                    %>
                    <tr>
                        <td><%= t.getId() %></td>
                        <td class="text-muted"><%= t.getTransactionDate() != null ? t.getTransactionDate() : "-" %></td>
                        <td><%= badgeHTML %></td>
                        <td><%= t.getDescription() %></td>
                        <td class="text-end <%= amountClass %>"><%= amountSign %> <%= String.format("%.2f", t.getAmount()) %></td>
                    </tr>
                    <%  }
                    } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />
