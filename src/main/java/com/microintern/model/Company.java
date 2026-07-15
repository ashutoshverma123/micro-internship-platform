package com.microintern.model;

import java.sql.Timestamp;

/**
 * Company model — Employer/startup profile.
 * Maps to the 'companies' table.
 */
public class Company {

    public enum VerificationStatus {
        PENDING, VERIFIED, REJECTED, UNVERIFIED
    }

    public enum CompanySize {
        SIZE_1_10("1-10"),
        SIZE_11_50("11-50"),
        SIZE_51_200("51-200"),
        SIZE_201_500("201-500"),
        SIZE_500_PLUS("500+");

        private final String label;
        CompanySize(String label) { this.label = label; }
        public String getLabel() { return label; }

        public static CompanySize fromLabel(String label) {
            for (CompanySize s : values()) {
                if (s.label.equals(label)) return s;
            }
            return null;
        }
    }

    private long id;
    private long userId;
    private String companyName;
    private String contactPersonName;
    private String phone;
    private String website;
    private String industry;
    private String companySize;
    private String description;
    private String linkedinPage;
    private String logoPath;
    private String verificationDocPath;
    private VerificationStatus verificationStatus;
    private String verificationNotes;
    private Timestamp verifiedAt;
    private Long verifiedBy;
    private String location;
    private double averageRatingGiven;
    private int tasksPosted;
    private int tasksCompleted;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    // Transient fields
    private String email;
    private String status;

    public Company() {
        this.verificationStatus = VerificationStatus.UNVERIFIED;
        this.averageRatingGiven = 0.0;
        this.tasksPosted = 0;
        this.tasksCompleted = 0;
    }

    // ── Getters & Setters ──────────────────────────────────
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getContactPersonName() { return contactPersonName; }
    public void setContactPersonName(String contactPersonName) { this.contactPersonName = contactPersonName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getCompanySize() { return companySize; }
    public void setCompanySize(String companySize) { this.companySize = companySize; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLinkedinPage() { return linkedinPage; }
    public void setLinkedinPage(String linkedinPage) { this.linkedinPage = linkedinPage; }

    public String getLogoPath() { return logoPath; }
    public void setLogoPath(String logoPath) { this.logoPath = logoPath; }

    public String getVerificationDocPath() { return verificationDocPath; }
    public void setVerificationDocPath(String verificationDocPath) { this.verificationDocPath = verificationDocPath; }

    public VerificationStatus getVerificationStatus() { return verificationStatus; }
    public void setVerificationStatus(VerificationStatus verificationStatus) { this.verificationStatus = verificationStatus; }

    public String getVerificationNotes() { return verificationNotes; }
    public void setVerificationNotes(String verificationNotes) { this.verificationNotes = verificationNotes; }

    public Timestamp getVerifiedAt() { return verifiedAt; }
    public void setVerifiedAt(Timestamp verifiedAt) { this.verifiedAt = verifiedAt; }

    public Long getVerifiedBy() { return verifiedBy; }
    public void setVerifiedBy(Long verifiedBy) { this.verifiedBy = verifiedBy; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getAverageRatingGiven() { return averageRatingGiven; }
    public void setAverageRatingGiven(double averageRatingGiven) { this.averageRatingGiven = averageRatingGiven; }

    public int getTasksPosted() { return tasksPosted; }
    public void setTasksPosted(int tasksPosted) { this.tasksPosted = tasksPosted; }

    public int getTasksCompleted() { return tasksCompleted; }
    public void setTasksCompleted(int tasksCompleted) { this.tasksCompleted = tasksCompleted; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // ── Helper Methods ─────────────────────────────────────
    public boolean isVerified() {
        return verificationStatus == VerificationStatus.VERIFIED;
    }

    public boolean canPostTasks() {
        return isVerified();
    }

    public String getInitials() {
        if (companyName == null || companyName.isEmpty()) return "?";
        String[] words = companyName.split("\\s+");
        if (words.length >= 2) {
            return (words[0].substring(0, 1) + words[1].substring(0, 1)).toUpperCase();
        }
        return companyName.substring(0, Math.min(2, companyName.length())).toUpperCase();
    }

    @Override
    public String toString() {
        return "Company{id=" + id + ", name='" + companyName + "', verification=" + verificationStatus + "}";
    }
}
