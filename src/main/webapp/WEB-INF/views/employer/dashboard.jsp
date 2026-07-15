<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employer Dashboard — MicroIntern</title>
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
                    <div class="sidebar-section-title">Main</div>
                    <a href="${pageContext.request.contextPath}/employer/dashboard" class="sidebar-link active">
                        <span class="material-symbols-rounded">dashboard</span> Dashboard
                    </a>
                    <a href="${pageContext.request.contextPath}/employer/tasks" class="sidebar-link">
                        <span class="material-symbols-rounded">work</span> My Tasks
                    </a>
                    <a href="${pageContext.request.contextPath}/employer/tasks/new" class="sidebar-link">
                        <span class="material-symbols-rounded">add_circle</span> Post New Task
                    </a>
                    <a href="${pageContext.request.contextPath}/employer/applications" class="sidebar-link">
                        <span class="material-symbols-rounded">description</span> Applications
                    </a>
                </div>
                <div class="sidebar-section">
                    <div class="sidebar-section-title">Manage</div>
                    <a href="${pageContext.request.contextPath}/employer/assignments" class="sidebar-link">
                        <span class="material-symbols-rounded">assignment</span> Assignments
                    </a>
                    <a href="${pageContext.request.contextPath}/employer/company" class="sidebar-link">
                        <span class="material-symbols-rounded">business</span> Company Profile
                    </a>
                </div>
                <div class="sidebar-section">
                    <div class="sidebar-section-title">Account</div>
                    <a href="${pageContext.request.contextPath}/employer/settings" class="sidebar-link">
                        <span class="material-symbols-rounded">settings</span> Settings
                    </a>
                    <a href="${pageContext.request.contextPath}/logout" class="sidebar-link">
                        <span class="material-symbols-rounded">logout</span> Logout
                    </a>
                </div>
            </nav>
            <div class="sidebar-footer">
                <div class="sidebar-user">
                    <div class="sidebar-user-avatar">
                        <c:choose>
                            <c:when test="${not empty company}">${company.initials}</c:when>
                            <c:otherwise><span class="material-symbols-rounded">business</span></c:otherwise>
                        </c:choose>
                    </div>
                    <div class="sidebar-user-info">
                        <div class="sidebar-user-name">
                            <c:choose>
                                <c:when test="${not empty company}">${company.companyName}</c:when>
                                <c:otherwise>${currentUser.displayName}</c:otherwise>
                            </c:choose>
                        </div>
                        <div class="sidebar-user-role">Employer</div>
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
                        <div class="topbar-title">Employer Dashboard</div>
                        <div class="topbar-breadcrumb">Manage your tasks and find talent.</div>
                    </div>
                </div>
                <div class="topbar-right">
                    <button class="topbar-btn" title="Notifications">
                        <span class="material-symbols-rounded">notifications</span>
                        <c:if test="${unreadNotifications > 0}">
                            <span class="topbar-badge">${unreadNotifications}</span>
                        </c:if>
                    </button>
                </div>
            </div>

            <div class="dashboard-content">
                <c:if test="${not empty flashMessage}">
                    <div class="auth-alert auth-alert-${flashType}" style="margin-bottom:var(--space-6);border-radius:var(--radius-xl);">
                        <span class="material-symbols-rounded auth-alert-icon">
                            <c:choose><c:when test="${flashType=='success'}">check_circle</c:when><c:otherwise>info</c:otherwise></c:choose>
                        </span>
                        <span>${flashMessage}</span>
                    </div>
                </c:if>

                <!-- Verification Status Banner -->
                <c:if test="${not empty company && !company.verified}">
                    <div class="auth-alert" style="background:var(--warning-light);color:var(--warning-dark);border:1px solid rgba(245,158,11,0.2);margin-bottom:var(--space-6);border-radius:var(--radius-xl);">
                        <span class="material-symbols-rounded auth-alert-icon">pending</span>
                        <div>
                            <strong>Verification Pending</strong> — Your company is awaiting admin verification. You can post tasks once verified.
                            <c:if test="${company.verificationStatus == 'REJECTED'}">
                                <br><strong style="color:var(--danger);">Rejected:</strong> ${company.verificationNotes}
                            </c:if>
                        </div>
                    </div>
                </c:if>

                <!-- Welcome Banner -->
                <div class="welcome-banner">
                    <h2 class="welcome-title">
                        Welcome, <c:choose>
                            <c:when test="${not empty company}">${company.companyName}</c:when>
                            <c:otherwise>${currentUser.displayName}</c:otherwise>
                        </c:choose>! 🏢
                    </h2>
                    <p class="welcome-subtitle">
                        Post tasks, review applications, and hire talented students for your projects.
                    </p>
                    <c:if test="${not empty company && company.verified}">
                        <a href="${pageContext.request.contextPath}/employer/tasks/new" class="btn btn-white">
                            <span class="material-symbols-rounded">add_circle</span>
                            Post New Task
                        </a>
                    </c:if>
                </div>

                <!-- Stats -->
                <div class="stats-row">
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon primary"><span class="material-symbols-rounded">work</span></div>
                        <div>
                            <div class="dash-stat-value">
                                <c:choose><c:when test="${not empty company}">${company.tasksPosted}</c:when><c:otherwise>0</c:otherwise></c:choose>
                            </div>
                            <div class="dash-stat-label">Tasks Posted</div>
                        </div>
                    </div>
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon success"><span class="material-symbols-rounded">task_alt</span></div>
                        <div>
                            <div class="dash-stat-value">
                                <c:choose><c:when test="${not empty company}">${company.tasksCompleted}</c:when><c:otherwise>0</c:otherwise></c:choose>
                            </div>
                            <div class="dash-stat-label">Completed</div>
                        </div>
                    </div>
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon warning"><span class="material-symbols-rounded">people</span></div>
                        <div>
                            <div class="dash-stat-value">0</div>
                            <div class="dash-stat-label">Total Applicants</div>
                        </div>
                    </div>
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon info"><span class="material-symbols-rounded">verified</span></div>
                        <div>
                            <div class="dash-stat-value">
                                <c:choose>
                                    <c:when test="${not empty company && company.verified}">✓ Verified</c:when>
                                    <c:otherwise>Pending</c:otherwise>
                                </c:choose>
                            </div>
                            <div class="dash-stat-label">Company Status</div>
                        </div>
                    </div>
                </div>

                <!-- My Tasks -->
                <div class="dash-section-header">
                    <div class="dash-section-title">📋 My Tasks</div>
                    <a href="${pageContext.request.contextPath}/employer/tasks" class="btn btn-ghost btn-sm">View All</a>
                </div>

                <c:choose>
                    <c:when test="${not empty myTasks}">
                        <div class="dash-table-container">
                            <table class="dash-table">
                                <thead>
                                    <tr>
                                        <th>Task Title</th>
                                        <th>Budget</th>
                                        <th>Applications</th>
                                        <th>Status</th>
                                        <th>Created</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="task" items="${myTasks}">
                                        <tr>
                                            <td><strong>${task.title}</strong></td>
                                            <td class="dash-task-budget">₹${task.budget}</td>
                                            <td>${task.applicationsCount}</td>
                                            <td><span class="tag tag-${task.statusColor}">${task.status}</span></td>
                                            <td style="color:var(--text-tertiary);">${task.createdAt}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-state">
                            <div class="empty-state-icon">📝</div>
                            <div class="empty-state-title">No Tasks Yet</div>
                            <div class="empty-state-desc">Post your first micro-internship task to start finding talented students.</div>
                            <c:if test="${not empty company && company.verified}">
                                <a href="${pageContext.request.contextPath}/employer/tasks/new" class="btn btn-primary">
                                    <span class="material-symbols-rounded">add_circle</span> Post Your First Task
                                </a>
                            </c:if>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </main>
    </div>

    <div class="toast-container" id="toastContainer"></div>
    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
