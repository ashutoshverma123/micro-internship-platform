<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reset Password — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
</head>
<body>
    <div class="auth-page">
        <div class="auth-visual">
            <div class="auth-visual-content">
                <span class="auth-visual-icon">🔑</span>
                <h2 class="auth-visual-title">Create New Password</h2>
                <p class="auth-visual-desc">
                    Choose a strong password to secure your account. We recommend using a mix of letters, numbers, and special characters.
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
                        <div style="text-align:center;">
                            <div class="forgot-sent-icon">
                                <span class="material-symbols-rounded">check_circle</span>
                            </div>
                            <div class="auth-header" style="text-align:center;">
                                <h1 class="auth-title">Password Reset!</h1>
                                <p class="auth-subtitle" style="margin-top:var(--space-3);">
                                    Your password has been successfully reset. You can now log in with your new password.
                                </p>
                            </div>
                            <a href="${pageContext.request.contextPath}/login?msg=reset" class="btn btn-primary btn-lg mt-6" style="width:100%;">
                                <span class="material-symbols-rounded">login</span>
                                Log In Now
                            </a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="auth-header">
                            <h1 class="auth-title">Reset Password</h1>
                            <p class="auth-subtitle">Enter your new password below.</p>
                        </div>

                        <c:if test="${not empty error}">
                            <div class="auth-alert auth-alert-error">
                                <span class="material-symbols-rounded auth-alert-icon">error</span>
                                <span>${error}</span>
                            </div>
                        </c:if>

                        <form class="auth-form" method="POST" action="${pageContext.request.contextPath}/reset-password">
                            <input type="hidden" name="_csrf" value="${csrfToken}">
                            <input type="hidden" name="token" value="${token}">

                            <div class="form-group">
                                <label class="form-label" for="password">New Password</label>
                                <div class="input-group">
                                    <span class="material-symbols-rounded input-icon">lock</span>
                                    <input type="password" id="password" name="password" class="form-input"
                                           placeholder="Minimum 8 characters" required minlength="8">
                                    <button type="button" class="input-action toggle-password">
                                        <span class="material-symbols-rounded">visibility</span>
                                    </button>
                                </div>
                                <div class="password-strength">
                                    <div class="password-strength-bar">
                                        <div class="password-strength-segment"></div>
                                        <div class="password-strength-segment"></div>
                                        <div class="password-strength-segment"></div>
                                        <div class="password-strength-segment"></div>
                                    </div>
                                    <span class="password-strength-text"></span>
                                </div>
                            </div>

                            <div class="form-group">
                                <label class="form-label" for="confirmPassword">Confirm New Password</label>
                                <div class="input-group">
                                    <span class="material-symbols-rounded input-icon">lock</span>
                                    <input type="password" id="confirmPassword" name="confirmPassword" class="form-input"
                                           placeholder="Re-enter your new password" required>
                                </div>
                            </div>

                            <button type="submit" class="btn btn-primary btn-lg" style="width:100%;">
                                <span class="material-symbols-rounded">lock_reset</span>
                                Reset Password
                            </button>
                        </form>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/auth.js"></script>
</body>
</html>
