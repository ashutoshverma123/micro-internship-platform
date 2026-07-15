package com.microintern.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * TaskAssignment model — Assigned student to task pair.
 */
public class TaskAssignment {

    public enum Status {
        ASSIGNED, IN_PROGRESS, SUBMITTED, REVISION_REQUESTED, COMPLETED, CANCELLED
    }

    private long id;
    private long taskId;
    private long studentId;
    private long applicationId;
    private Status status;
    private java.sql.Date startDate;
    private java.sql.Date dueDate;
    private java.sql.Date completedDate;
    private String employerNotes;
    private int progress;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    // Transient — from joins
    private String taskTitle;
    private String companyName;
    private String studentName;
    private BigDecimal taskBudget;
    private String taskDescription;
    private String studentEmail;
    private String studentFirstName;
    private String studentLastName;

    public TaskAssignment() {
        this.status = Status.ASSIGNED;
        this.progress = 0;
    }

    // Getters & Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getTaskId() { return taskId; }
    public void setTaskId(long taskId) { this.taskId = taskId; }

    public long getStudentId() { return studentId; }
    public void setStudentId(long studentId) { this.studentId = studentId; }

    public long getApplicationId() { return applicationId; }
    public void setApplicationId(long applicationId) { this.applicationId = applicationId; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public java.sql.Date getStartDate() { return startDate; }
    public void setStartDate(java.sql.Date startDate) { this.startDate = startDate; }

    public java.sql.Date getDueDate() { return dueDate; }
    public void setDueDate(java.sql.Date dueDate) { this.dueDate = dueDate; }

    public java.sql.Date getCompletedDate() { return completedDate; }
    public void setCompletedDate(java.sql.Date completedDate) { this.completedDate = completedDate; }

    public String getEmployerNotes() { return employerNotes; }
    public void setEmployerNotes(String employerNotes) { this.employerNotes = employerNotes; }

    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }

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

    public BigDecimal getTaskBudget() { return taskBudget; }
    public void setTaskBudget(BigDecimal taskBudget) { this.taskBudget = taskBudget; }

    public String getTaskDescription() { return taskDescription; }
    public void setTaskDescription(String taskDescription) { this.taskDescription = taskDescription; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }

    public String getStudentFirstName() { return studentFirstName; }
    public void setStudentFirstName(String studentFirstName) { this.studentFirstName = studentFirstName; }

    public String getStudentLastName() { return studentLastName; }
    public void setStudentLastName(String studentLastName) { this.studentLastName = studentLastName; }

    public String getStatusColor() {
        switch (status) {
            case ASSIGNED:           return "primary";
            case IN_PROGRESS:        return "info";
            case SUBMITTED:          return "warning";
            case REVISION_REQUESTED: return "danger";
            case COMPLETED:          return "success";
            case CANCELLED:          return "secondary";
            default:                 return "secondary";
        }
    }
}
