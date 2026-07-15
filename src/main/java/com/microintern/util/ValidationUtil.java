package com.microintern.util;

import java.util.regex.Pattern;

/**
 * Input validation and sanitization utility.
 * Prevents XSS, validates formats, and sanitizes user input.
 */
public class ValidationUtil {

    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern PHONE_PATTERN =
        Pattern.compile("^[+]?[0-9\\-\\s]{10,15}$");

    private static final Pattern URL_PATTERN =
        Pattern.compile("^https?://[\\w\\-]+(\\.[\\w\\-]+)+([\\w.,@?^=%&:/~+#-]*[\\w@?^=%&/~+#-])?$");

    private static final Pattern SAFE_TEXT_PATTERN =
        Pattern.compile("^[\\w\\s.,!?@#$%^&*()\\-+=:;'\"\\[\\]{}/\\\\|<>~`]+$");

    private ValidationUtil() {}

    /**
     * Sanitize text to prevent XSS attacks.
     * Escapes HTML special characters.
     */
    public static String sanitize(String input) {
        if (input == null) return null;

        return input
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#x27;")
            .replace("/", "&#x2F;");
    }

    /**
     * Strip HTML tags from input.
     */
    public static String stripHtml(String input) {
        if (input == null) return null;
        return input.replaceAll("<[^>]*>", "").trim();
    }

    /**
     * Validate email format.
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validate phone number format.
     */
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    /**
     * Validate URL format.
     */
    public static boolean isValidUrl(String url) {
        return url != null && URL_PATTERN.matcher(url.trim()).matches();
    }

    /**
     * Check if string is null or empty.
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Check if string is not null and not empty.
     */
    public static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }

    /**
     * Validate password strength.
     * At least 8 chars, 1 uppercase, 1 lowercase, 1 digit.
     */
    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) return false;
        boolean hasUpper = password.chars().anyMatch(Character::isUpperCase);
        boolean hasLower = password.chars().anyMatch(Character::isLowerCase);
        boolean hasDigit = password.chars().anyMatch(Character::isDigit);
        return hasUpper && hasLower && hasDigit;
    }

    /**
     * Validate minimum length.
     */
    public static boolean hasMinLength(String str, int min) {
        return str != null && str.trim().length() >= min;
    }

    /**
     * Validate maximum length.
     */
    public static boolean hasMaxLength(String str, int max) {
        return str == null || str.trim().length() <= max;
    }

    /**
     * Validate a positive number string.
     */
    public static boolean isPositiveNumber(String str) {
        if (str == null) return false;
        try {
            return Double.parseDouble(str) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validate that a string is a valid integer.
     */
    public static boolean isValidInteger(String str) {
        if (str == null) return false;
        try {
            Integer.parseInt(str.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Trim and clean input.
     */
    public static String clean(String input) {
        if (input == null) return null;
        return input.trim();
    }

    /**
     * Truncate string to max length.
     */
    public static String truncate(String str, int maxLength) {
        if (str == null) return null;
        return str.length() > maxLength ? str.substring(0, maxLength) : str;
    }

    /**
     * Validate file extension.
     */
    public static boolean isAllowedFileType(String filename, String[] allowedExtensions) {
        if (filename == null) return false;
        String lower = filename.toLowerCase();
        for (String ext : allowedExtensions) {
            if (lower.endsWith("." + ext.toLowerCase())) return true;
        }
        return false;
    }

    /**
     * Validate image file type.
     */
    public static boolean isImageFile(String filename) {
        return isAllowedFileType(filename, new String[]{"jpg", "jpeg", "png", "gif", "webp"});
    }

    /**
     * Validate document file type.
     */
    public static boolean isDocumentFile(String filename) {
        return isAllowedFileType(filename, new String[]{"pdf", "doc", "docx", "txt", "rtf"});
    }

    /**
     * Validate resume file type.
     */
    public static boolean isResumeFile(String filename) {
        return isAllowedFileType(filename, new String[]{"pdf", "doc", "docx"});
    }
}
