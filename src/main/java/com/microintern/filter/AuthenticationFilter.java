package com.microintern.filter;

import com.microintern.util.SessionUtil;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Authentication and Authorization Filter.
 * Protects dashboard pages based on user login status and role.
 * Implements session timeout and redirect for unauthorized access.
 */
@WebFilter(urlPatterns = {"/student/*", "/employer/*", "/admin/*", "/api/*"})
public class AuthenticationFilter implements Filter {

    // Public paths that don't require authentication
    private static final List<String> PUBLIC_PATHS = Arrays.asList(
        "/", "/index.jsp", "/login", "/register", "/forgot-password",
        "/reset-password", "/assets/", "/uploads/"
    );

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[AuthFilter] Initialized");
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        String path = request.getRequestURI().substring(request.getContextPath().length());

        // Allow public paths
        if (isPublicPath(path)) {
            chain.doFilter(request, response);
            return;
        }

        // Check if user is logged in
        if (!SessionUtil.isLoggedIn(request)) {
            SessionUtil.setFlashMessage(request, "Please log in to continue.", "warning");
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Role-based authorization
        String userRole = SessionUtil.getUserRole(request);

        if (path.startsWith("/student/") && !"STUDENT".equals(userRole)) {
            response.sendRedirect(request.getContextPath() + SessionUtil.getDashboardUrl(request));
            return;
        }

        if (path.startsWith("/employer/") && !"EMPLOYER".equals(userRole)) {
            response.sendRedirect(request.getContextPath() + SessionUtil.getDashboardUrl(request));
            return;
        }

        if (path.startsWith("/admin/") && !"ADMIN".equals(userRole)) {
            response.sendRedirect(request.getContextPath() + SessionUtil.getDashboardUrl(request));
            return;
        }

        // Set common request attributes for views
        request.setAttribute("currentUser", SessionUtil.getLoggedInUser(request));
        request.setAttribute("userRole", userRole);

        // Set cache control headers to prevent back-button access after logout
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        chain.doFilter(request, response);
    }

    private boolean isPublicPath(String path) {
        for (String pub : PUBLIC_PATHS) {
            if (path.equals(pub) || path.startsWith(pub)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void destroy() {
        System.out.println("[AuthFilter] Destroyed");
    }
}
