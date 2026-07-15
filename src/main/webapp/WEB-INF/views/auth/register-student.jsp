<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Registration — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
</head>
<body>
    <div class="auth-page">
        <div class="auth-visual">
            <div class="auth-visual-content">
                <span class="auth-visual-icon">🎓</span>
                <h2 class="auth-visual-title">Start Your Career Journey</h2>
                <p class="auth-visual-desc">
                    Join thousands of students working on real-world projects with innovative startups. Build skills, earn certificates, and grow professionally.
                </p>
                <div class="auth-visual-features">
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon"><span class="material-symbols-rounded">work</span></div>
                        <span>Apply for skill-based micro-internships</span>
                    </div>
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon"><span class="material-symbols-rounded">paid</span></div>
                        <span>Earn money while building experience</span>
                    </div>
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon"><span class="material-symbols-rounded">workspace_premium</span></div>
                        <span>Get verified certificates for every task</span>
                    </div>
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon"><span class="material-symbols-rounded">star</span></div>
                        <span>Build ratings and a professional profile</span>
                    </div>
                </div>
            </div>
        </div>

        <div class="auth-form-panel">
            <div class="auth-form-wrapper">
                <a href="${pageContext.request.contextPath}/" class="auth-logo">
                    <div class="nav-logo-icon"><span class="material-symbols-rounded">rocket_launch</span></div>
                    <span class="nav-logo-text">Micro<span>Intern</span></span>
                </a>

                <div class="auth-header">
                    <h1 class="auth-title">Create Student Account</h1>
                    <p class="auth-subtitle">
                        Already have an account? <a href="${pageContext.request.contextPath}/login">Log in</a>
                        &nbsp;•&nbsp;
                        <a href="${pageContext.request.contextPath}/register?role=employer">Register as Startup</a>
                    </p>
                </div>

                <c:if test="${not empty error}">
                    <div class="auth-alert auth-alert-error">
                        <span class="material-symbols-rounded auth-alert-icon">error</span>
                        <span>${error}</span>
                    </div>
                </c:if>

                <form id="registerForm" class="auth-form" method="POST" action="${pageContext.request.contextPath}/register">
                    <input type="hidden" name="_csrf" value="${csrfToken}">
                    <input type="hidden" name="role" value="STUDENT">

                    <div class="flex gap-4">
                        <div class="form-group" style="flex:1;">
                            <label class="form-label" for="firstName">First Name <span class="required">*</span></label>
                            <div class="input-group">
                                <span class="material-symbols-rounded input-icon">person</span>
                                <input type="text" id="firstName" name="firstName" class="form-input"
                                       placeholder="Arjun" value="${firstName}" required>
                            </div>
                        </div>
                        <div class="form-group" style="flex:1;">
                            <label class="form-label" for="lastName">Last Name <span class="required">*</span></label>
                            <input type="text" id="lastName" name="lastName" class="form-input"
                                   placeholder="Sharma" value="${lastName}" required>
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="email">Email Address <span class="required">*</span></label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">mail</span>
                            <input type="email" id="email" name="email" class="form-input"
                                   placeholder="you@example.com" value="${email}" required autocomplete="email">
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="phone">Phone Number</label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">phone</span>
                            <input type="tel" id="phone" name="phone" class="form-input"
                                   placeholder="+91-9876543210" value="${phone}">
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="college">College / University</label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">school</span>
                            <input type="text" id="college" name="college" class="form-input"
                                   placeholder="e.g., IIT Delhi" value="${college}">
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="password">Password <span class="required">*</span></label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">lock</span>
                            <input type="password" id="password" name="password" class="form-input"
                                   placeholder="Minimum 8 characters" required minlength="8" autocomplete="new-password">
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
                        <label class="form-label" for="confirmPassword">Confirm Password <span class="required">*</span></label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">lock</span>
                            <input type="password" id="confirmPassword" name="confirmPassword" class="form-input"
                                   placeholder="Re-enter your password" required autocomplete="new-password">
                        </div>
                        <div class="form-error" id="passwordMatchError" style="display:none;">
                            <span class="material-symbols-rounded" style="font-size:14px;">error</span>
                            Passwords do not match
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-check">
                            <input type="checkbox" id="agreeTerms" name="agreeTerms" required>
                            <span class="form-check-label">
                                I agree to the <a href="#">Terms of Service</a> and <a href="#">Privacy Policy</a>
                            </span>
                        </label>
                    </div>

                    <button type="submit" class="btn btn-primary btn-lg">
                        <span class="material-symbols-rounded">person_add</span>
                        Create Account
                    </button>
                </form>

                <p class="auth-terms">
                    Your information is secure and encrypted. We never share your data with third parties.
                </p>
            </div>
        </div>
    </div>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/auth.js"></script>
</body>
</html>
