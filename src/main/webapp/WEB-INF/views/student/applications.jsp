<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Applications — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
</head>
<body>
    <div class="dashboard-layout">
        <%@ include file="/WEB-INF/views/student/_sidebar.jsp" %>
        <div class="sidebar-overlay" id="sidebarOverlay" onclick="MicroIntern.toggleSidebar()"></div>
        <main class="dashboard-main">
            <div class="dashboard-topbar">
                <div class="topbar-left">
                    <button class="topbar-btn mobile-toggle" onclick="MicroIntern.toggleSidebar()"><span class="material-symbols-rounded">menu</span></button>
                    <div>
                        <div class="topbar-title">My Applications</div>
                        <div class="topbar-breadcrumb">Track your submitted applications</div>
                    </div>
                </div>
            </div>
            <div class="dashboard-content">
                <c:if test="${not empty flashMessage}">
                    <div class="auth-alert auth-alert-${flashType}" style="margin-bottom:var(--space-6);border-radius:var(--radius-xl);">
                        <span class="material-symbols-rounded auth-alert-icon">check_circle</span>
                        <span>${flashMessage}</span>
                    </div>
                </c:if>
                <c:choose>
                    <c:when test="${not empty applications}">
                        <div class="dash-table-container">
                            <table class="dash-table">
                                <thead>
                                    <tr>
                                        <th>Task</th>
                                        <th>Company</th>
                                        <th>Budget</th>
                                        <th>Status</th>
                                        <th>Applied</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="app" items="${applications}">
                                        <tr>
                                            <td><strong><a href="${pageContext.request.contextPath}/tasks/${app.taskId}" style="color:var(--text-primary);">${app.taskTitle}</a></strong></td>
                                            <td style="color:var(--text-secondary);">${app.companyName}</td>
                                            <td class="dash-task-budget">₹${app.taskBudget}</td>
                                            <td><span class="tag tag-${app.statusColor}">${app.statusLabel}</span></td>
                                            <td style="color:var(--text-tertiary);font-size:var(--font-xs);">${app.appliedAt}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-state">
                            <div class="empty-state-icon">📝</div>
                            <div class="empty-state-title">No Applications Yet</div>
                            <div class="empty-state-desc">Start applying to micro-internships to build your portfolio and gain experience.</div>
                            <a href="${pageContext.request.contextPath}/tasks" class="btn btn-primary">
                                <span class="material-symbols-rounded">search</span> Browse Tasks
                            </a>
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
