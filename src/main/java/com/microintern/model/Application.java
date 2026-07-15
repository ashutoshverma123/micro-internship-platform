package com.microintern.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Application model — Student application to a task.
 */
public class Application {

    public enum Status {
        PENDING, SHORTLISTED, SELECTED, REJECTED, WITHDRAWN, ASSIGNED
    }

    private long id;
    private long taskId;
    private long studentId;
    private String coverLetter;
    private String whySuitable;
    private String portfolioLinks;
    private String resumePath;
    private String availabilityNote;
    private String completionPlan;
    private Status status;
    private String employerNotes;
    private Timestamp appliedAt;
    private Timestamp updatedAt;

    // Transient — from joins
    private String taskTitle;
    private String companyName;
    private String studentName;
    private String studentEmail;
    private String studentCollege;
    private String studentSkills;
    private double studentRating;
    private String studentProfileImage;
    private BigDecimal taskBudget;
    private String taskStatus;
    private int durationDays;
    private String studentFirstName;
    private String studentLastName;

    public Application() {
        this.status = Status.PENDING;
    }

    // ── Getters & Setters ──────────────────────────────────
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getTaskId() { return taskId; }
    public void setTaskId(long taskId) { this.taskId = taskId; }

    public long getStudentId() { return studentId; }
    public void setStudentId(long studentId) { this.studentId = studentId; }

    public String getCoverLetter() { return coverLetter; }
    public void setCoverLetter(String coverLetter) { this.coverLetter = coverLetter; }

    public String getWhySuitable() { return whySuitable; }
    public void setWhySuitable(String whySuitable) { this.whySuitable = whySuitable; }

    public String getPortfolioLinks() { return portfolioLinks; }
    public void setPortfolioLinks(String portfolioLinks) { this.portfolioLinks = portfolioLinks; }

    public String getResumePath() { return resumePath; }
    public void setResumePath(String resumePath) { this.resumePath = resumePath; }

    public String getAvailabilityNote() { return availabilityNote; }
    public void setAvailabilityNote(String availabilityNote) { this.availabilityNote = availabilityNote; }

    public String getCompletionPlan() { return completionPlan; }
    public void setCompletionPlan(String completionPlan) { this.completionPlan = completionPlan; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getEmployerNotes() { return employerNotes; }
    public void setEmployerNotes(String employerNotes) { this.employerNotes = employerNotes; }

    public Timestamp getAppliedAt() { return appliedAt; }
    public void setAppliedAt(Timestamp appliedAt) { this.appliedAt = appliedAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    public String getTaskTitle() { return taskTitle; }
    public void setTaskTitle(String taskTitle) { this.taskTitle = taskTitle; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }

    public String getStudentCollege() { return studentCollege; }
    public void setStudentCollege(String studentCollege) { this.studentCollege = studentCollege; }

    public String getStudentSkills() { return studentSkills; }
    public void setStudentSkills(String studentSkills) { this.studentSkills = studentSkills; }

    public double getStudentRating() { return studentRating; }
    public void setStudentRating(double studentRating) { this.studentRating = studentRating; }

    public String getStudentProfileImage() { return studentProfileImage; }
    public void setStudentProfileImage(String studentProfileImage) { this.studentProfileImage = studentProfileImage; }

    public BigDecimal getTaskBudget() { return taskBudget; }
    public void setTaskBudget(BigDecimal taskBudget) { this.taskBudget = taskBudget; }

    public String getTaskStatus() { return taskStatus; }
    public void setTaskStatus(String taskStatus) { this.taskStatus = taskStatus; }

    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }

    public String getStudentFirstName() { return studentFirstName; }
    public void setStudentFirstName(String studentFirstName) { this.studentFirstName = studentFirstName; }

    public String getStudentLastName() { return studentLastName; }
    public void setStudentLastName(String studentLastName) { this.studentLastName = studentLastName; }

    // ── Helper Methods ─────────────────────────────────────
    public String getStatusColor() {
        switch (status) {
            case PENDING:     return "warning";
            case SHORTLISTED: return "info";
            case SELECTED:    return "success";
            case REJECTED:    return "danger";
            case WITHDRAWN:   return "secondary";
            case ASSIGNED:    return "primary";
            default:          return "secondary";
        }
    }

    public String getStatusLabel() {
        switch (status) {
            case PENDING:     return "Pending Review";
            case SHORTLISTED: return "Shortlisted";
            case SELECTED:    return "Selected";
            case REJECTED:    return "Not Selected";
            case WITHDRAWN:   return "Withdrawn";
            case ASSIGNED:    return "Assigned";
            default:          return status.name();
        }
    }
}
