package com.microintern.model;

import java.sql.Timestamp;

/**
 * Submission model — Work submissions by students.
 */
public class Submission {

    public enum Status {
        DRAFT, SUBMITTED, REVISION_REQUESTED, APPROVED, REJECTED
    }

    private long id;
    private long assignmentId;
    private long studentId;
    private String description;
    private String filePaths;
    private String links;
    private String documentation;
    private String notes;
    private String screenshots;
    private Status status;
    private String feedback;
    private int revisionCount;
    private Timestamp submittedAt;
    private Timestamp reviewedAt;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    // Transient
    private String taskTitle;
    private String companyName;
    private String studentName;

    public Submission() {
        this.status = Status.DRAFT;
        this.revisionCount = 0;
    }

    // Getters & Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getAssignmentId() { return assignmentId; }
    public void setAssignmentId(long assignmentId) { this.assignmentId = assignmentId; }

    public long getStudentId() { return studentId; }
    public void setStudentId(long studentId) { this.studentId = studentId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFilePaths() { return filePaths; }
    public void setFilePaths(String filePaths) { this.filePaths = filePaths; }

    public String getLinks() { return links; }
    public void setLinks(String links) { this.links = links; }

    public String getDocumentation() { return documentation; }
    public void setDocumentation(String documentation) { this.documentation = documentation; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getScreenshots() { return screenshots; }
    public void setScreenshots(String screenshots) { this.screenshots = screenshots; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    public int getRevisionCount() { return revisionCount; }
    public void setRevisionCount(int revisionCount) { this.revisionCount = revisionCount; }

    public Timestamp getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(Timestamp submittedAt) { this.submittedAt = submittedAt; }

    public Timestamp getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(Timestamp reviewedAt) { this.reviewedAt = reviewedAt; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    public String getTaskTitle() { return taskTitle; }
    public void setTaskTitle(String taskTitle) { this.taskTitle = taskTitle; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStatusColor() {
        switch (status) {
            case DRAFT:              return "secondary";
            case SUBMITTED:          return "primary";
            case REVISION_REQUESTED: return "warning";
            case APPROVED:           return "success";
            case REJECTED:           return "danger";
            default:                 return "secondary";
        }
    }
}
