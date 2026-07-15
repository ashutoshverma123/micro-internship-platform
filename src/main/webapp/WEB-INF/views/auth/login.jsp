<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Login to MicroIntern — Access your dashboard, manage tasks, and grow your career.">
    <title>Login — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
</head>
<body>
    <div class="auth-page">
        <!-- Left Panel - Visual -->
        <div class="auth-visual">
            <div class="auth-visual-content">
                <span class="auth-visual-icon">🚀</span>
                <h2 class="auth-visual-title">Welcome Back to MicroIntern</h2>
                <p class="auth-visual-desc">
                    Continue building your career with micro-internships. Access your dashboard, track progress, and discover new opportunities.
                </p>
                <div class="auth-visual-features">
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon">
                            <span class="material-symbols-rounded">verified</span>
                        </div>
                        <span>Verified companies & secure platform</span>
                    </div>
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon">
                            <span class="material-symbols-rounded">workspace_premium</span>
                        </div>
                        <span>Earn certificates with QR verification</span>
                    </div>
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon">
                            <span class="material-symbols-rounded">trending_up</span>
                        </div>
                        <span>Build real-world experience</span>
                    </div>
                </div>
            </div>
        </div>

        <!-- Right Panel - Form -->
        <div class="auth-form-panel">
            <div class="auth-form-wrapper">
                <a href="${pageContext.request.contextPath}/" class="auth-logo">
                    <div class="nav-logo-icon">
                        <span class="material-symbols-rounded">rocket_launch</span>
                    </div>
                    <span class="nav-logo-text">Micro<span>Intern</span></span>
                </a>

                <div class="auth-header">
                    <h1 class="auth-title">Log In</h1>
                    <p class="auth-subtitle">
                        Don't have an account? <a href="${pageContext.request.contextPath}/register">Create one free</a>
                    </p>
                </div>

                <!-- Error/Success Messages -->
                <c:if test="${not empty error}">
                    <div class="auth-alert auth-alert-error">
                        <span class="material-symbols-rounded auth-alert-icon">error</span>
                        <span>${error}</span>
                    </div>
                </c:if>

                <c:if test="${param.msg == 'loggedout'}">
                    <div class="auth-alert auth-alert-success">
                        <span class="material-symbols-rounded auth-alert-icon">check_circle</span>
                        <span>You have been logged out successfully.</span>
                    </div>
                </c:if>

                <c:if test="${param.msg == 'reset'}">
                    <div class="auth-alert auth-alert-success">
                        <span class="material-symbols-rounded auth-alert-icon">check_circle</span>
                        <span>Password reset successful. Please log in with your new password.</span>
                    </div>
                </c:if>

                <!-- Login Form -->
                <form id="loginForm" class="auth-form" method="POST" action="${pageContext.request.contextPath}/login">
                    <input type="hidden" name="_csrf" value="${csrfToken}">

                    <div class="form-group">
                        <label class="form-label" for="email">Email Address</label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">mail</span>
                            <input type="email" id="email" name="email" class="form-input"
                                   placeholder="you@example.com" value="${email}" required autocomplete="email">
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="password">Password</label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">lock</span>
                            <input type="password" id="password" name="password" class="form-input"
                                   placeholder="Enter your password" required autocomplete="current-password">
                            <button type="button" class="input-action toggle-password">
                                <span class="material-symbols-rounded">visibility</span>
                            </button>
                        </div>
                    </div>

                    <div class="auth-helpers">
                        <label class="form-check">
                            <input type="checkbox" name="rememberMe" value="on">
                            <span class="form-check-label">Remember me for 30 days</span>
                        </label>
                        <a href="${pageContext.request.contextPath}/forgot-password" class="auth-forgot">Forgot password?</a>
                    </div>

                    <button type="submit" class="btn btn-primary btn-lg">
                        <span class="material-symbols-rounded">login</span>
                        Log In
                    </button>
                </form>

                <div class="auth-divider">or continue with</div>

                <div class="flex gap-3">
                    <a href="${pageContext.request.contextPath}/register?role=student" class="btn btn-secondary" style="flex:1;">
                        <span class="material-symbols-rounded">school</span>
                        Student Signup
                    </a>
                    <a href="${pageContext.request.contextPath}/register?role=employer" class="btn btn-secondary" style="flex:1;">
                        <span class="material-symbols-rounded">business</span>
                        Startup Signup
                    </a>
                </div>

                <p class="auth-terms">
                    By logging in, you agree to our
                    <a href="#">Terms of Service</a> and
                    <a href="#">Privacy Policy</a>.
                </p>
            </div>
        </div>
    </div>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/auth.js"></script>
</body>
</html>
