package com.microintern.controller.auth;

import com.microintern.dao.CompanyDAO;
import com.microintern.dao.StudentDAO;
import com.microintern.dao.UserDAO;
import com.microintern.model.Company;
import com.microintern.model.Student;
import com.microintern.model.User;
import com.microintern.util.PasswordUtil;
import com.microintern.util.SessionUtil;
import com.microintern.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Registration Servlet — Handles student and employer registration.
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    private UserDAO userDAO;
    private StudentDAO studentDAO;
    private CompanyDAO companyDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
        studentDAO = new StudentDAO();
        companyDAO = new CompanyDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (SessionUtil.isLoggedIn(request)) {
            response.sendRedirect(request.getContextPath() + SessionUtil.getDashboardUrl(request));
            return;
        }

        String role = request.getParameter("role");
        if ("employer".equalsIgnoreCase(role)) {
            request.getRequestDispatcher("/WEB-INF/views/auth/register-employer.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/WEB-INF/views/auth/register-student.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String role = request.getParameter("role");

        if ("EMPLOYER".equalsIgnoreCase(role)) {
            handleEmployerRegistration(request, response);
        } else {
            handleStudentRegistration(request, response);
        }
    }

    private void handleStudentRegistration(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String firstName = ValidationUtil.clean(request.getParameter("firstName"));
        String lastName = ValidationUtil.clean(request.getParameter("lastName"));
        String email = ValidationUtil.clean(request.getParameter("email"));
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String phone = ValidationUtil.clean(request.getParameter("phone"));
        String college = ValidationUtil.clean(request.getParameter("college"));

        // Validation
        StringBuilder errors = new StringBuilder();

        if (ValidationUtil.isEmpty(firstName)) errors.append("First name is required. ");
        if (ValidationUtil.isEmpty(lastName)) errors.append("Last name is required. ");
        if (ValidationUtil.isEmpty(email)) errors.append("Email is required. ");
        else if (!ValidationUtil.isValidEmail(email)) errors.append("Invalid email format. ");
        if (ValidationUtil.isEmpty(password)) errors.append("Password is required. ");
        else if (password.length() < 8) errors.append("Password must be at least 8 characters. ");
        if (!password.equals(confirmPassword)) errors.append("Passwords do not match. ");

        if (errors.length() > 0) {
            request.setAttribute("error", errors.toString().trim());
            setStudentFormData(request, firstName, lastName, email, phone, college);
            request.getRequestDispatcher("/WEB-INF/views/auth/register-student.jsp").forward(request, response);
            return;
        }

        try {
            // Check if email already exists
            if (userDAO.emailExists(email)) {
                request.setAttribute("error", "An account with this email already exists.");
                setStudentFormData(request, firstName, lastName, email, phone, college);
                request.getRequestDispatcher("/WEB-INF/views/auth/register-student.jsp").forward(request, response);
                return;
            }

            // Create user
            User user = new User(email, PasswordUtil.hashPassword(password), User.Role.STUDENT);
            long userId = userDAO.create(user);

            if (userId <= 0) {
                request.setAttribute("error", "Registration failed. Please try again.");
                request.getRequestDispatcher("/WEB-INF/views/auth/register-student.jsp").forward(request, response);
                return;
            }

            // Create student profile
            Student student = new Student();
            student.setUserId(userId);
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setPhone(phone);
            student.setCollegeName(college);
            studentDAO.create(student);

            // Auto-login after registration
            user.setId(userId);
            SessionUtil.setLoggedInUser(request, user);
            request.getSession().setMaxInactiveInterval(30 * 60);

            SessionUtil.setFlashMessage(request, "Welcome to MicroIntern, " + firstName + "! Complete your profile to get started.", "success");
            response.sendRedirect(request.getContextPath() + "/student/dashboard");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred during registration. Please try again.");
            setStudentFormData(request, firstName, lastName, email, phone, college);
            request.getRequestDispatcher("/WEB-INF/views/auth/register-student.jsp").forward(request, response);
        }
    }

    private void handleEmployerRegistration(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String contactName = ValidationUtil.clean(request.getParameter("contactName"));
        String email = ValidationUtil.clean(request.getParameter("email"));
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String phone = ValidationUtil.clean(request.getParameter("phone"));
        String companyName = ValidationUtil.clean(request.getParameter("companyName"));
        String industry = ValidationUtil.clean(request.getParameter("industry"));
        String companySize = ValidationUtil.clean(request.getParameter("companySize"));
        String website = ValidationUtil.clean(request.getParameter("website"));
        String description = ValidationUtil.clean(request.getParameter("description"));

        // Validation
        StringBuilder errors = new StringBuilder();

        if (ValidationUtil.isEmpty(contactName)) errors.append("Contact person name is required. ");
        if (ValidationUtil.isEmpty(companyName)) errors.append("Company name is required. ");
        if (ValidationUtil.isEmpty(email)) errors.append("Email is required. ");
        else if (!ValidationUtil.isValidEmail(email)) errors.append("Invalid email format. ");
        if (ValidationUtil.isEmpty(password)) errors.append("Password is required. ");
        else if (password.length() < 8) errors.append("Password must be at least 8 characters. ");
        if (!password.equals(confirmPassword)) errors.append("Passwords do not match. ");

        if (errors.length() > 0) {
            request.setAttribute("error", errors.toString().trim());
            setEmployerFormData(request, contactName, email, phone, companyName, industry, companySize, website, description);
            request.getRequestDispatcher("/WEB-INF/views/auth/register-employer.jsp").forward(request, response);
            return;
        }

        try {
            if (userDAO.emailExists(email)) {
                request.setAttribute("error", "An account with this email already exists.");
                setEmployerFormData(request, contactName, email, phone, companyName, industry, companySize, website, description);
                request.getRequestDispatcher("/WEB-INF/views/auth/register-employer.jsp").forward(request, response);
                return;
            }

            // Create user
            User user = new User(email, PasswordUtil.hashPassword(password), User.Role.EMPLOYER);
            long userId = userDAO.create(user);

            if (userId <= 0) {
                request.setAttribute("error", "Registration failed. Please try again.");
                request.getRequestDispatcher("/WEB-INF/views/auth/register-employer.jsp").forward(request, response);
                return;
            }

            // Create company profile
            Company company = new Company();
            company.setUserId(userId);
            company.setCompanyName(companyName);
            company.setContactPersonName(contactName);
            company.setPhone(phone);
            company.setWebsite(website);
            company.setIndustry(industry);
            company.setCompanySize(companySize);
            company.setDescription(description);
            companyDAO.create(company);

            // Auto-login
            user.setId(userId);
            SessionUtil.setLoggedInUser(request, user);
            request.getSession().setMaxInactiveInterval(30 * 60);

            SessionUtil.setFlashMessage(request, "Welcome to MicroIntern! Your company is pending verification. You can post tasks once verified.", "success");
            response.sendRedirect(request.getContextPath() + "/employer/dashboard");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred during registration. Please try again.");
            setEmployerFormData(request, contactName, email, phone, companyName, industry, companySize, website, description);
            request.getRequestDispatcher("/WEB-INF/views/auth/register-employer.jsp").forward(request, response);
        }
    }

    private void setStudentFormData(HttpServletRequest request, String... values) {
        String[] keys = {"firstName", "lastName", "email", "phone", "college"};
        for (int i = 0; i < keys.length && i < values.length; i++) {
            request.setAttribute(keys[i], values[i]);
        }
    }

    private void setEmployerFormData(HttpServletRequest request, String... values) {
        String[] keys = {"contactName", "email", "phone", "companyName", "industry", "companySize", "website", "description"};
        for (int i = 0; i < keys.length && i < values.length; i++) {
            request.setAttribute(keys[i], values[i]);
        }
    }
}
