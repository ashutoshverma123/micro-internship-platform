package com.microintern.model;

import java.util.List;

/**
 * Model for external/live job listings fetched from public APIs.
 * Not persisted in DB — used for display only.
 */
public class LiveJob {

    private String id;
    private String title;
    private String companyName;
    private String companyLogo;
    private String category;
    private String jobType;       // full_time, contract, internship, etc.
    private String url;           // External link to apply
    private String location;
    private String salary;
    private String description;
    private String publicationDate;
    private List<String> tags;
    private String source;        // e.g. "Remotive", "Adzuna"

    public LiveJob() {}

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getCompanyLogo() { return companyLogo; }
    public void setCompanyLogo(String companyLogo) { this.companyLogo = companyLogo; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPublicationDate() { return publicationDate; }
    public void setPublicationDate(String publicationDate) { this.publicationDate = publicationDate; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    /** Short description (first 200 chars) */
    public String getShortDescription() {
        if (description == null) return "";
        // Strip HTML tags
        String clean = description.replaceAll("<[^>]*>", "").replaceAll("&[^;]+;", " ").trim();
        return clean.length() > 200 ? clean.substring(0, 200) + "..." : clean;
    }

    /** Format job type nicely */
    public String getJobTypeLabel() {
        if (jobType == null) return "Other";
        switch (jobType.toLowerCase()) {
            case "full_time":  return "Full Time";
            case "part_time":  return "Part Time";
            case "contract":   return "Contract";
            case "internship": return "Internship";
            case "freelance":  return "Freelance";
            default: return jobType.replace("_", " ");
        }
    }

    /** Format relative time */
    public String getTimeAgo() {
        if (publicationDate == null) return "";
        try {
            java.time.LocalDate pub = java.time.LocalDate.parse(publicationDate.substring(0, 10));
            long days = java.time.temporal.ChronoUnit.DAYS.between(pub, java.time.LocalDate.now());
            if (days == 0) return "Today";
            if (days == 1) return "Yesterday";
            if (days < 7) return days + " days ago";
            if (days < 30) return (days / 7) + " weeks ago";
            return (days / 30) + " months ago";
        } catch (Exception e) {
            return "";
        }
    }
}
