<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>EkoClub - Login</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    <style>
        body { background: linear-gradient(135deg, #2e7d32 0%, #4caf50 100%); height: 100vh; display: flex; align-items: center; justify-content: center; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        .login-card { background: white; border-radius: 15px; padding: 40px; box-shadow: 0 15px 30px rgba(0,0,0,0.2); width: 100%; max-width: 400px; }
        .login-icon { font-size: 4rem; color: #2e7d32; text-align: center; margin-bottom: 20px; }
    </style>
</head>
<body>
    <div class="login-card">
        <div class="login-icon"><i class="bi bi-tree-fill"></i></div>
        <h3 class="text-center text-success fw-bold mb-4">Accesso EkoClub</h3>

        <% String error = request.getParameter("error");
           if (error != null) { %>
            <div class="alert alert-danger" role="alert">Credenziali errate o mancanti.</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="POST">
            <div class="mb-3">
                <label class="form-label text-muted">Indirizzo Email</label>
                <div class="input-group">
                    <span class="input-group-text"><i class="bi bi-envelope"></i></span>
                    <input type="email" name="email" class="form-control" required placeholder="Inserisci la tua email">
                </div>
            </div>
            <div class="mb-4">
                <label class="form-label text-muted">Password</label>
                <div class="input-group">
                    <span class="input-group-text"><i class="bi bi-lock"></i></span>
                    <input type="password" name="password" class="form-control" required placeholder="Inserisci la password">
                </div>
            </div>
            <button type="submit" class="btn btn-success w-100 py-2 fw-bold">Entra nel Gestionale</button>
        </form>
    </div>
</body>
</html>
