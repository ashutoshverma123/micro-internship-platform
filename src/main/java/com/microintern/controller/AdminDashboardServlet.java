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
 * Admin Dashboard Servlet.
 */
@WebServlet(name = "AdminDashboardServlet", urlPatterns = {"/admin/dashboard"})
public class AdminDashboardServlet extends HttpServlet {

    private UserDAO userDAO;
    private CompanyDAO companyDAO;
    private TaskDAO taskDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
        companyDAO = new CompanyDAO();
        taskDAO = new TaskDAO();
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

            // Dashboard statistics
            int totalStudents = userDAO.countByRole("STUDENT");
            int totalEmployers = userDAO.countByRole("EMPLOYER");
            int totalTasks = taskDAO.countAll(null);
            int verifiedCompanies = companyDAO.countVerified();
            int pendingCompanies = companyDAO.countAll("PENDING");

            request.setAttribute("totalStudents", totalStudents);
            request.setAttribute("totalEmployers", totalEmployers);
            request.setAttribute("totalTasks", totalTasks);
            request.setAttribute("verifiedCompanies", verifiedCompanies);
            request.setAttribute("pendingCompanies", pendingCompanies);

            // Recent users
            List<User> recentUsers = userDAO.findAll(null, null, 1, 10);
            request.setAttribute("recentUsers", recentUsers);

            // Pending verifications
            List<Company> pendingList = companyDAO.findAll("PENDING", null, 1, 10);
            request.setAttribute("pendingVerifications", pendingList);

            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) {
                request.setAttribute("flashMessage", flash[0]);
                request.setAttribute("flashType", flash[1]);
            }

            request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}
