<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Browse Tasks — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
    <style>
        .tasks-hero { background: linear-gradient(135deg, #1e3a8a 0%, #2563eb 50%, #06b6d4 100%); padding: var(--space-12) var(--space-6); text-align: center; color: white; border-radius: var(--radius-2xl); margin-bottom: var(--space-8); position: relative; overflow: hidden; }
        .tasks-hero::before { content: ''; position: absolute; inset: 0; background: url("data:image/svg+xml,%3Csvg width='60' height='60' viewBox='0 0 60 60' xmlns='http://www.w3.org/2000/svg'%3E%3Cg fill='none' fill-rule='evenodd'%3E%3Cg fill='%23ffffff' fill-opacity='0.05'%3E%3Cpath d='M36 34v-4h-2v4h-4v2h4v4h2v-4h4v-2h-4zm0-30V0h-2v4h-4v2h4v4h2V6h4V4h-4zM6 34v-4H4v4H0v2h4v4h2v-4h4v-2H6zM6 4V0H4v4H0v2h4v4h2V6h4V4H6z'/%3E%3C/g%3E%3C/g%3E%3C/svg%3E"); }
        .tasks-hero h1 { font-size: var(--font-4xl); margin-bottom: var(--space-3); position: relative; }
        .tasks-hero p { font-size: var(--font-lg); opacity: 0.9; position: relative; max-width: 600px; margin: 0 auto; }

        .filter-bar { display: flex; flex-wrap: wrap; gap: var(--space-3); align-items: center; margin-bottom: var(--space-8); padding: var(--space-5); background: var(--card-bg); border-radius: var(--radius-xl); border: 1px solid var(--card-border); box-shadow: var(--shadow-sm); }
        .filter-bar .form-input, .filter-bar .form-select { flex: 1; min-width: 160px; }
        .filter-bar .btn { flex-shrink: 0; }

        .tasks-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(340px, 1fr)); gap: var(--space-6); margin-bottom: var(--space-8); }

        .task-card { background: var(--card-bg); border: 1px solid var(--card-border); border-radius: var(--radius-xl); padding: var(--space-6); transition: all var(--transition-base); display: flex; flex-direction: column; position: relative; overflow: hidden; }
        .task-card::before { content: ''; position: absolute; top: 0; left: 0; right: 0; height: 4px; background: linear-gradient(90deg, var(--primary), var(--accent)); opacity: 0; transition: opacity var(--transition-base); }
        .task-card:hover { transform: translateY(-6px); box-shadow: var(--shadow-xl); border-color: var(--primary-200); }
        .task-card:hover::before { opacity: 1; }

        .task-card-header { display: flex; align-items: flex-start; justify-content: space-between; margin-bottom: var(--space-4); }
        .task-card-company { display: flex; align-items: center; gap: var(--space-3); }
        .task-card-company-avatar { width: 42px; height: 42px; border-radius: var(--radius-lg); background: linear-gradient(135deg, var(--primary-100), var(--primary-200)); display: flex; align-items: center; justify-content: center; color: var(--primary); font-weight: 700; font-size: var(--font-sm); flex-shrink: 0; }
        .task-card-company-name { font-size: var(--font-sm); color: var(--text-secondary); font-weight: 500; }
        .task-card-badge { display: inline-flex; align-items: center; gap: 4px; padding: 2px var(--space-3); border-radius: var(--radius-full); font-size: var(--font-xs); font-weight: 600; }

        .task-card-title { font-size: var(--font-lg); font-weight: 700; color: var(--text-primary); margin-bottom: var(--space-2); line-height: 1.4; }
        .task-card-title a { color: inherit; }
        .task-card-title a:hover { color: var(--primary); }
        .task-card-desc { font-size: var(--font-sm); color: var(--text-secondary); line-height: 1.6; margin-bottom: var(--space-4); display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden; }

        .task-card-tags { display: flex; flex-wrap: wrap; gap: var(--space-2); margin-bottom: var(--space-4); }
        .task-card-tag { padding: 2px var(--space-3); border-radius: var(--radius-full); font-size: 11px; font-weight: 600; background: var(--bg-secondary); color: var(--text-secondary); }

        .task-card-meta { display: flex; flex-wrap: wrap; gap: var(--space-4); margin-top: auto; padding-top: var(--space-4); border-top: 1px solid var(--card-border); }
        .task-card-meta-item { display: flex; align-items: center; gap: var(--space-1); font-size: var(--font-xs); color: var(--text-tertiary); }
        .task-card-meta-item .material-symbols-rounded { font-size: 16px; }
        .task-card-budget { font-weight: 700; color: var(--success-dark); font-size: var(--font-sm); }

        .task-card-footer { display: flex; justify-content: space-between; align-items: center; margin-top: var(--space-4); }

        .pagination { display: flex; justify-content: center; gap: var(--space-2); margin-top: var(--space-8); }
        .page-link { padding: var(--space-2) var(--space-4); border-radius: var(--radius-lg); font-size: var(--font-sm); font-weight: 500; color: var(--text-secondary); background: var(--card-bg); border: 1px solid var(--card-border); transition: all var(--transition-fast); text-decoration: none; }
        .page-link:hover, .page-link.active { background: var(--primary); color: white; border-color: var(--primary); }

        .results-info { color: var(--text-tertiary); font-size: var(--font-sm); margin-bottom: var(--space-4); }
        @media (max-width: 768px) { .tasks-grid { grid-template-columns: 1fr; } }
    </style>
</head>
<body>
    <div class="dashboard-content" style="max-width: var(--container-xl); margin: 0 auto; padding: var(--space-6);">
        <!-- Hero -->
        <div class="tasks-hero">
            <h1>🚀 Browse Micro-Internships</h1>
            <p>Discover real-world projects from startups and companies. Apply, deliver, and build your portfolio.</p>
        </div>

        <!-- Filter Bar -->
        <form class="filter-bar" method="get" action="${pageContext.request.contextPath}/tasks">
            <div class="input-group" style="flex:2;min-width:200px;">
                <span class="material-symbols-rounded input-icon">search</span>
                <input type="text" name="q" class="form-input" placeholder="Search tasks..." value="${keyword}">
            </div>
            <select name="difficulty" class="form-select">
                <option value="">All Levels</option>
                <option value="BEGINNER" ${selectedDifficulty == 'BEGINNER' ? 'selected' : ''}>Beginner</option>
                <option value="INTERMEDIATE" ${selectedDifficulty == 'INTERMEDIATE' ? 'selected' : ''}>Intermediate</option>
                <option value="ADVANCED" ${selectedDifficulty == 'ADVANCED' ? 'selected' : ''}>Advanced</option>
                <option value="EXPERT" ${selectedDifficulty == 'EXPERT' ? 'selected' : ''}>Expert</option>
            </select>
            <select name="sort" class="form-select">
                <option value="latest" ${sortBy == 'latest' ? 'selected' : ''}>Latest</option>
                <option value="budget_desc" ${sortBy == 'budget_desc' ? 'selected' : ''}>Highest Budget</option>
                <option value="budget_asc" ${sortBy == 'budget_asc' ? 'selected' : ''}>Lowest Budget</option>
                <option value="deadline" ${sortBy == 'deadline' ? 'selected' : ''}>Deadline Soon</option>
                <option value="popular" ${sortBy == 'popular' ? 'selected' : ''}>Most Popular</option>
            </select>
            <button type="submit" class="btn btn-primary">
                <span class="material-symbols-rounded">filter_list</span> Filter
            </button>
        </form>

        <!-- Results Info -->
        <c:if test="${not empty totalTasks}">
            <div class="results-info">
                Showing <strong>${tasks.size()}</strong> of <strong>${totalTasks}</strong> tasks
                <c:if test="${not empty keyword}"> matching "<strong>${keyword}</strong>"</c:if>
            </div>
        </c:if>

        <!-- Tasks Grid -->
        <c:choose>
            <c:when test="${not empty tasks}">
                <div class="tasks-grid">
                    <c:forEach var="task" items="${tasks}">
                        <div class="task-card">
                            <div class="task-card-header">
                                <div class="task-card-company">
                                    <div class="task-card-company-avatar">
                                        <c:choose>
                                            <c:when test="${not empty task.companyName}">${task.companyName.substring(0, 1)}</c:when>
                                            <c:otherwise><span class="material-symbols-rounded">business</span></c:otherwise>
                                        </c:choose>
                                    </div>
                                    <span class="task-card-company-name">${task.companyName}</span>
                                </div>
                                <span class="task-card-badge badge-${task.statusColor}">${task.difficulty}</span>
                            </div>

                            <div class="task-card-title">
                                <a href="${pageContext.request.contextPath}/tasks/${task.id}">${task.title}</a>
                            </div>

                            <div class="task-card-desc">
                                ${task.description.length() > 120 ? task.description.substring(0, 120).concat('...') : task.description}
                            </div>

                            <c:if test="${not empty task.skills}">
                                <div class="task-card-tags">
                                    <c:forEach var="skill" items="${task.skills.split(',')}">
                                        <span class="task-card-tag">${skill.trim()}</span>
                                    </c:forEach>
                                </div>
                            </c:if>

                            <div class="task-card-meta">
                                <div class="task-card-meta-item task-card-budget">
                                    <span class="material-symbols-rounded">payments</span>
                                    ₹${task.budget}
                                </div>
                                <div class="task-card-meta-item">
                                    <span class="material-symbols-rounded">schedule</span>
                                    ${task.durationDays} days
                                </div>
                                <div class="task-card-meta-item">
                                    <span class="material-symbols-rounded">group</span>
                                    ${task.applicationsCount} applied
                                </div>
                            </div>

                            <div class="task-card-footer">
                                <a href="${pageContext.request.contextPath}/tasks/${task.id}" class="btn btn-primary btn-sm">
                                    View Details <span class="material-symbols-rounded">arrow_forward</span>
                                </a>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="empty-state">
                    <div class="empty-state-icon">🔍</div>
                    <div class="empty-state-title">No Tasks Found</div>
                    <div class="empty-state-desc">No micro-internships match your search criteria. Try adjusting filters or check back later.</div>
                    <a href="${pageContext.request.contextPath}/tasks" class="btn btn-primary">Clear Filters</a>
                </div>
            </c:otherwise>
        </c:choose>

        <!-- Pagination -->
        <c:if test="${totalPages > 1}">
            <div class="pagination">
                <c:if test="${currentPage > 1}">
                    <a href="${pageContext.request.contextPath}/tasks?page=${currentPage - 1}&q=${keyword}&difficulty=${selectedDifficulty}&sort=${sortBy}" class="page-link">← Previous</a>
                </c:if>
                <c:forEach begin="1" end="${totalPages}" var="p">
                    <a href="${pageContext.request.contextPath}/tasks?page=${p}&q=${keyword}&difficulty=${selectedDifficulty}&sort=${sortBy}" class="page-link ${p == currentPage ? 'active' : ''}">${p}</a>
                </c:forEach>
                <c:if test="${currentPage < totalPages}">
                    <a href="${pageContext.request.contextPath}/tasks?page=${currentPage + 1}&q=${keyword}&difficulty=${selectedDifficulty}&sort=${sortBy}" class="page-link">Next →</a>
                </c:if>
            </div>
        </c:if>
    </div>

    <div class="toast-container" id="toastContainer"></div>
    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
