package com.microintern.controller;

import com.microintern.dao.*;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "StudentAssignmentsServlet", urlPatterns = {"/student/assignments"})
public class StudentAssignmentsServlet extends HttpServlet {

    private AssignmentDAO assignmentDAO;
    private StudentDAO studentDAO;

    @Override
    public void init() throws ServletException {
        assignmentDAO = new AssignmentDAO();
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
                List<TaskAssignment> assignments = assignmentDAO.findByStudentId(student.getId());
                request.setAttribute("assignments", assignments);
            }

            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) { request.setAttribute("flashMessage", flash[0]); request.setAttribute("flashType", flash[1]); }

            request.getRequestDispatcher("/WEB-INF/views/student/assignments.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/student/dashboard");
        }
    }
}
