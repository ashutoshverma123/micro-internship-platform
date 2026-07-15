package com.microintern.controller;

import com.microintern.dao.*;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "StudentApplicationsServlet", urlPatterns = {"/student/applications"})
public class StudentApplicationsServlet extends HttpServlet {

    private ApplicationDAO applicationDAO;
    private StudentDAO studentDAO;

    @Override
    public void init() throws ServletException {
        applicationDAO = new ApplicationDAO();
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            User user = SessionUtil.getLoggedInUser(request);
            if (user == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }

            Student student = studentDAO.findByUserId(user.getId());
            request.setAttribute("student", student);

            if (student != null) {
                int page = 1;
                try { page = Math.max(1, Integer.parseInt(request.getParameter("page"))); } catch (Exception ignored) {}

                List<Application> applications = applicationDAO.findByStudentId(student.getId(), page, 20);
                int total = applicationDAO.countByStudentId(student.getId());

                request.setAttribute("applications", applications);
                request.setAttribute("totalApplications", total);
                request.setAttribute("currentPage", page);
                request.setAttribute("totalPages", (int) Math.ceil((double) total / 20));
            }

            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) { request.setAttribute("flashMessage", flash[0]); request.setAttribute("flashType", flash[1]); }

            request.getRequestDispatcher("/WEB-INF/views/student/applications.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/student/dashboard");
        }
    }
}
