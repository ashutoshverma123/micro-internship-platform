package com.microintern.model;

import java.sql.Timestamp;

/**
 * User model — Core authentication entity.
 * Maps to the 'users' table in the database.
 */
public class User {

    public enum Role {
        STUDENT, EMPLOYER, ADMIN
    }

    public enum Status {
        ACTIVE, SUSPENDED, DEACTIVATED
    }

    private long id;
    private String email;
    private String passwordHash;
    private Role role;
    private Status status;
    private boolean emailVerified;
    private String profileImage;
    private Timestamp lastLogin;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    // ── Constructors ───────────────────────────────────────
    public User() {
        this.status = Status.ACTIVE;
        this.emailVerified = false;
    }

    public User(String email, String passwordHash, Role role) {
        this();
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    // ── Getters & Setters ──────────────────────────────────
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public boolean isEmailVerified() { return emailVerified; }
    public void setEmailVerified(boolean emailVerified) { this.emailVerified = emailVerified; }

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public Timestamp getLastLogin() { return lastLogin; }
    public void setLastLogin(Timestamp lastLogin) { this.lastLogin = lastLogin; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    // ── Helper Methods ─────────────────────────────────────
    public boolean isActive() { return this.status == Status.ACTIVE; }
    public boolean isAdmin() { return this.role == Role.ADMIN; }
    public boolean isStudent() { return this.role == Role.STUDENT; }
    public boolean isEmployer() { return this.role == Role.EMPLOYER; }

    public String getDisplayName() {
        if (email != null && email.contains("@")) {
            return email.substring(0, email.indexOf("@"));
        }
        return email;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", email='" + email + "', role=" + role + ", status=" + status + "}";
    }
}
