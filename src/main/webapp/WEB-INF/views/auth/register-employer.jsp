<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Startup Registration — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
</head>
<body>
    <div class="auth-page">
        <div class="auth-visual">
            <div class="auth-visual-content">
                <span class="auth-visual-icon">🏢</span>
                <h2 class="auth-visual-title">Find Top Student Talent</h2>
                <p class="auth-visual-desc">
                    Post micro-internship tasks and connect with skilled, motivated students. Get quality work done affordably while helping students grow.
                </p>
                <div class="auth-visual-features">
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon"><span class="material-symbols-rounded">groups</span></div>
                        <span>Access a pool of 10,000+ talented students</span>
                    </div>
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon"><span class="material-symbols-rounded">task_alt</span></div>
                        <span>Post tasks and manage projects easily</span>
                    </div>
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon"><span class="material-symbols-rounded">verified</span></div>
                        <span>Review profiles and skill-match scores</span>
                    </div>
                    <div class="auth-visual-feature">
                        <div class="auth-visual-feature-icon"><span class="material-symbols-rounded">workspace_premium</span></div>
                        <span>Issue certificates to top performers</span>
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
                    <h1 class="auth-title">Register Your Startup</h1>
                    <p class="auth-subtitle">
                        Already have an account? <a href="${pageContext.request.contextPath}/login">Log in</a>
                        &nbsp;•&nbsp;
                        <a href="${pageContext.request.contextPath}/register?role=student">Register as Student</a>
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
                    <input type="hidden" name="role" value="EMPLOYER">

                    <div class="form-group">
                        <label class="form-label" for="companyName">Company Name <span class="required">*</span></label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">business</span>
                            <input type="text" id="companyName" name="companyName" class="form-input"
                                   placeholder="e.g., TechVenture Labs" value="${companyName}" required>
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="contactName">Contact Person Name <span class="required">*</span></label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">person</span>
                            <input type="text" id="contactName" name="contactName" class="form-input"
                                   placeholder="Your full name" value="${contactName}" required>
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="email">Business Email <span class="required">*</span></label>
                        <div class="input-group">
                            <span class="material-symbols-rounded input-icon">mail</span>
                            <input type="email" id="email" name="email" class="form-input"
                                   placeholder="you@company.com" value="${email}" required autocomplete="email">
                        </div>
                    </div>

                    <div class="flex gap-4">
                        <div class="form-group" style="flex:1;">
                            <label class="form-label" for="phone">Phone</label>
                            <input type="tel" id="phone" name="phone" class="form-input"
                                   placeholder="+91-9876543210" value="${phone}">
                        </div>
                        <div class="form-group" style="flex:1;">
                            <label class="form-label" for="industry">Industry</label>
                            <select id="industry" name="industry" class="form-select">
                                <option value="">Select industry</option>
                                <option value="Technology" ${industry == 'Technology' ? 'selected' : ''}>Technology</option>
                                <option value="Healthcare" ${industry == 'Healthcare' ? 'selected' : ''}>Healthcare</option>
                                <option value="Finance" ${industry == 'Finance' ? 'selected' : ''}>Finance</option>
                                <option value="Education" ${industry == 'Education' ? 'selected' : ''}>Education</option>
                                <option value="E-commerce" ${industry == 'E-commerce' ? 'selected' : ''}>E-commerce</option>
                                <option value="Marketing" ${industry == 'Marketing' ? 'selected' : ''}>Marketing</option>
                                <option value="Media" ${industry == 'Media' ? 'selected' : ''}>Media</option>
                                <option value="Other" ${industry == 'Other' ? 'selected' : ''}>Other</option>
                            </select>
                        </div>
                    </div>

                    <div class="flex gap-4">
                        <div class="form-group" style="flex:1;">
                            <label class="form-label" for="companySize">Company Size</label>
                            <select id="companySize" name="companySize" class="form-select">
                                <option value="">Select size</option>
                                <option value="1-10" ${companySize == '1-10' ? 'selected' : ''}>1-10</option>
                                <option value="11-50" ${companySize == '11-50' ? 'selected' : ''}>11-50</option>
                                <option value="51-200" ${companySize == '51-200' ? 'selected' : ''}>51-200</option>
                                <option value="201-500" ${companySize == '201-500' ? 'selected' : ''}>201-500</option>
                                <option value="500+" ${companySize == '500+' ? 'selected' : ''}>500+</option>
                            </select>
                        </div>
                        <div class="form-group" style="flex:1;">
                            <label class="form-label" for="website">Website</label>
                            <input type="url" id="website" name="website" class="form-input"
                                   placeholder="https://yourcompany.com" value="${website}">
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="description">Company Description</label>
                        <textarea id="description" name="description" class="form-textarea"
                                  placeholder="Briefly describe what your company does..." rows="3">${description}</textarea>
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
                        <span class="material-symbols-rounded">business</span>
                        Register Startup
                    </button>

                    <div class="auth-alert" style="background:var(--primary-50);color:var(--primary);border:1px solid var(--primary-200);margin-top:var(--space-4);">
                        <span class="material-symbols-rounded auth-alert-icon">info</span>
                        <span style="font-size:var(--font-xs);">Your company will be verified by our admin team before you can post tasks. This typically takes 24-48 hours.</span>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/auth.js"></script>
</body>
</html>
