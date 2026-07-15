package com.microintern.controller.auth;

import com.microintern.dao.UserDAO;
import com.microintern.model.User;
import com.microintern.util.PasswordUtil;
import com.microintern.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Timestamp;

/**
 * Forgot Password Servlet — Handles password reset flow.
 * In production, this would send emails. For demo, it shows the token.
 */
@WebServlet(name = "ForgotPasswordServlet", urlPatterns = {"/forgot-password", "/reset-password"})
public class ForgotPasswordServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if ("/reset-password".equals(path)) {
            String token = request.getParameter("token");
            if (token == null || token.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/forgot-password");
                return;
            }
            request.setAttribute("token", token);
            request.getRequestDispatcher("/WEB-INF/views/auth/reset-password.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/WEB-INF/views/auth/forgot-password.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if ("/reset-password".equals(path)) {
            handlePasswordReset(request, response);
        } else {
            handleForgotPassword(request, response);
        }
    }

    private void handleForgotPassword(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = ValidationUtil.clean(request.getParameter("email"));

        if (ValidationUtil.isEmpty(email) || !ValidationUtil.isValidEmail(email)) {
            request.setAttribute("error", "Please enter a valid email address.");
            request.getRequestDispatcher("/WEB-INF/views/auth/forgot-password.jsp").forward(request, response);
            return;
        }

        try {
            User user = userDAO.findByEmail(email);

            if (user != null) {
                // Generate reset token
                String token = PasswordUtil.generateToken();
                Timestamp expiresAt = new Timestamp(System.currentTimeMillis() + 60 * 60 * 1000); // 1 hour
                userDAO.createResetToken(user.getId(), token, expiresAt);

                // In production: send email with reset link
                // For demo: log the token
                String resetUrl = request.getContextPath() + "/reset-password?token=" + token;
                System.out.println("[ForgotPassword] Reset link for " + email + ": " + resetUrl);

                request.setAttribute("resetUrl", resetUrl); // Show in UI for demo
            }

            // Always show success (don't reveal whether email exists)
            request.setAttribute("success", true);
            request.setAttribute("email", email);
            request.getRequestDispatcher("/WEB-INF/views/auth/forgot-password.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred. Please try again.");
            request.getRequestDispatcher("/WEB-INF/views/auth/forgot-password.jsp").forward(request, response);
        }
    }

    private void handlePasswordReset(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String token = request.getParameter("token");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (ValidationUtil.isEmpty(token)) {
            response.sendRedirect(request.getContextPath() + "/forgot-password");
            return;
        }

        if (ValidationUtil.isEmpty(password) || password.length() < 8) {
            request.setAttribute("error", "Password must be at least 8 characters.");
            request.setAttribute("token", token);
            request.getRequestDispatcher("/WEB-INF/views/auth/reset-password.jsp").forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match.");
            request.setAttribute("token", token);
            request.getRequestDispatcher("/WEB-INF/views/auth/reset-password.jsp").forward(request, response);
            return;
        }

        try {
            User user = userDAO.findByResetToken(token);

            if (user == null) {
                request.setAttribute("error", "Invalid or expired reset link. Please request a new one.");
                request.setAttribute("token", token);
                request.getRequestDispatcher("/WEB-INF/views/auth/reset-password.jsp").forward(request, response);
                return;
            }

            // Update password
            String newHash = PasswordUtil.hashPassword(password);
            userDAO.updatePassword(user.getId(), newHash);

            // Mark token as used
            userDAO.markTokenUsed(token);

            request.setAttribute("success", true);
            request.getRequestDispatcher("/WEB-INF/views/auth/reset-password.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred. Please try again.");
            request.setAttribute("token", token);
            request.getRequestDispatcher("/WEB-INF/views/auth/reset-password.jsp").forward(request, response);
        }
    }
}
