<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Forgot Password — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
</head>
<body>
    <div class="auth-page">
        <div class="auth-visual">
            <div class="auth-visual-content">
                <span class="auth-visual-icon">🔐</span>
                <h2 class="auth-visual-title">Reset Your Password</h2>
                <p class="auth-visual-desc">
                    Don't worry, it happens to the best of us. Enter your email and we'll help you regain access to your account.
                </p>
            </div>
        </div>

        <div class="auth-form-panel">
            <div class="auth-form-wrapper">
                <a href="${pageContext.request.contextPath}/" class="auth-logo">
                    <div class="nav-logo-icon"><span class="material-symbols-rounded">rocket_launch</span></div>
                    <span class="nav-logo-text">Micro<span>Intern</span></span>
                </a>

                <c:choose>
                    <c:when test="${success}">
                        <!-- Success State -->
                        <div style="text-align:center;">
                            <div class="forgot-sent-icon">
                                <span class="material-symbols-rounded">mark_email_read</span>
                            </div>
                            <div class="auth-header" style="text-align:center;">
                                <h1 class="auth-title">Check Your Email</h1>
                                <p class="auth-subtitle" style="margin-top:var(--space-3);">
                                    If an account exists for <strong>${email}</strong>, we've sent password reset instructions.
                                </p>
                            </div>

                            <c:if test="${not empty resetUrl}">
                                <div class="auth-alert" style="background:var(--warning-light);color:var(--warning-dark);border:1px solid rgba(245,158,11,0.2);text-align:left;margin-top:var(--space-6);">
                                    <span class="material-symbols-rounded auth-alert-icon">science</span>
                                    <div>
                                        <strong>Demo Mode:</strong> Email is simulated. Use this link:<br>
                                        <a href="${resetUrl}" style="word-break:break-all;font-size:var(--font-xs);">${resetUrl}</a>
                                    </div>
                                </div>
                            </c:if>

                            <a href="${pageContext.request.contextPath}/login" class="btn btn-primary btn-lg mt-6" style="width:100%;">
                                <span class="material-symbols-rounded">arrow_back</span>
                                Back to Login
                            </a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <!-- Request Form -->
                        <div style="text-align:center;">
                            <div class="forgot-icon">
                                <span class="material-symbols-rounded">lock_reset</span>
                            </div>
                        </div>

                        <div class="auth-header" style="text-align:center;">
                            <h1 class="auth-title">Forgot Password?</h1>
                            <p class="auth-subtitle">
                                No worries! Enter your email and we'll send you reset instructions.
                            </p>
                        </div>

                        <c:if test="${not empty error}">
                            <div class="auth-alert auth-alert-error">
                                <span class="material-symbols-rounded auth-alert-icon">error</span>
                                <span>${error}</span>
                            </div>
                        </c:if>

                        <form id="forgotPasswordForm" class="auth-form" method="POST" action="${pageContext.request.contextPath}/forgot-password">
                            <input type="hidden" name="_csrf" value="${csrfToken}">

                            <div class="form-group">
                                <label class="form-label" for="email">Email Address</label>
                                <div class="input-group">
                                    <span class="material-symbols-rounded input-icon">mail</span>
                                    <input type="email" id="email" name="email" class="form-input"
                                           placeholder="Enter your registered email" required autocomplete="email">
                                </div>
                            </div>

                            <button type="submit" class="btn btn-primary btn-lg" style="width:100%;">
                                <span class="material-symbols-rounded">send</span>
                                Send Reset Link
                            </button>
                        </form>

                        <div style="text-align:center;margin-top:var(--space-6);">
                            <a href="${pageContext.request.contextPath}/login" class="auth-forgot">
                                <span class="material-symbols-rounded" style="font-size:16px;vertical-align:middle;">arrow_back</span>
                                Back to Login
                            </a>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/auth.js"></script>
</body>
</html>
