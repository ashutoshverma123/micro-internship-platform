package com.microintern.controller;

import com.microintern.dao.StudentDAO;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;
import com.microintern.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "StudentProfileServlet", urlPatterns = {"/student/profile"})
public class StudentProfileServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() throws ServletException {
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

            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) { request.setAttribute("flashMessage", flash[0]); request.setAttribute("flashType", flash[1]); }

            request.getRequestDispatcher("/WEB-INF/views/student/profile.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/student/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            User user = SessionUtil.getLoggedInUser(request);
            if (user == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }

            Student student = studentDAO.findByUserId(user.getId());
            if (student == null) { response.sendRedirect(request.getContextPath() + "/student/dashboard"); return; }

            // Update fields
            student.setFirstName(ValidationUtil.clean(request.getParameter("firstName")));
            student.setLastName(ValidationUtil.clean(request.getParameter("lastName")));
            student.setPhone(ValidationUtil.clean(request.getParameter("phone")));
            student.setCollegeName(ValidationUtil.clean(request.getParameter("college")));
            student.setDegree(ValidationUtil.clean(request.getParameter("degree")));
            student.setBranch(ValidationUtil.clean(request.getParameter("branch")));
            student.setBio(ValidationUtil.clean(request.getParameter("bio")));
            student.setTechnicalSkills(ValidationUtil.clean(request.getParameter("technicalSkills")));
            student.setSoftSkills(ValidationUtil.clean(request.getParameter("softSkills")));
            student.setExperience(ValidationUtil.clean(request.getParameter("experience")));
            student.setProjects(ValidationUtil.clean(request.getParameter("projects")));
            student.setPortfolioUrl(ValidationUtil.clean(request.getParameter("portfolioUrl")));
            student.setGithubUrl(ValidationUtil.clean(request.getParameter("githubUrl")));
            student.setLinkedinUrl(ValidationUtil.clean(request.getParameter("linkedinUrl")));
            student.setLocation(ValidationUtil.clean(request.getParameter("location")));

            String gradYear = request.getParameter("graduationYear");
            if (gradYear != null && !gradYear.isEmpty()) {
                try { student.setGraduationYear(Integer.parseInt(gradYear)); } catch (NumberFormatException ignored) {}
            }

            String availability = request.getParameter("availability");
            if (availability != null && !availability.isEmpty()) {
                try { student.setAvailability(Student.Availability.valueOf(availability)); } catch (Exception ignored) {}
            }

            studentDAO.update(student);

            SessionUtil.setFlashMessage(request, "Profile updated successfully! ✨", "success");
            response.sendRedirect(request.getContextPath() + "/student/profile");

        } catch (Exception e) {
            e.printStackTrace();
            SessionUtil.setFlashMessage(request, "Failed to update profile. Please try again.", "danger");
            response.sendRedirect(request.getContextPath() + "/student/profile");
        }
    }
}
