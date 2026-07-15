package com.microintern.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * CSRF Protection Utility.
 * Generates and validates CSRF tokens per session.
 */
public class CSRFUtil {

    private static final String CSRF_TOKEN_SESSION_KEY = "csrfToken";

    private CSRFUtil() {}

    /**
     * Get or generate a CSRF token for the current session.
     */
    public static String getToken(HttpServletRequest request) {
        HttpSession session = request.getSession(true);
        String token = (String) session.getAttribute(CSRF_TOKEN_SESSION_KEY);

        if (token == null) {
            token = generateToken();
            session.setAttribute(CSRF_TOKEN_SESSION_KEY, token);
        }

        return token;
    }

    /**
     * Validate the CSRF token from the request against the session.
     */
    public static boolean validateToken(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return false;

        String sessionToken = (String) session.getAttribute(CSRF_TOKEN_SESSION_KEY);
        String requestToken = request.getParameter("_csrf");

        // Also check header (for AJAX requests)
        if (requestToken == null) {
            requestToken = request.getHeader("X-CSRF-Token");
        }

        if (sessionToken == null || requestToken == null) return false;

        return sessionToken.equals(requestToken);
    }

    /**
     * Generate a new CSRF token.
     */
    private static String generateToken() {
        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[32];
        random.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    /**
     * Regenerate the CSRF token (call after login to prevent session fixation).
     */
    public static String regenerateToken(HttpServletRequest request) {
        HttpSession session = request.getSession(true);
        String token = generateToken();
        session.setAttribute(CSRF_TOKEN_SESSION_KEY, token);
        return token;
    }

    /**
     * Get an HTML hidden input field with the CSRF token.
     */
    public static String getHiddenInput(HttpServletRequest request) {
        return "<input type=\"hidden\" name=\"_csrf\" value=\"" + getToken(request) + "\">";
    }
}
