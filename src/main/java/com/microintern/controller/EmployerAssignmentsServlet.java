package com.microintern.controller;

import com.microintern.dao.*;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "EmployerAssignmentsServlet", urlPatterns = {"/employer/assignments"})
public class EmployerAssignmentsServlet extends HttpServlet {

    private AssignmentDAO assignmentDAO;
    private CompanyDAO companyDAO;

    @Override
    public void init() throws ServletException {
        assignmentDAO = new AssignmentDAO();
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
                List<TaskAssignment> assignments = assignmentDAO.findByCompanyId(company.getId());
                request.setAttribute("assignments", assignments);
            }

            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) { request.setAttribute("flashMessage", flash[0]); request.setAttribute("flashType", flash[1]); }

            request.getRequestDispatcher("/WEB-INF/views/employer/assignments.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/employer/dashboard");
        }
    }
}
