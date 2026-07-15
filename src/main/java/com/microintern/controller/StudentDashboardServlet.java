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
 * Student Dashboard Servlet.
 */
@WebServlet(name = "StudentDashboardServlet", urlPatterns = {"/student/dashboard"})
public class StudentDashboardServlet extends HttpServlet {

    private StudentDAO studentDAO;
    private TaskDAO taskDAO;
    private NotificationDAO notificationDAO;

    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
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

            // Get student profile
            Student student = studentDAO.findByUserId(user.getId());
            request.setAttribute("student", student);

            // Get recent tasks for recommendations
            List<Task> recentTasks = taskDAO.getRecent(6);
            request.setAttribute("recentTasks", recentTasks);

            // Get notifications
            List<Notification> notifications = notificationDAO.findByUserId(user.getId(), 10);
            request.setAttribute("notifications", notifications);

            int unreadCount = notificationDAO.countUnread(user.getId());
            request.setAttribute("unreadNotifications", unreadCount);

            // Flash messages
            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) {
                request.setAttribute("flashMessage", flash[0]);
                request.setAttribute("flashType", flash[1]);
            }

            request.getRequestDispatcher("/WEB-INF/views/student/dashboard.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}
