package com.microintern.controller;

import com.microintern.dao.*;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "EmployerApplicationsServlet", urlPatterns = {"/employer/applications"})
public class EmployerApplicationsServlet extends HttpServlet {

    private ApplicationDAO applicationDAO;
    private CompanyDAO companyDAO;

    @Override
    public void init() throws ServletException {
        applicationDAO = new ApplicationDAO();
        companyDAO = new CompanyDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            User user = SessionUtil.getLoggedInUser(request);
            if (user == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }

            Company company = companyDAO.findByUserId(user.getId());
            request.setAttribute("company", company);

            if (company != null) {
                int page = 1;
                try { page = Math.max(1, Integer.parseInt(request.getParameter("page"))); } catch (Exception ignored) {}
                List<Application> applications = applicationDAO.findByCompanyId(company.getId(), page, 20);
                request.setAttribute("applications", applications);
            }

            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) { request.setAttribute("flashMessage", flash[0]); request.setAttribute("flashType", flash[1]); }

            request.getRequestDispatcher("/WEB-INF/views/employer/applications.jsp").forward(request, response);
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

            long appId = Long.parseLong(request.getParameter("applicationId"));
            String statusStr = request.getParameter("status");
            String notes = request.getParameter("notes");

            Application.Status status = Application.Status.valueOf(statusStr);
            applicationDAO.updateStatus(appId, status, notes);

            SessionUtil.setFlashMessage(request, "Application status updated!", "success");
            response.sendRedirect(request.getContextPath() + "/employer/applications");
        } catch (Exception e) {
            e.printStackTrace();
            SessionUtil.setFlashMessage(request, "Failed to update status.", "danger");
            response.sendRedirect(request.getContextPath() + "/employer/applications");
        }
    }
}
