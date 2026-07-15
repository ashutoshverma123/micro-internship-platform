package com.microintern.util;

import com.microintern.model.User;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Session management utility.
 * Handles user session data, login state, and role checks.
 */
public class SessionUtil {

    private static final String USER_SESSION_KEY = "loggedInUser";
    private static final String USER_ID_KEY = "userId";
    private static final String USER_ROLE_KEY = "userRole";
    private static final String USER_EMAIL_KEY = "userEmail";
    private static final String FLASH_MESSAGE_KEY = "flashMessage";
    private static final String FLASH_TYPE_KEY = "flashType";

    private SessionUtil() {}

    /**
     * Set the logged-in user in session.
     */
    public static void setLoggedInUser(HttpServletRequest request, User user) {
        HttpSession session = request.getSession(true);
        session.setAttribute(USER_SESSION_KEY, user);
        session.setAttribute(USER_ID_KEY, user.getId());
        session.setAttribute(USER_ROLE_KEY, user.getRole().name());
        session.setAttribute(USER_EMAIL_KEY, user.getEmail());
    }

    /**
     * Get the logged-in user from session.
     */
    public static User getLoggedInUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;
        return (User) session.getAttribute(USER_SESSION_KEY);
    }

    /**
     * Get the logged-in user's ID.
     */
    public static Long getUserId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;
        Object id = session.getAttribute(USER_ID_KEY);
        return id != null ? (Long) id : null;
    }

    /**
     * Get the logged-in user's role.
     */
    public static String getUserRole(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;
        return (String) session.getAttribute(USER_ROLE_KEY);
    }

    /**
     * Check if user is logged in.
     */
    public static boolean isLoggedIn(HttpServletRequest request) {
        return getLoggedInUser(request) != null;
    }

    /**
     * Check if user has a specific role.
     */
    public static boolean hasRole(HttpServletRequest request, String role) {
        String userRole = getUserRole(request);
        return role != null && role.equals(userRole);
    }

    /**
     * Check if user is admin.
     */
    public static boolean isAdmin(HttpServletRequest request) {
        return hasRole(request, "ADMIN");
    }

    /**
     * Check if user is student.
     */
    public static boolean isStudent(HttpServletRequest request) {
        return hasRole(request, "STUDENT");
    }

    /**
     * Check if user is employer.
     */
    public static boolean isEmployer(HttpServletRequest request) {
        return hasRole(request, "EMPLOYER");
    }

    /**
     * Invalidate the session (logout).
     */
    public static void invalidateSession(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
    }

    /**
     * Set a flash message (shown once on next page load).
     */
    public static void setFlashMessage(HttpServletRequest request, String message, String type) {
        HttpSession session = request.getSession(true);
        session.setAttribute(FLASH_MESSAGE_KEY, message);
        session.setAttribute(FLASH_TYPE_KEY, type); // success, danger, warning, info
    }

    /**
     * Get and consume the flash message.
     */
    public static String[] getFlashMessage(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;

        String message = (String) session.getAttribute(FLASH_MESSAGE_KEY);
        String type = (String) session.getAttribute(FLASH_TYPE_KEY);

        if (message != null) {
            session.removeAttribute(FLASH_MESSAGE_KEY);
            session.removeAttribute(FLASH_TYPE_KEY);
            return new String[]{message, type != null ? type : "info"};
        }

        return null;
    }

    /**
     * Get the dashboard URL based on user role.
     */
    public static String getDashboardUrl(HttpServletRequest request) {
        String role = getUserRole(request);
        if (role == null) return "/login";

        switch (role) {
            case "STUDENT":  return "/student/dashboard";
            case "EMPLOYER": return "/employer/dashboard";
            case "ADMIN":    return "/admin/dashboard";
            default:         return "/login";
        }
    }
}
