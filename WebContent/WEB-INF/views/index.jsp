<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="header.jsp" />

<div class="container" style="margin-top: 80px;">
    <div class="hero text-center shadow-lg">
        <h1 class="display-4 fw-bold"><i class="bi bi-leaf me-3"></i>Benvenuto in EkoClub Brindisi</h1>
        <p class="lead mt-3 fs-4">Pannello di Controllo avanzato per la gestione del Club</p>
    </div>

    <div class="row text-center g-4">
        <% if ((Boolean) request.getAttribute("isAdmin")) { %>
        <div class="col-md-4">
            <div class="card card-custom shadow h-100 p-4" onclick="location.href='${pageContext.request.contextPath}/persons';">
                <div class="card-body">
                    <i class="bi bi-people-fill icon-large"></i>
                    <h3 class="card-title text-success fw-bold">Persone & Ruoli</h3>
                    <p class="card-text text-muted mt-3">Gestisci i circa 400 membri del club, registra i nuovi iscritti e assegna i ruoli direttivi.</p>
                </div>
            </div>
        </div>
        <% } %>
        <div class="col-md-4">
            <div class="card card-custom shadow h-100 p-4" onclick="location.href='${pageContext.request.contextPath}/projects';">
                <div class="card-body">
                    <i class="bi bi-diagram-3-fill icon-large"></i>
                    <h3 class="card-title text-success fw-bold">Progetti</h3>
                    <p class="card-text text-muted mt-3">Visualizza, crea e monitora lo stato dei progetti ambientali e associativi promossi dall'EkoClub.</p>
                </div>
            </div>
        </div>
        <% if ((Boolean) request.getAttribute("isAdmin") || (Boolean) request.getAttribute("isAccountant")) { %>
        <div class="col-md-4">
            <div class="card card-custom shadow h-100 p-4" onclick="location.href='${pageContext.request.contextPath}/transactions';">
                <div class="card-body">
                    <i class="bi bi-wallet2 icon-large"></i>
                    <h3 class="card-title text-success fw-bold">Contabilità</h3>
                    <p class="card-text text-muted mt-3">Pannello amministrativo per tenere traccia in modo trasparente di tutte le entrate e uscite economiche del club.</p>
                </div>
            </div>
        </div>
        <% } %>
    </div>
</div>

<jsp:include page="footer.jsp" />
