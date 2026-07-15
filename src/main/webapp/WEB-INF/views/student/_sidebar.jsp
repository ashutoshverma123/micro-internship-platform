<%-- Student Sidebar Include --%>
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
            <a href="${pageContext.request.contextPath}/student/dashboard" class="sidebar-link ${activePage == 'dashboard' ? 'active' : ''}">
                <span class="material-symbols-rounded">dashboard</span> Dashboard
            </a>
            <a href="${pageContext.request.contextPath}/tasks" class="sidebar-link ${activePage == 'browse' ? 'active' : ''}">
                <span class="material-symbols-rounded">work</span> Browse Tasks
            </a>
            <a href="${pageContext.request.contextPath}/live-jobs" class="sidebar-link ${activePage == 'livejobs' ? 'active' : ''}">
                <span class="material-symbols-rounded">public</span> Live Jobs
            </a>
            <a href="${pageContext.request.contextPath}/student/applications" class="sidebar-link ${activePage == 'applications' ? 'active' : ''}">
                <span class="material-symbols-rounded">description</span> My Applications
            </a>
            <a href="${pageContext.request.contextPath}/student/assignments" class="sidebar-link ${activePage == 'assignments' ? 'active' : ''}">
                <span class="material-symbols-rounded">assignment</span> My Assignments
            </a>
        </div>
        <div class="sidebar-section">
            <div class="sidebar-section-title">Profile</div>
            <a href="${pageContext.request.contextPath}/student/profile" class="sidebar-link ${activePage == 'profile' ? 'active' : ''}">
                <span class="material-symbols-rounded">person</span> My Profile
            </a>
            <a href="${pageContext.request.contextPath}/student/certificates" class="sidebar-link ${activePage == 'certificates' ? 'active' : ''}">
                <span class="material-symbols-rounded">workspace_premium</span> Certificates
            </a>
            <a href="${pageContext.request.contextPath}/student/bookmarks" class="sidebar-link ${activePage == 'bookmarks' ? 'active' : ''}">
                <span class="material-symbols-rounded">bookmark</span> Saved Tasks
            </a>
        </div>
        <div class="sidebar-section">
            <div class="sidebar-section-title">Account</div>
            <a href="${pageContext.request.contextPath}/student/settings" class="sidebar-link ${activePage == 'settings' ? 'active' : ''}">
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
                    <c:when test="${not empty student}">${student.initials}</c:when>
                    <c:otherwise><span class="material-symbols-rounded">person</span></c:otherwise>
                </c:choose>
            </div>
            <div class="sidebar-user-info">
                <div class="sidebar-user-name">
                    <c:choose>
                        <c:when test="${not empty student}">${student.firstName} ${student.lastName}</c:when>
                        <c:otherwise>${currentUser.displayName}</c:otherwise>
                    </c:choose>
                </div>
                <div class="sidebar-user-role">Student</div>
            </div>
        </div>
    </div>
</aside>
