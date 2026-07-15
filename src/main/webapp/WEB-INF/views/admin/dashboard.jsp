<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
</head>
<body>
    <div class="dashboard-layout">
        <aside class="sidebar" id="sidebar">
            <div class="sidebar-header">
                <a href="${pageContext.request.contextPath}/" class="nav-logo">
                    <div class="nav-logo-icon"><span class="material-symbols-rounded">rocket_launch</span></div>
                    <span class="nav-logo-text">Micro<span>Intern</span></span>
                </a>
            </div>
            <nav class="sidebar-menu">
                <div class="sidebar-section">
                    <div class="sidebar-section-title">Overview</div>
                    <a href="${pageContext.request.contextPath}/admin/dashboard" class="sidebar-link active">
                        <span class="material-symbols-rounded">dashboard</span> Dashboard
                    </a>
                </div>
                <div class="sidebar-section">
                    <div class="sidebar-section-title">Users</div>
                    <a href="${pageContext.request.contextPath}/admin/users" class="sidebar-link">
                        <span class="material-symbols-rounded">group</span> All Users
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/students" class="sidebar-link">
                        <span class="material-symbols-rounded">school</span> Students
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/companies" class="sidebar-link">
                        <span class="material-symbols-rounded">business</span> Companies
                        <c:if test="${pendingCompanies > 0}">
                            <span class="sidebar-link-badge">${pendingCompanies}</span>
                        </c:if>
                    </a>
                </div>
                <div class="sidebar-section">
                    <div class="sidebar-section-title">Content</div>
                    <a href="${pageContext.request.contextPath}/admin/tasks" class="sidebar-link">
                        <span class="material-symbols-rounded">work</span> Tasks
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/categories" class="sidebar-link">
                        <span class="material-symbols-rounded">category</span> Categories
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/certificates" class="sidebar-link">
                        <span class="material-symbols-rounded">workspace_premium</span> Certificates
                    </a>
                </div>
                <div class="sidebar-section">
                    <div class="sidebar-section-title">System</div>
                    <a href="${pageContext.request.contextPath}/admin/settings" class="sidebar-link">
                        <span class="material-symbols-rounded">settings</span> Settings
                    </a>
                    <a href="${pageContext.request.contextPath}/logout" class="sidebar-link">
                        <span class="material-symbols-rounded">logout</span> Logout
                    </a>
                </div>
            </nav>
            <div class="sidebar-footer">
                <div class="sidebar-user">
                    <div class="sidebar-user-avatar" style="background:var(--danger-light);color:var(--danger);">
                        <span class="material-symbols-rounded">shield_person</span>
                    </div>
                    <div class="sidebar-user-info">
                        <div class="sidebar-user-name">${currentUser.displayName}</div>
                        <div class="sidebar-user-role">Administrator</div>
                    </div>
                </div>
            </div>
        </aside>

        <div class="sidebar-overlay" id="sidebarOverlay" onclick="MicroIntern.toggleSidebar()"></div>

        <main class="dashboard-main">
            <div class="dashboard-topbar">
                <div class="topbar-left">
                    <button class="topbar-btn mobile-toggle" onclick="MicroIntern.toggleSidebar()">
                        <span class="material-symbols-rounded">menu</span>
                    </button>
                    <div>
                        <div class="topbar-title">Admin Dashboard</div>
                        <div class="topbar-breadcrumb">Platform overview & management</div>
                    </div>
                </div>
                <div class="topbar-right">
                    <button class="topbar-btn"><span class="material-symbols-rounded">notifications</span></button>
                </div>
            </div>

            <div class="dashboard-content">
                <c:if test="${not empty flashMessage}">
                    <div class="auth-alert auth-alert-${flashType}" style="margin-bottom:var(--space-6);border-radius:var(--radius-xl);">
                        <span class="material-symbols-rounded auth-alert-icon">check_circle</span>
                        <span>${flashMessage}</span>
                    </div>
                </c:if>

                <!-- Welcome -->
                <div class="welcome-banner" style="background: linear-gradient(135deg, #1e1b4b 0%, #312e81 50%, #2563eb 100%);">
                    <h2 class="welcome-title">Admin Control Panel 🛡️</h2>
                    <p class="welcome-subtitle">Monitor platform activity, verify companies, manage users, and maintain quality.</p>
                </div>

                <!-- Stats -->
                <div class="stats-row">
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon primary"><span class="material-symbols-rounded">school</span></div>
                        <div>
                            <div class="dash-stat-value">${totalStudents}</div>
                            <div class="dash-stat-label">Total Students</div>
                        </div>
                    </div>
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon success"><span class="material-symbols-rounded">business</span></div>
                        <div>
                            <div class="dash-stat-value">${totalEmployers}</div>
                            <div class="dash-stat-label">Total Employers</div>
                        </div>
                    </div>
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon info"><span class="material-symbols-rounded">work</span></div>
                        <div>
                            <div class="dash-stat-value">${totalTasks}</div>
                            <div class="dash-stat-label">Total Tasks</div>
                        </div>
                    </div>
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon warning"><span class="material-symbols-rounded">verified</span></div>
                        <div>
                            <div class="dash-stat-value">${verifiedCompanies}</div>
                            <div class="dash-stat-label">Verified Companies</div>
                        </div>
                    </div>
                </div>

                <!-- Pending Verifications -->
                <c:if test="${not empty pendingVerifications}">
                    <div class="dash-section-header">
                        <div class="dash-section-title">⏳ Pending Company Verifications</div>
                        <a href="${pageContext.request.contextPath}/admin/companies?status=PENDING" class="btn btn-ghost btn-sm">View All</a>
                    </div>
                    <div class="dash-table-container" style="margin-bottom:var(--space-8);">
                        <table class="dash-table">
                            <thead>
                                <tr>
                                    <th>Company</th>
                                    <th>Contact</th>
                                    <th>Industry</th>
                                    <th>Registered</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="co" items="${pendingVerifications}">
                                    <tr>
                                        <td><strong>${co.companyName}</strong></td>
                                        <td>${co.contactPersonName}<br><span style="color:var(--text-tertiary);font-size:var(--font-xs);">${co.email}</span></td>
                                        <td>${co.industry}</td>
                                        <td style="color:var(--text-tertiary);">${co.createdAt}</td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/admin/companies/${co.id}" class="btn btn-primary btn-sm">Review</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:if>

                <!-- Recent Users -->
                <div class="dash-section-header">
                    <div class="dash-section-title">👥 Recent Users</div>
                    <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-ghost btn-sm">View All</a>
                </div>
                <div class="dash-table-container">
                    <table class="dash-table">
                        <thead>
                            <tr>
                                <th>Email</th>
                                <th>Role</th>
                                <th>Status</th>
                                <th>Joined</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="u" items="${recentUsers}">
                                <tr>
                                    <td>${u.email}</td>
                                    <td><span class="tag tag-primary">${u.role}</span></td>
                                    <td><span class="tag tag-${u.active ? 'success' : 'danger'}">${u.status}</span></td>
                                    <td style="color:var(--text-tertiary);">${u.createdAt}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </main>
    </div>

    <div class="toast-container" id="toastContainer"></div>
    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
