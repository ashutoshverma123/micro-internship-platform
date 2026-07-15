package com.microintern.model;

import java.sql.Timestamp;

/**
 * Student model — Extended profile for student users.
 * Maps to the 'students' table.
 */
public class Student {

    public enum Availability {
        AVAILABLE, BUSY, NOT_AVAILABLE
    }

    private long id;
    private long userId;
    private String firstName;
    private String lastName;
    private String phone;
    private String dateOfBirth;
    private String gender;
    private String collegeName;
    private String degree;
    private String branch;
    private int graduationYear;
    private String bio;
    private String technicalSkills;
    private String softSkills;
    private String experience;
    private String projects;
    private String portfolioUrl;
    private String githubUrl;
    private String linkedinUrl;
    private String resumePath;
    private String location;
    private Availability availability;
    private int profileCompletion;
    private double averageRating;
    private int totalRatings;
    private int tasksCompleted;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    // Transient fields (from joins)
    private String email;
    private String profileImage;
    private String status;

    public Student() {
        this.availability = Availability.AVAILABLE;
        this.profileCompletion = 0;
        this.averageRating = 0.0;
        this.totalRatings = 0;
        this.tasksCompleted = 0;
    }

    // ── Getters & Setters ──────────────────────────────────
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFullName() { return (firstName != null ? firstName : "") + " " + (lastName != null ? lastName : ""); }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCollegeName() { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public int getGraduationYear() { return graduationYear; }
    public void setGraduationYear(int graduationYear) { this.graduationYear = graduationYear; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getTechnicalSkills() { return technicalSkills; }
    public void setTechnicalSkills(String technicalSkills) { this.technicalSkills = technicalSkills; }

    public String getSoftSkills() { return softSkills; }
    public void setSoftSkills(String softSkills) { this.softSkills = softSkills; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getProjects() { return projects; }
    public void setProjects(String projects) { this.projects = projects; }

    public String getPortfolioUrl() { return portfolioUrl; }
    public void setPortfolioUrl(String portfolioUrl) { this.portfolioUrl = portfolioUrl; }

    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }

    public String getLinkedinUrl() { return linkedinUrl; }
    public void setLinkedinUrl(String linkedinUrl) { this.linkedinUrl = linkedinUrl; }

    public String getResumePath() { return resumePath; }
    public void setResumePath(String resumePath) { this.resumePath = resumePath; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Availability getAvailability() { return availability; }
    public void setAvailability(Availability availability) { this.availability = availability; }

    public int getProfileCompletion() { return profileCompletion; }
    public void setProfileCompletion(int profileCompletion) { this.profileCompletion = profileCompletion; }

    public double getAverageRating() { return averageRating; }
    public void setAverageRating(double averageRating) { this.averageRating = averageRating; }

    public int getTotalRatings() { return totalRatings; }
    public void setTotalRatings(int totalRatings) { this.totalRatings = totalRatings; }

    public int getTasksCompleted() { return tasksCompleted; }
    public void setTasksCompleted(int tasksCompleted) { this.tasksCompleted = tasksCompleted; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // ── Helper Methods ─────────────────────────────────────
    public String[] getTechnicalSkillsArray() {
        return technicalSkills != null ? technicalSkills.split(",") : new String[0];
    }

    public String[] getSoftSkillsArray() {
        return softSkills != null ? softSkills.split(",") : new String[0];
    }

    public String getInitials() {
        String f = firstName != null && !firstName.isEmpty() ? firstName.substring(0, 1) : "";
        String l = lastName != null && !lastName.isEmpty() ? lastName.substring(0, 1) : "";
        return (f + l).toUpperCase();
    }

    /**
     * Calculate profile completion percentage based on filled fields.
     */
    public int calculateProfileCompletion() {
        int total = 15;
        int filled = 0;

        if (firstName != null && !firstName.isEmpty()) filled++;
        if (lastName != null && !lastName.isEmpty()) filled++;
        if (phone != null && !phone.isEmpty()) filled++;
        if (collegeName != null && !collegeName.isEmpty()) filled++;
        if (degree != null && !degree.isEmpty()) filled++;
        if (branch != null && !branch.isEmpty()) filled++;
        if (graduationYear > 0) filled++;
        if (bio != null && !bio.isEmpty()) filled++;
        if (technicalSkills != null && !technicalSkills.isEmpty()) filled++;
        if (softSkills != null && !softSkills.isEmpty()) filled++;
        if (location != null && !location.isEmpty()) filled++;
        if (portfolioUrl != null && !portfolioUrl.isEmpty()) filled++;
        if (githubUrl != null && !githubUrl.isEmpty()) filled++;
        if (linkedinUrl != null && !linkedinUrl.isEmpty()) filled++;
        if (resumePath != null && !resumePath.isEmpty()) filled++;

        return (int) Math.round((double) filled / total * 100);
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + getFullName() + "', userId=" + userId + "}";
    }
}
