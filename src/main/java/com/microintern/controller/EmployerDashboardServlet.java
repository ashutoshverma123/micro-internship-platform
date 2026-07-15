package com.microintern.controller;

import com.microintern.dao.*;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Employer Dashboard Servlet.
 */
@WebServlet(name = "EmployerDashboardServlet", urlPatterns = {"/employer/dashboard"})
public class EmployerDashboardServlet extends HttpServlet {

    private CompanyDAO companyDAO;
    private TaskDAO taskDAO;
    private NotificationDAO notificationDAO;

    @Override
    public void init() throws ServletException {
        companyDAO = new CompanyDAO();
        taskDAO = new TaskDAO();
        notificationDAO = new NotificationDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            User user = SessionUtil.getLoggedInUser(request);
            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }

            Company company = companyDAO.findByUserId(user.getId());
            request.setAttribute("company", company);

            if (company != null) {
                List<Task> myTasks = taskDAO.findByCompanyId(company.getId(), null, 1, 10);
                request.setAttribute("myTasks", myTasks);

                int openTasks = taskDAO.countAll("OPEN");
                request.setAttribute("openTasksCount", openTasks);
            }

            List<Notification> notifications = notificationDAO.findByUserId(user.getId(), 10);
            request.setAttribute("notifications", notifications);

            int unreadCount = notificationDAO.countUnread(user.getId());
            request.setAttribute("unreadNotifications", unreadCount);

            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) {
                request.setAttribute("flashMessage", flash[0]);
                request.setAttribute("flashType", flash[1]);
            }

            request.getRequestDispatcher("/WEB-INF/views/employer/dashboard.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}
