package com.microintern.model;

import java.sql.Timestamp;

/**
 * Notification model — User notifications.
 */
public class Notification {

    private long id;
    private long userId;
    private String type;
    private String title;
    private String message;
    private String link;
    private boolean read;
    private Timestamp createdAt;

    public Notification() {
        this.read = false;
    }

    public Notification(long userId, String type, String title, String message, String link) {
        this();
        this.userId = userId;
        this.type = type;
        this.title = title;
        this.message = message;
        this.link = link;
    }

    // Getters & Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    // Helper
    public String getIcon() {
        switch (type != null ? type : "") {
            case "APPLICATION_SUBMITTED":  return "description";
            case "APPLICATION_ACCEPTED":   return "check_circle";
            case "APPLICATION_REJECTED":   return "cancel";
            case "TASK_ASSIGNED":          return "assignment";
            case "TASK_COMPLETED":         return "task_alt";
            case "SUBMISSION_APPROVED":    return "verified";
            case "CERTIFICATE_ISSUED":     return "workspace_premium";
            case "COMPANY_VERIFIED":       return "verified_user";
            case "ADMIN_ANNOUNCEMENT":     return "campaign";
            default:                        return "notifications";
        }
    }

    public String getIconColor() {
        switch (type != null ? type : "") {
            case "APPLICATION_ACCEPTED":
            case "SUBMISSION_APPROVED":
            case "COMPANY_VERIFIED":       return "success";
            case "APPLICATION_REJECTED":   return "danger";
            case "TASK_ASSIGNED":
            case "CERTIFICATE_ISSUED":     return "primary";
            case "ADMIN_ANNOUNCEMENT":     return "warning";
            default:                        return "info";
        }
    }

    public String getTimeAgo() {
        if (createdAt == null) return "";
        long diff = System.currentTimeMillis() - createdAt.getTime();
        long minutes = diff / (1000 * 60);
        long hours = diff / (1000 * 60 * 60);
        long days = diff / (1000 * 60 * 60 * 24);

        if (minutes < 1) return "Just now";
        if (minutes < 60) return minutes + "m ago";
        if (hours < 24) return hours + "h ago";
        if (days < 7) return days + "d ago";
        return createdAt.toString().substring(0, 10);
    }
}
