package com.microintern.controller;

import com.microintern.dao.*;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * Browse Tasks & Task Detail Servlet.
 * Handles the public task marketplace.
 */
@WebServlet(name = "TaskBrowseServlet", urlPatterns = {"/tasks", "/tasks/*"})
public class TaskBrowseServlet extends HttpServlet {

    private TaskDAO taskDAO;
    private CategoryDAO categoryDAO;
    private ApplicationDAO applicationDAO;
    private BookmarkDAO bookmarkDAO;
    private StudentDAO studentDAO;

    @Override
    public void init() throws ServletException {
        taskDAO = new TaskDAO();
        categoryDAO = new CategoryDAO();
        applicationDAO = new ApplicationDAO();
        bookmarkDAO = new BookmarkDAO();
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();

        if (pathInfo != null && pathInfo.length() > 1) {
            // Task detail: /tasks/{id}
            handleTaskDetail(request, response, pathInfo.substring(1));
        } else {
            // Task listing: /tasks
            handleTaskListing(request, response);
        }
    }

    private void handleTaskListing(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String keyword = request.getParameter("q");
            String categoryIdStr = request.getParameter("category");
            String difficulty = request.getParameter("difficulty");
            String minBudgetStr = request.getParameter("minBudget");
            String maxBudgetStr = request.getParameter("maxBudget");
            String sortBy = request.getParameter("sort");
            String pageStr = request.getParameter("page");

            Long categoryId = null;
            BigDecimal minBudget = null, maxBudget = null;
            int page = 1;

            if (categoryIdStr != null && !categoryIdStr.isEmpty()) {
                try { categoryId = Long.parseLong(categoryIdStr); } catch (NumberFormatException ignored) {}
            }
            if (minBudgetStr != null && !minBudgetStr.isEmpty()) {
                try { minBudget = new BigDecimal(minBudgetStr); } catch (NumberFormatException ignored) {}
            }
            if (maxBudgetStr != null && !maxBudgetStr.isEmpty()) {
                try { maxBudget = new BigDecimal(maxBudgetStr); } catch (NumberFormatException ignored) {}
            }
            if (pageStr != null) {
                try { page = Math.max(1, Integer.parseInt(pageStr)); } catch (NumberFormatException ignored) {}
            }

            int pageSize = 12;
            List<Task> tasks = taskDAO.search(keyword, categoryId, difficulty, minBudget, maxBudget, sortBy, page, pageSize);
            int totalTasks = taskDAO.countSearch(keyword, categoryId, difficulty, minBudget, maxBudget);
            int totalPages = (int) Math.ceil((double) totalTasks / pageSize);

            request.setAttribute("tasks", tasks);
            request.setAttribute("totalTasks", totalTasks);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPages", totalPages);

            // Filters
            request.setAttribute("keyword", keyword);
            request.setAttribute("selectedCategory", categoryIdStr);
            request.setAttribute("selectedDifficulty", difficulty);
            request.setAttribute("minBudget", minBudgetStr);
            request.setAttribute("maxBudget", maxBudgetStr);
            request.setAttribute("sortBy", sortBy);

            // Categories for filter
            try {
                request.setAttribute("categories", categoryDAO.findAllActive());
            } catch (Exception ignored) {}

            // Check if logged in for bookmark status
            User user = SessionUtil.getLoggedInUser(request);
            if (user != null) {
                request.setAttribute("currentUser", user);
            }

            request.getRequestDispatcher("/WEB-INF/views/student/browse-tasks.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Unable to load tasks. Please try again.");
            request.getRequestDispatcher("/WEB-INF/views/student/browse-tasks.jsp").forward(request, response);
        }
    }

    private void handleTaskDetail(HttpServletRequest request, HttpServletResponse response, String idStr)
            throws ServletException, IOException {
        try {
            long taskId = Long.parseLong(idStr);
            Task task = taskDAO.findById(taskId);

            if (task == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            // Increment views
            taskDAO.incrementViews(taskId);

            request.setAttribute("task", task);

            // Check if logged-in student has already applied or bookmarked
            User user = SessionUtil.getLoggedInUser(request);
            if (user != null) {
                request.setAttribute("currentUser", user);
                if ("STUDENT".equals(user.getRole().name())) {
                    Student student = studentDAO.findByUserId(user.getId());
                    if (student != null) {
                        request.setAttribute("student", student);
                        request.setAttribute("hasApplied", applicationDAO.hasApplied(student.getId(), taskId));
                        request.setAttribute("isBookmarked", bookmarkDAO.isBookmarked(user.getId(), taskId));
                    }
                }
            }

            request.getRequestDispatcher("/WEB-INF/views/student/task-detail.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        User user = SessionUtil.getLoggedInUser(request);

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            if ("apply".equals(action)) {
                handleApply(request, response, user);
            } else if ("bookmark".equals(action)) {
                handleBookmark(request, response, user);
            }
        } catch (Exception e) {
            e.printStackTrace();
            SessionUtil.setFlashMessage(request, "An error occurred. Please try again.", "danger");
            response.sendRedirect(request.getContextPath() + "/tasks");
        }
    }

    private void handleApply(HttpServletRequest request, HttpServletResponse response, User user)
            throws Exception {
        long taskId = Long.parseLong(request.getParameter("taskId"));
        Student student = studentDAO.findByUserId(user.getId());

        if (student == null) {
            SessionUtil.setFlashMessage(request, "Please complete your profile first.", "warning");
            response.sendRedirect(request.getContextPath() + "/student/profile");
            return;
        }

        if (applicationDAO.hasApplied(student.getId(), taskId)) {
            SessionUtil.setFlashMessage(request, "You have already applied to this task.", "warning");
            response.sendRedirect(request.getContextPath() + "/tasks/" + taskId);
            return;
        }

        Application app = new Application();
        app.setTaskId(taskId);
        app.setStudentId(student.getId());
        app.setCoverLetter(request.getParameter("coverLetter"));
        app.setWhySuitable(request.getParameter("whySuitable"));
        app.setPortfolioLinks(request.getParameter("portfolioLinks"));
        app.setAvailabilityNote(request.getParameter("availabilityNote"));
        app.setCompletionPlan(request.getParameter("completionPlan"));

        applicationDAO.create(app);
        taskDAO.incrementApplications(taskId);

        SessionUtil.setFlashMessage(request, "Application submitted successfully! 🎉", "success");
        response.sendRedirect(request.getContextPath() + "/student/applications");
    }

    private void handleBookmark(HttpServletRequest request, HttpServletResponse response, User user)
            throws Exception {
        long taskId = Long.parseLong(request.getParameter("taskId"));
        String toggle = request.getParameter("toggle");

        if ("remove".equals(toggle)) {
            bookmarkDAO.remove(user.getId(), taskId);
        } else {
            bookmarkDAO.add(user.getId(), taskId);
        }

        response.sendRedirect(request.getContextPath() + "/tasks/" + taskId);
    }
}
