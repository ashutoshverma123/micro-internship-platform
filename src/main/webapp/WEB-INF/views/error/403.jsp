<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>403 — Access Denied | MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
    <style>
        .error-page { min-height:100vh;display:flex;align-items:center;justify-content:center;background:var(--bg-primary);text-align:center;padding:var(--space-8); }
        .error-code { font-size:120px;font-weight:900;background:linear-gradient(135deg,#f59e0b,#ef4444);-webkit-background-clip:text;-webkit-text-fill-color:transparent;line-height:1;margin-bottom:var(--space-4); }
        .error-title { font-size:var(--font-2xl);font-weight:700;color:var(--text-primary);margin-bottom:var(--space-3); }
        .error-desc { color:var(--text-secondary);font-size:var(--font-base);max-width:480px;margin:0 auto var(--space-8);line-height:1.7; }
        .error-actions { display:flex;gap:var(--space-3);justify-content:center;flex-wrap:wrap; }
    </style>
</head>
<body>
    <div class="error-page">
        <div>
            <div class="error-code">403</div>
            <h1 class="error-title">Access Denied</h1>
            <p class="error-desc">
                You don't have permission to access this page. Please log in with the correct account or contact support.
            </p>
            <div class="error-actions">
                <a href="${pageContext.request.contextPath}/login" class="btn btn-primary btn-lg">
                    <span class="material-symbols-rounded">login</span>
                    Log In
                </a>
                <a href="${pageContext.request.contextPath}/" class="btn btn-secondary btn-lg">
                    <span class="material-symbols-rounded">home</span>
                    Go Home
                </a>
            </div>
        </div>
    </div>
</body>
</html>
