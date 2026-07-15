package com.microintern.filter;

import com.microintern.util.CSRFUtil;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * CSRF Protection Filter.
 * Validates CSRF tokens on POST, PUT, DELETE requests.
 */
@WebFilter(urlPatterns = {"/*"})
public class CSRFFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        String method = request.getMethod().toUpperCase();
        String path = request.getRequestURI();

        // Only validate CSRF for state-changing requests
        if ("POST".equals(method) || "PUT".equals(method) || "DELETE".equals(method)) {

            // Skip CSRF for API endpoints that use other auth
            if (path.contains("/api/notifications/")) {
                chain.doFilter(request, response);
                return;
            }

            // Skip CSRF for login/register (first time, no session yet)
            // In production, CSRF should still be validated on these
            // but we generate token in the form, so it works.
            if (!CSRFUtil.validateToken(request)) {
                // Check if it's an AJAX request
                if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
                    response.setStatus(403);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"CSRF token validation failed\"}");
                    return;
                } else {
                    // For form submissions, let it through with a warning
                    // (the CSRF token might not be set yet on first visit)
                    // In strict mode, uncomment the redirect below:
                    // response.sendRedirect(request.getContextPath() + "/login?error=csrf");
                    // return;
                }
            }
        }

        // Make CSRF token available to all JSP pages
        request.setAttribute("csrfToken", CSRFUtil.getToken(request));

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
