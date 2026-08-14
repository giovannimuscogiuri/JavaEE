<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.ekoclub.gestion.model.Person" %>
<%@ page import="com.ekoclub.gestion.model.Role" %>
<%@ page import="java.util.stream.Collectors" %>
<%
    Person currentUser = (Person) request.getAttribute("currentUser");
    Boolean isAdmin = (Boolean) request.getAttribute("isAdmin");
    Boolean isAccountant = (Boolean) request.getAttribute("isAccountant");
    String rolesStr = currentUser != null && currentUser.getRoles() != null
        ? currentUser.getRoles().stream().map(Role::getName).collect(Collectors.joining(", "))
        : "";
%>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>EkoClub</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-success fixed-top shadow-sm">
        <div class="container">
            <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/"><i class="bi bi-tree-fill me-2"></i>EkoClub</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/">Home</a></li>
                    <% if (isAdmin) { %>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/persons">Persone</a></li>
                    <% } %>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/projects">Progetti</a></li>
                    <% if (isAdmin || isAccountant) { %>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/transactions">Contabilità</a></li>
                    <% } %>
                    <li class="nav-item dropdown ms-3">
                        <a class="nav-link dropdown-toggle text-white fw-bold" href="#" role="button" data-bs-toggle="dropdown">
                            <i class="bi bi-person-circle me-1"></i> <%= currentUser != null ? currentUser.getFirstName() : "" %> (<%= rolesStr %>)
                        </a>
                        <ul class="dropdown-menu dropdown-menu-end">
                            <li><a class="dropdown-item text-danger" href="${pageContext.request.contextPath}/logout"><i class="bi bi-box-arrow-right me-2"></i>Esci</a></li>
                        </ul>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
    <main>
