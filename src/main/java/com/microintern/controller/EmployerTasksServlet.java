package com.microintern.controller;

import com.microintern.dao.*;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;
import com.microintern.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@WebServlet(name = "EmployerTasksServlet", urlPatterns = {"/employer/tasks", "/employer/tasks/*"})
public class EmployerTasksServlet extends HttpServlet {

    private TaskDAO taskDAO;
    private CompanyDAO companyDAO;
    private CategoryDAO categoryDAO;

    @Override
    public void init() throws ServletException {
        taskDAO = new TaskDAO();
        companyDAO = new CompanyDAO();
        categoryDAO = new CategoryDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            User user = SessionUtil.getLoggedInUser(request);
            if (user == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }

            Company company = companyDAO.findByUserId(user.getId());
            request.setAttribute("company", company);

            String pathInfo = request.getPathInfo();

            if ("/new".equals(pathInfo)) {
                // New task form
                try { request.setAttribute("categories", categoryDAO.findAllActive()); } catch (Exception ignored) {}
                request.getRequestDispatcher("/WEB-INF/views/employer/new-task.jsp").forward(request, response);
            } else {
                // Task listing
                if (company != null) {
                    int page = 1;
                    try { page = Math.max(1, Integer.parseInt(request.getParameter("page"))); } catch (Exception ignored) {}
                    String statusFilter = request.getParameter("status");

                    List<Task> tasks = taskDAO.findByCompanyId(company.getId(), statusFilter, page, 20);
                    request.setAttribute("myTasks", tasks);
                }

                String[] flash = SessionUtil.getFlashMessage(request);
                if (flash != null) { request.setAttribute("flashMessage", flash[0]); request.setAttribute("flashType", flash[1]); }

                request.getRequestDispatcher("/WEB-INF/views/employer/tasks.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/employer/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            User user = SessionUtil.getLoggedInUser(request);
            if (user == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }

            Company company = companyDAO.findByUserId(user.getId());
            if (company == null || !company.isVerified()) {
                SessionUtil.setFlashMessage(request, "Company must be verified to post tasks.", "warning");
                response.sendRedirect(request.getContextPath() + "/employer/dashboard");
                return;
            }

            Task task = new Task();
            task.setCompanyId(company.getId());
            task.setTitle(ValidationUtil.clean(request.getParameter("title")));
            task.setDescription(request.getParameter("description"));
            task.setRequirements(request.getParameter("requirements"));
            task.setDeliverables(request.getParameter("deliverables"));

            String budgetStr = request.getParameter("budget");
            task.setBudget(budgetStr != null ? new BigDecimal(budgetStr) : BigDecimal.ZERO);

            String durationStr = request.getParameter("durationDays");
            task.setDurationDays(durationStr != null ? Integer.parseInt(durationStr) : 7);

            String deadlineStr = request.getParameter("deadline");
            task.setDeadline(deadlineStr != null ? Date.valueOf(deadlineStr) : Date.valueOf(LocalDate.now().plusDays(30)));

            String difficulty = request.getParameter("difficulty");
            task.setDifficulty(difficulty != null ? Task.Difficulty.valueOf(difficulty) : Task.Difficulty.INTERMEDIATE);

            String positions = request.getParameter("positions");
            task.setPositions(positions != null ? Integer.parseInt(positions) : 1);

            String taskType = request.getParameter("taskType");
            task.setTaskType(taskType != null ? Task.TaskType.valueOf(taskType) : Task.TaskType.REMOTE);

            task.setVisibility(Task.Visibility.PUBLIC);
            task.setStatus(Task.Status.OPEN);

            String categoryId = request.getParameter("categoryId");
            if (categoryId != null && !categoryId.isEmpty()) {
                try { task.setCategoryId(Long.parseLong(categoryId)); } catch (NumberFormatException ignored) {}
            }

            taskDAO.create(task);

            SessionUtil.setFlashMessage(request, "Task posted successfully! 🎉", "success");
            response.sendRedirect(request.getContextPath() + "/employer/tasks");

        } catch (Exception e) {
            e.printStackTrace();
            SessionUtil.setFlashMessage(request, "Failed to post task. Please try again.", "danger");
            response.sendRedirect(request.getContextPath() + "/employer/tasks/new");
        }
    }
}
