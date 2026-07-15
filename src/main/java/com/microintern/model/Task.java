package com.microintern.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * Task model — Micro-internship task posting.
 * Maps to the 'tasks' table.
 */
public class Task {

    public enum Difficulty {
        BEGINNER, INTERMEDIATE, ADVANCED, EXPERT
    }

    public enum TaskType {
        REMOTE, ONSITE, HYBRID
    }

    public enum Visibility {
        PUBLIC, PRIVATE, DRAFT
    }

    public enum Status {
        DRAFT, OPEN, IN_PROGRESS, COMPLETED, CLOSED, CANCELLED
    }

    private long id;
    private long companyId;
    private Long categoryId;
    private String title;
    private String description;
    private String requirements;
    private String deliverables;
    private BigDecimal budget;
    private int durationDays;
    private Date deadline;
    private Difficulty difficulty;
    private int positions;
    private int filledPositions;
    private TaskType taskType;
    private Visibility visibility;
    private Status status;
    private String attachments;
    private int viewsCount;
    private int applicationsCount;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    // Transient — from joins
    private String companyName;
    private String companyLogo;
    private String categoryName;
    private String categorySlug;
    private String skills;        // comma-separated
    private boolean bookmarked;   // for current user

    public Task() {
        this.difficulty = Difficulty.INTERMEDIATE;
        this.taskType = TaskType.REMOTE;
        this.visibility = Visibility.PUBLIC;
        this.status = Status.DRAFT;
        this.durationDays = 7;
        this.positions = 1;
        this.filledPositions = 0;
        this.viewsCount = 0;
        this.applicationsCount = 0;
    }

    // ── Getters & Setters ──────────────────────────────────
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getCompanyId() { return companyId; }
    public void setCompanyId(long companyId) { this.companyId = companyId; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getRequirements() { return requirements; }
    public void setRequirements(String requirements) { this.requirements = requirements; }

    public String getDeliverables() { return deliverables; }
    public void setDeliverables(String deliverables) { this.deliverables = deliverables; }

    public BigDecimal getBudget() { return budget; }
    public void setBudget(BigDecimal budget) { this.budget = budget; }

    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }

    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    public Difficulty getDifficulty() { return difficulty; }
    public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }

    public int getPositions() { return positions; }
    public void setPositions(int positions) { this.positions = positions; }

    public int getFilledPositions() { return filledPositions; }
    public void setFilledPositions(int filledPositions) { this.filledPositions = filledPositions; }

    public TaskType getTaskType() { return taskType; }
    public void setTaskType(TaskType taskType) { this.taskType = taskType; }

    public Visibility getVisibility() { return visibility; }
    public void setVisibility(Visibility visibility) { this.visibility = visibility; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getAttachments() { return attachments; }
    public void setAttachments(String attachments) { this.attachments = attachments; }

    public int getViewsCount() { return viewsCount; }
    public void setViewsCount(int viewsCount) { this.viewsCount = viewsCount; }

    public int getApplicationsCount() { return applicationsCount; }
    public void setApplicationsCount(int applicationsCount) { this.applicationsCount = applicationsCount; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getCompanyLogo() { return companyLogo; }
    public void setCompanyLogo(String companyLogo) { this.companyLogo = companyLogo; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getCategorySlug() { return categorySlug; }
    public void setCategorySlug(String categorySlug) { this.categorySlug = categorySlug; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public boolean isBookmarked() { return bookmarked; }
    public void setBookmarked(boolean bookmarked) { this.bookmarked = bookmarked; }

    // ── Helper Methods ─────────────────────────────────────
    public String[] getSkillsArray() {
        return skills != null ? skills.split(",") : new String[0];
    }

    public int getRemainingPositions() {
        return Math.max(0, positions - filledPositions);
    }

    public boolean hasOpenPositions() {
        return getRemainingPositions() > 0;
    }

    public boolean isOpen() {
        return status == Status.OPEN && hasOpenPositions();
    }

    public boolean isDeadlinePassed() {
        if (deadline == null) return false;
        return deadline.before(new java.util.Date());
    }

    public String getDifficultyColor() {
        switch (difficulty) {
            case BEGINNER:     return "success";
            case INTERMEDIATE: return "primary";
            case ADVANCED:     return "warning";
            case EXPERT:       return "danger";
            default:           return "secondary";
        }
    }

    public String getStatusColor() {
        switch (status) {
            case OPEN:        return "success";
            case IN_PROGRESS: return "primary";
            case COMPLETED:   return "info";
            case DRAFT:       return "secondary";
            case CLOSED:      return "warning";
            case CANCELLED:   return "danger";
            default:          return "secondary";
        }
    }

    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', status=" + status + "}";
    }
}
