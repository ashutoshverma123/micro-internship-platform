<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Task Detail — MicroIntern</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Rounded:opsz,wght,FILL,GRAD@24,400,1,0&display=swap">
    <style>
        .task-detail-layout { max-width: var(--container-xl); margin: 0 auto; padding: var(--space-6); display: grid; grid-template-columns: 1fr 380px; gap: var(--space-8); }
        .task-main { }
        .task-sidebar { }

        .task-back { display: inline-flex; align-items: center; gap: var(--space-2); color: var(--text-secondary); font-size: var(--font-sm); font-weight: 500; margin-bottom: var(--space-6); transition: color var(--transition-fast); }
        .task-back:hover { color: var(--primary); }

        .task-header-card { background: var(--card-bg); border: 1px solid var(--card-border); border-radius: var(--radius-2xl); padding: var(--space-8); margin-bottom: var(--space-6); position: relative; overflow: hidden; }
        .task-header-card::before { content: ''; position: absolute; top: 0; left: 0; right: 0; height: 5px; background: linear-gradient(90deg, var(--primary), var(--accent)); }
        .task-header-company { display: flex; align-items: center; gap: var(--space-3); margin-bottom: var(--space-4); }
        .task-header-company-avatar { width: 48px; height: 48px; border-radius: var(--radius-xl); background: linear-gradient(135deg, var(--primary), var(--accent)); display: flex; align-items: center; justify-content: center; color: white; font-weight: 700; font-size: var(--font-lg); }
        .task-header-title { font-size: var(--font-3xl); font-weight: 800; margin-bottom: var(--space-4); color: var(--text-primary); }
        .task-header-meta { display: flex; flex-wrap: wrap; gap: var(--space-5); }
        .task-meta-item { display: flex; align-items: center; gap: var(--space-2); font-size: var(--font-sm); color: var(--text-secondary); }
        .task-meta-item .material-symbols-rounded { font-size: 20px; color: var(--text-tertiary); }
        .task-meta-budget { color: var(--success-dark); font-weight: 700; font-size: var(--font-lg); }

        .task-section { background: var(--card-bg); border: 1px solid var(--card-border); border-radius: var(--radius-xl); padding: var(--space-6); margin-bottom: var(--space-6); }
        .task-section-title { font-size: var(--font-lg); font-weight: 700; color: var(--text-primary); margin-bottom: var(--space-4); display: flex; align-items: center; gap: var(--space-2); }
        .task-section-title .material-symbols-rounded { color: var(--primary); }
        .task-section-content { font-size: var(--font-sm); color: var(--text-secondary); line-height: 1.8; }
        .task-section-content p { margin-bottom: var(--space-3); }

        .task-tags { display: flex; flex-wrap: wrap; gap: var(--space-2); margin-top: var(--space-4); }

        .sidebar-card { background: var(--card-bg); border: 1px solid var(--card-border); border-radius: var(--radius-xl); padding: var(--space-6); margin-bottom: var(--space-6); }
        .sidebar-card-title { font-size: var(--font-base); font-weight: 700; margin-bottom: var(--space-4); color: var(--text-primary); }

        .apply-section { text-align: center; padding: var(--space-8); }
        .apply-section .btn { width: 100%; justify-content: center; padding: var(--space-4); font-size: var(--font-base); }

        .info-row { display: flex; justify-content: space-between; padding: var(--space-3) 0; border-bottom: 1px solid var(--bg-secondary); font-size: var(--font-sm); }
        .info-row:last-child { border-bottom: none; }
        .info-label { color: var(--text-tertiary); }
        .info-value { color: var(--text-primary); font-weight: 600; }

        @media (max-width: 968px) { .task-detail-layout { grid-template-columns: 1fr; } }
    </style>
</head>
<body>
    <div class="task-detail-layout">
        <div class="task-main">
            <a href="${pageContext.request.contextPath}/tasks" class="task-back">
                <span class="material-symbols-rounded">arrow_back</span> Back to Tasks
            </a>

            <!-- Task Header -->
            <div class="task-header-card">
                <div class="task-header-company">
                    <div class="task-header-company-avatar">
                        ${task.companyName != null ? task.companyName.substring(0, 1) : '?'}
                    </div>
                    <div>
                        <div style="font-weight:600;color:var(--text-primary);">${task.companyName}</div>
                        <div style="font-size:var(--font-xs);color:var(--text-tertiary);">Posted ${task.createdAt}</div>
                    </div>
                </div>

                <h1 class="task-header-title">${task.title}</h1>

                <div class="task-header-meta">
                    <div class="task-meta-item task-meta-budget">
                        <span class="material-symbols-rounded">payments</span> ₹${task.budget}
                    </div>
                    <div class="task-meta-item">
                        <span class="material-symbols-rounded">schedule</span> ${task.durationDays} days
                    </div>
                    <div class="task-meta-item">
                        <span class="material-symbols-rounded">signal_cellular_alt</span> ${task.difficulty}
                    </div>
                    <div class="task-meta-item">
                        <span class="material-symbols-rounded">location_on</span> ${task.taskType}
                    </div>
                    <div class="task-meta-item">
                        <span class="material-symbols-rounded">group</span> ${task.applicationsCount} applications
                    </div>
                </div>

                <c:if test="${not empty task.skills}">
                    <div class="task-tags">
                        <c:forEach var="skill" items="${task.skills.split(',')}">
                            <span class="badge badge-primary">${skill.trim()}</span>
                        </c:forEach>
                    </div>
                </c:if>
            </div>

            <!-- Description -->
            <div class="task-section">
                <div class="task-section-title">
                    <span class="material-symbols-rounded">description</span> Description
                </div>
                <div class="task-section-content">${task.description}</div>
            </div>

            <!-- Requirements -->
            <c:if test="${not empty task.requirements}">
                <div class="task-section">
                    <div class="task-section-title">
                        <span class="material-symbols-rounded">checklist</span> Requirements
                    </div>
                    <div class="task-section-content">${task.requirements}</div>
                </div>
            </c:if>

            <!-- Deliverables -->
            <c:if test="${not empty task.deliverables}">
                <div class="task-section">
                    <div class="task-section-title">
                        <span class="material-symbols-rounded">package_2</span> Deliverables
                    </div>
                    <div class="task-section-content">${task.deliverables}</div>
                </div>
            </c:if>
        </div>

        <!-- Sidebar -->
        <div class="task-sidebar">
            <!-- Apply Card -->
            <div class="sidebar-card" style="border-color: var(--primary-200); background: linear-gradient(135deg, var(--primary-50), white);">
                <c:choose>
                    <c:when test="${hasApplied}">
                        <div class="apply-section">
                            <div style="font-size: 48px; margin-bottom: var(--space-3);">✅</div>
                            <h3 style="color: var(--success-dark); margin-bottom: var(--space-2);">Already Applied!</h3>
                            <p style="font-size: var(--font-sm); color: var(--text-secondary);">You've submitted your application. Check your dashboard for status updates.</p>
                            <a href="${pageContext.request.contextPath}/student/applications" class="btn btn-secondary" style="margin-top: var(--space-4); width: 100%; justify-content: center;">
                                View My Applications
                            </a>
                        </div>
                    </c:when>
                    <c:when test="${not empty currentUser && currentUser.role == 'STUDENT'}">
                        <div class="apply-section">
                            <h3 style="margin-bottom: var(--space-2);">Interested?</h3>
                            <p style="font-size: var(--font-sm); color: var(--text-secondary); margin-bottom: var(--space-4);">Apply now and stand out!</p>
                            <button class="btn btn-primary" onclick="MicroIntern.openModal('applyModal')">
                                <span class="material-symbols-rounded">send</span> Apply Now
                            </button>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="apply-section">
                            <h3 style="margin-bottom: var(--space-2);">Want to Apply?</h3>
                            <p style="font-size: var(--font-sm); color: var(--text-secondary); margin-bottom: var(--space-4);">Log in as a student to apply.</p>
                            <a href="${pageContext.request.contextPath}/login" class="btn btn-primary" style="width: 100%; justify-content: center;">
                                <span class="material-symbols-rounded">login</span> Log In to Apply
                            </a>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>

            <!-- Task Info -->
            <div class="sidebar-card">
                <div class="sidebar-card-title">Task Details</div>
                <div class="info-row"><span class="info-label">Budget</span><span class="info-value" style="color:var(--success-dark);">₹${task.budget}</span></div>
                <div class="info-row"><span class="info-label">Duration</span><span class="info-value">${task.durationDays} days</span></div>
                <div class="info-row"><span class="info-label">Deadline</span><span class="info-value">${task.deadline}</span></div>
                <div class="info-row"><span class="info-label">Difficulty</span><span class="info-value">${task.difficulty}</span></div>
                <div class="info-row"><span class="info-label">Type</span><span class="info-value">${task.taskType}</span></div>
                <div class="info-row"><span class="info-label">Positions</span><span class="info-value">${task.positions - task.filledPositions} open</span></div>
                <div class="info-row"><span class="info-label">Views</span><span class="info-value">${task.viewsCount}</span></div>
            </div>

            <!-- Company Info -->
            <div class="sidebar-card">
                <div class="sidebar-card-title">About the Company</div>
                <div style="display:flex;align-items:center;gap:var(--space-3);margin-bottom:var(--space-3);">
                    <div class="task-header-company-avatar" style="width:40px;height:40px;font-size:var(--font-sm);">
                        ${task.companyName != null ? task.companyName.substring(0, 1) : '?'}
                    </div>
                    <div style="font-weight:700;font-size:var(--font-base);">${task.companyName}</div>
                </div>
                <c:if test="${not empty task.categoryName}">
                    <div class="info-row"><span class="info-label">Category</span><span class="info-value">${task.categoryName}</span></div>
                </c:if>
            </div>
        </div>
    </div>

    <!-- Apply Modal -->
    <c:if test="${not empty currentUser && currentUser.role == 'STUDENT' && !hasApplied}">
        <div class="modal-overlay" id="applyModal">
            <div class="modal" style="max-width: 600px;">
                <div class="modal-header">
                    <div class="modal-title">Apply to: ${task.title}</div>
                    <button class="modal-close" onclick="MicroIntern.closeModal('applyModal')">
                        <span class="material-symbols-rounded">close</span>
                    </button>
                </div>
                <form method="post" action="${pageContext.request.contextPath}/tasks/${task.id}">
                    <input type="hidden" name="action" value="apply">
                    <input type="hidden" name="taskId" value="${task.id}">
                    <div class="modal-body">
                        <div class="form-group">
                            <label class="form-label">Cover Letter <span class="required">*</span></label>
                            <textarea name="coverLetter" class="form-textarea" rows="4" placeholder="Why are you interested in this task?" required></textarea>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Why are you suitable?</label>
                            <textarea name="whySuitable" class="form-textarea" rows="3" placeholder="Describe your relevant skills and experience..."></textarea>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Portfolio Links</label>
                            <input type="text" name="portfolioLinks" class="form-input" placeholder="GitHub, portfolio, or project links">
                        </div>
                        <div class="form-group">
                            <label class="form-label">Completion Plan</label>
                            <textarea name="completionPlan" class="form-textarea" rows="3" placeholder="How will you approach and complete this task?"></textarea>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" onclick="MicroIntern.closeModal('applyModal')">Cancel</button>
                        <button type="submit" class="btn btn-primary"><span class="material-symbols-rounded">send</span> Submit Application</button>
                    </div>
                </form>
            </div>
        </div>
    </c:if>

    <div class="toast-container" id="toastContainer"></div>
    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
