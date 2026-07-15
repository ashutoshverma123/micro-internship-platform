package com.microintern.controller.auth;

import com.microintern.dao.UserDAO;
import com.microintern.model.User;
import com.microintern.util.PasswordUtil;
import com.microintern.util.SessionUtil;
import com.microintern.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Login Servlet — Handles user authentication.
 * Supports form-based login, remember-me cookies, and role-based redirect.
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // If already logged in, redirect to dashboard
        if (SessionUtil.isLoggedIn(request)) {
            response.sendRedirect(request.getContextPath() + SessionUtil.getDashboardUrl(request));
            return;
        }

        request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = ValidationUtil.clean(request.getParameter("email"));
        String password = request.getParameter("password");
        String rememberMe = request.getParameter("rememberMe");

        // Validation
        if (ValidationUtil.isEmpty(email) || ValidationUtil.isEmpty(password)) {
            request.setAttribute("error", "Email and password are required.");
            request.setAttribute("email", email);
            request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
            return;
        }

        try {
            // Find user by email
            User user = userDAO.findByEmail(email);

            if (user == null) {
                request.setAttribute("error", "Invalid email or password.");
                request.setAttribute("email", email);
                request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
                return;
            }

            // Verify password
            if (!PasswordUtil.verifyPassword(password, user.getPasswordHash())) {
                request.setAttribute("error", "Invalid email or password.");
                request.setAttribute("email", email);
                request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
                return;
            }

            // Check if account is active
            if (!user.isActive()) {
                request.setAttribute("error", "Your account has been suspended. Please contact support.");
                request.setAttribute("email", email);
                request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
                return;
            }

            // Successful login — create session
            SessionUtil.setLoggedInUser(request, user);

            // Update last login timestamp
            userDAO.updateLastLogin(user.getId());

            // Handle remember-me
            if ("on".equals(rememberMe) || "true".equals(rememberMe)) {
                String token = PasswordUtil.generateToken();
                Cookie cookie = new Cookie("rememberToken", token);
                cookie.setMaxAge(30 * 24 * 60 * 60); // 30 days
                cookie.setHttpOnly(true);
                cookie.setPath(request.getContextPath() + "/");
                response.addCookie(cookie);
            }

            // Set session timeout (30 minutes)
            request.getSession().setMaxInactiveInterval(30 * 60);

            // Flash success message
            SessionUtil.setFlashMessage(request, "Welcome back, " + user.getDisplayName() + "!", "success");

            // Redirect based on role
            String redirectUrl = SessionUtil.getDashboardUrl(request);
            response.sendRedirect(request.getContextPath() + redirectUrl);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred. Please try again.");
            request.setAttribute("email", email);
            request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
        }
    }
}
