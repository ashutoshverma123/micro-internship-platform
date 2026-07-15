package com.microintern.model;

import java.sql.Timestamp;

/**
 * Bookmark model — Saved tasks.
 */
public class Bookmark {

    private long id;
    private long userId;
    private long taskId;
    private Timestamp createdAt;

    // Transient
    private String taskTitle;
    private String companyName;
    private String taskBudget;
    private String taskDeadline;
    private String taskStatus;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    public long getTaskId() { return taskId; }
    public void setTaskId(long taskId) { this.taskId = taskId; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getTaskTitle() { return taskTitle; }
    public void setTaskTitle(String taskTitle) { this.taskTitle = taskTitle; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getTaskBudget() { return taskBudget; }
    public void setTaskBudget(String taskBudget) { this.taskBudget = taskBudget; }

    public String getTaskDeadline() { return taskDeadline; }
    public void setTaskDeadline(String taskDeadline) { this.taskDeadline = taskDeadline; }

    public String getTaskStatus() { return taskStatus; }
    public void setTaskStatus(String taskStatus) { this.taskStatus = taskStatus; }
}
