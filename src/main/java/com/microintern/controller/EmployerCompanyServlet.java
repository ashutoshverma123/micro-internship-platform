package com.microintern.controller;

import com.microintern.dao.CompanyDAO;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;
import com.microintern.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "EmployerCompanyServlet", urlPatterns = {"/employer/company"})
public class EmployerCompanyServlet extends HttpServlet {

    private CompanyDAO companyDAO;

    @Override
    public void init() throws ServletException {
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

            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) { request.setAttribute("flashMessage", flash[0]); request.setAttribute("flashType", flash[1]); }

            request.getRequestDispatcher("/WEB-INF/views/employer/company-profile.jsp").forward(request, response);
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
            if (company == null) { response.sendRedirect(request.getContextPath() + "/employer/dashboard"); return; }

            company.setCompanyName(ValidationUtil.clean(request.getParameter("companyName")));
            company.setContactPersonName(ValidationUtil.clean(request.getParameter("contactPersonName")));
            company.setPhone(ValidationUtil.clean(request.getParameter("phone")));
            company.setWebsite(ValidationUtil.clean(request.getParameter("website")));
            company.setIndustry(ValidationUtil.clean(request.getParameter("industry")));
            company.setDescription(request.getParameter("description"));
            company.setLinkedinPage(ValidationUtil.clean(request.getParameter("linkedinPage")));
            company.setLocation(ValidationUtil.clean(request.getParameter("location")));

            String size = request.getParameter("companySize");
            if (size != null && !size.isEmpty()) {
                company.setCompanySize(size);
            }

            companyDAO.update(company);

            SessionUtil.setFlashMessage(request, "Company profile updated! ✨", "success");
            response.sendRedirect(request.getContextPath() + "/employer/company");
        } catch (Exception e) {
            e.printStackTrace();
            SessionUtil.setFlashMessage(request, "Failed to update. Please try again.", "danger");
            response.sendRedirect(request.getContextPath() + "/employer/company");
        }
    }
}
