<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Dashboard — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
</head>
<body>
    <div class="dashboard-layout">
        <!-- Sidebar -->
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
                    <a href="${pageContext.request.contextPath}/student/dashboard" class="sidebar-link active">
                        <span class="material-symbols-rounded">dashboard</span>
                        Dashboard
                    </a>
                    <a href="${pageContext.request.contextPath}/tasks" class="sidebar-link">
                        <span class="material-symbols-rounded">work</span>
                        Browse Tasks
                    </a>
                    <a href="${pageContext.request.contextPath}/student/applications" class="sidebar-link">
                        <span class="material-symbols-rounded">description</span>
                        My Applications
                    </a>
                    <a href="${pageContext.request.contextPath}/student/assignments" class="sidebar-link">
                        <span class="material-symbols-rounded">assignment</span>
                        My Assignments
                    </a>
                </div>

                <div class="sidebar-section">
                    <div class="sidebar-section-title">Profile</div>
                    <a href="${pageContext.request.contextPath}/student/profile" class="sidebar-link">
                        <span class="material-symbols-rounded">person</span>
                        My Profile
                    </a>
                    <a href="${pageContext.request.contextPath}/student/certificates" class="sidebar-link">
                        <span class="material-symbols-rounded">workspace_premium</span>
                        Certificates
                    </a>
                    <a href="${pageContext.request.contextPath}/student/bookmarks" class="sidebar-link">
                        <span class="material-symbols-rounded">bookmark</span>
                        Saved Tasks
                    </a>
                </div>

                <div class="sidebar-section">
                    <div class="sidebar-section-title">Account</div>
                    <a href="${pageContext.request.contextPath}/student/settings" class="sidebar-link">
                        <span class="material-symbols-rounded">settings</span>
                        Settings
                    </a>
                    <a href="${pageContext.request.contextPath}/logout" class="sidebar-link">
                        <span class="material-symbols-rounded">logout</span>
                        Logout
                    </a>
                </div>
            </nav>

            <div class="sidebar-footer">
                <div class="sidebar-user">
                    <div class="sidebar-user-avatar">
                        <c:choose>
                            <c:when test="${not empty student}">
                                ${student.initials}
                            </c:when>
                            <c:otherwise>
                                <span class="material-symbols-rounded">person</span>
                            </c:otherwise>
                        </c:choose>
                    </div>
                    <div class="sidebar-user-info">
                        <div class="sidebar-user-name">
                            <c:choose>
                                <c:when test="${not empty student}">${student.fullName}</c:when>
                                <c:otherwise>${currentUser.displayName}</c:otherwise>
                            </c:choose>
                        </div>
                        <div class="sidebar-user-role">Student</div>
                    </div>
                </div>
            </div>
        </aside>

        <!-- Sidebar Overlay (mobile) -->
        <div class="sidebar-overlay" id="sidebarOverlay" onclick="MicroIntern.toggleSidebar()"></div>

        <!-- Main Content -->
        <main class="dashboard-main">
            <!-- Topbar -->
            <div class="dashboard-topbar">
                <div class="topbar-left">
                    <button class="topbar-btn mobile-toggle" onclick="MicroIntern.toggleSidebar()">
                        <span class="material-symbols-rounded">menu</span>
                    </button>
                    <div>
                        <div class="topbar-title">Dashboard</div>
                        <div class="topbar-breadcrumb">Welcome back! Here's your overview.</div>
                    </div>
                </div>
                <div class="topbar-right">
                    <button class="topbar-btn" title="Notifications">
                        <span class="material-symbols-rounded">notifications</span>
                        <c:if test="${unreadNotifications > 0}">
                            <span class="topbar-badge" id="notifBadge">${unreadNotifications}</span>
                        </c:if>
                    </button>
                    <a href="${pageContext.request.contextPath}/student/profile" class="topbar-btn" title="Profile">
                        <span class="material-symbols-rounded">person</span>
                    </a>
                </div>
            </div>

            <!-- Content -->
            <div class="dashboard-content">
                <!-- Flash Message -->
                <c:if test="${not empty flashMessage}">
                    <div class="auth-alert auth-alert-${flashType}" style="margin-bottom: var(--space-6); border-radius: var(--radius-xl);">
                        <span class="material-symbols-rounded auth-alert-icon">
                            <c:choose>
                                <c:when test="${flashType == 'success'}">check_circle</c:when>
                                <c:when test="${flashType == 'danger'}">error</c:when>
                                <c:otherwise>info</c:otherwise>
                            </c:choose>
                        </span>
                        <span>${flashMessage}</span>
                    </div>
                </c:if>

                <!-- Welcome Banner -->
                <div class="welcome-banner">
                    <h2 class="welcome-title">
                        Hello, <c:choose>
                            <c:when test="${not empty student}">${student.firstName}</c:when>
                            <c:otherwise>${currentUser.displayName}</c:otherwise>
                        </c:choose>! 👋
                    </h2>
                    <p class="welcome-subtitle">
                        Ready to explore new micro-internship opportunities? Browse tasks, apply, and build your career.
                    </p>
                    <a href="${pageContext.request.contextPath}/tasks" class="btn btn-white">
                        <span class="material-symbols-rounded">search</span>
                        Browse Tasks
                    </a>
                </div>

                <!-- Stats -->
                <div class="stats-row">
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon primary">
                            <span class="material-symbols-rounded">description</span>
                        </div>
                        <div>
                            <div class="dash-stat-value">0</div>
                            <div class="dash-stat-label">Applications</div>
                        </div>
                    </div>
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon success">
                            <span class="material-symbols-rounded">task_alt</span>
                        </div>
                        <div>
                            <div class="dash-stat-value">
                                <c:choose>
                                    <c:when test="${not empty student}">${student.tasksCompleted}</c:when>
                                    <c:otherwise>0</c:otherwise>
                                </c:choose>
                            </div>
                            <div class="dash-stat-label">Tasks Completed</div>
                        </div>
                    </div>
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon warning">
                            <span class="material-symbols-rounded">star</span>
                        </div>
                        <div>
                            <div class="dash-stat-value">
                                <c:choose>
                                    <c:when test="${not empty student && student.totalRatings > 0}">${student.averageRating}</c:when>
                                    <c:otherwise>—</c:otherwise>
                                </c:choose>
                            </div>
                            <div class="dash-stat-label">Average Rating</div>
                        </div>
                    </div>
                    <div class="dash-stat-card">
                        <div class="dash-stat-icon info">
                            <span class="material-symbols-rounded">workspace_premium</span>
                        </div>
                        <div>
                            <div class="dash-stat-value">0</div>
                            <div class="dash-stat-label">Certificates</div>
                        </div>
                    </div>
                </div>

                <!-- Profile Completion -->
                <c:if test="${not empty student && student.profileCompletion < 80}">
                    <div class="profile-completion-card">
                        <div class="dash-section-header" style="margin-bottom:var(--space-2);">
                            <div class="dash-section-title">Complete Your Profile</div>
                            <span class="tag tag-warning">${student.profileCompletion}%</span>
                        </div>
                        <p style="font-size:var(--font-sm);color:var(--text-secondary);margin-bottom:var(--space-2);">
                            A complete profile increases your chances of getting selected. Add your skills, bio, and portfolio links.
                        </p>
                        <div class="profile-progress-bar">
                            <div class="profile-progress-fill" style="width:${student.profileCompletion}%"></div>
                        </div>
                        <a href="${pageContext.request.contextPath}/student/profile" class="btn btn-primary btn-sm" style="margin-top:var(--space-3);">
                            <span class="material-symbols-rounded">edit</span>
                            Complete Profile
                        </a>
                    </div>
                </c:if>

                <!-- Recommended Tasks -->
                <div class="dash-section-header">
                    <div class="dash-section-title">🔥 Recommended Tasks</div>
                    <a href="${pageContext.request.contextPath}/tasks" class="btn btn-ghost btn-sm">View All</a>
                </div>

                <div class="dash-tasks-grid">
                    <c:choose>
                        <c:when test="${not empty recentTasks}">
                            <c:forEach var="task" items="${recentTasks}">
                                <a href="${pageContext.request.contextPath}/tasks/${task.id}" class="dash-task-card">
                                    <div class="dash-task-header">
                                        <div class="dash-task-title">${task.title}</div>
                                        <span class="tag tag-${task.difficultyColor}">${task.difficulty}</span>
                                    </div>
                                    <div class="dash-task-company">${task.companyName}</div>
                                    <div class="dash-task-meta">
                                        <div class="dash-task-meta-item">
                                            <span class="material-symbols-rounded">paid</span>
                                            <span class="dash-task-budget">₹${task.budget}</span>
                                        </div>
                                        <div class="dash-task-meta-item">
                                            <span class="material-symbols-rounded">schedule</span>
                                            ${task.durationDays} days
                                        </div>
                                        <div class="dash-task-meta-item">
                                            <span class="material-symbols-rounded">group</span>
                                            ${task.applicationsCount} applied
                                        </div>
                                    </div>
                                    <c:if test="${not empty task.skills}">
                                        <div class="dash-task-tags">
                                            <c:forEach var="skill" items="${task.skillsArray}" end="3">
                                                <span class="tag tag-primary">${skill}</span>
                                            </c:forEach>
                                        </div>
                                    </c:if>
                                </a>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <div class="empty-state" style="grid-column: 1 / -1;">
                                <div class="empty-state-icon">🔍</div>
                                <div class="empty-state-title">No Tasks Available Yet</div>
                                <div class="empty-state-desc">New micro-internship opportunities are added daily. Check back soon!</div>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </main>
    </div>

    <!-- Toast Container -->
    <div class="toast-container" id="toastContainer"></div>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
