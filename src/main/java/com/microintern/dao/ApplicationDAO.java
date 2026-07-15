package com.microintern.dao;

import com.microintern.model.Application;
import com.microintern.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Application operations.
 */
public class ApplicationDAO {

    public long create(Application app) throws SQLException {
        String sql = "INSERT INTO applications (task_id, student_id, cover_letter, why_suitable, " +
                     "portfolio_links, availability_note, completion_plan, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, app.getTaskId());
            ps.setLong(2, app.getStudentId());
            ps.setString(3, app.getCoverLetter());
            ps.setString(4, app.getWhySuitable());
            ps.setString(5, app.getPortfolioLinks());
            ps.setString(6, app.getAvailabilityNote());
            ps.setString(7, app.getCompletionPlan());
            ps.setString(8, app.getStatus() != null ? app.getStatus().name() : "PENDING");
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                long id = rs.getLong(1);
                app.setId(id);
                return id;
            }
            return -1;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public Application findById(long id) throws SQLException {
        String sql = "SELECT a.*, t.title as task_title, t.budget as task_budget, " +
                     "t.status as task_status, t.duration_days, c.company_name " +
                     "FROM applications a " +
                     "JOIN tasks t ON a.task_id = t.id " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "WHERE a.id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapApplication(rs) : null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public List<Application> findByStudentId(long studentId, int page, int pageSize) throws SQLException {
        String sql = "SELECT a.*, t.title as task_title, t.budget as task_budget, " +
                     "t.status as task_status, t.duration_days, c.company_name " +
                     "FROM applications a " +
                     "JOIN tasks t ON a.task_id = t.id " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "WHERE a.student_id = ? " +
                     "ORDER BY a.applied_at DESC LIMIT ? OFFSET ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            ps.setInt(2, pageSize);
            ps.setInt(3, (page - 1) * pageSize);
            ResultSet rs = ps.executeQuery();
            List<Application> apps = new ArrayList<>();
            while (rs.next()) apps.add(mapApplication(rs));
            return apps;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public int countByStudentId(long studentId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM applications WHERE student_id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public List<Application> findByTaskId(long taskId, int page, int pageSize) throws SQLException {
        String sql = "SELECT a.*, t.title as task_title, t.budget as task_budget, " +
                     "t.status as task_status, t.duration_days, c.company_name, " +
                     "s.first_name, s.last_name, s.technical_skills, s.average_rating, s.college_name " +
                     "FROM applications a " +
                     "JOIN tasks t ON a.task_id = t.id " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "JOIN students s ON a.student_id = s.id " +
                     "WHERE a.task_id = ? " +
                     "ORDER BY a.applied_at DESC LIMIT ? OFFSET ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, taskId);
            ps.setInt(2, pageSize);
            ps.setInt(3, (page - 1) * pageSize);
            ResultSet rs = ps.executeQuery();
            List<Application> apps = new ArrayList<>();
            while (rs.next()) apps.add(mapApplication(rs));
            return apps;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public List<Application> findByCompanyId(long companyId, int page, int pageSize) throws SQLException {
        String sql = "SELECT a.*, t.title as task_title, t.budget as task_budget, " +
                     "t.status as task_status, t.duration_days, c.company_name, " +
                     "s.first_name, s.last_name, s.technical_skills, s.average_rating, s.college_name " +
                     "FROM applications a " +
                     "JOIN tasks t ON a.task_id = t.id " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "JOIN students s ON a.student_id = s.id " +
                     "WHERE c.id = ? " +
                     "ORDER BY a.applied_at DESC LIMIT ? OFFSET ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, companyId);
            ps.setInt(2, pageSize);
            ps.setInt(3, (page - 1) * pageSize);
            ResultSet rs = ps.executeQuery();
            List<Application> apps = new ArrayList<>();
            while (rs.next()) apps.add(mapApplication(rs));
            return apps;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean hasApplied(long studentId, long taskId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM applications WHERE student_id = ? AND task_id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            ps.setLong(2, taskId);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean updateStatus(long applicationId, Application.Status status, String notes) throws SQLException {
        String sql = "UPDATE applications SET status = ?, employer_notes = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status.name());
            ps.setString(2, notes);
            ps.setLong(3, applicationId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    private Application mapApplication(ResultSet rs) throws SQLException {
        Application a = new Application();
        a.setId(rs.getLong("id"));
        a.setTaskId(rs.getLong("task_id"));
        a.setStudentId(rs.getLong("student_id"));
        a.setCoverLetter(rs.getString("cover_letter"));
        a.setWhySuitable(rs.getString("why_suitable"));
        a.setPortfolioLinks(rs.getString("portfolio_links"));
        a.setAvailabilityNote(rs.getString("availability_note"));
        a.setCompletionPlan(rs.getString("completion_plan"));
        a.setStatus(Application.Status.valueOf(rs.getString("status")));
        a.setEmployerNotes(rs.getString("employer_notes"));
        a.setAppliedAt(rs.getTimestamp("applied_at"));
        a.setUpdatedAt(rs.getTimestamp("updated_at"));

        try { a.setTaskTitle(rs.getString("task_title")); } catch (SQLException ignored) {}
        try { a.setTaskBudget(rs.getBigDecimal("task_budget")); } catch (SQLException ignored) {}
        try { a.setTaskStatus(rs.getString("task_status")); } catch (SQLException ignored) {}
        try { a.setDurationDays(rs.getInt("duration_days")); } catch (SQLException ignored) {}
        try { a.setCompanyName(rs.getString("company_name")); } catch (SQLException ignored) {}
        try { a.setStudentFirstName(rs.getString("first_name")); } catch (SQLException ignored) {}
        try { a.setStudentLastName(rs.getString("last_name")); } catch (SQLException ignored) {}
        try { a.setStudentSkills(rs.getString("technical_skills")); } catch (SQLException ignored) {}
        try { a.setStudentRating(rs.getDouble("average_rating")); } catch (SQLException ignored) {}
        try { a.setStudentCollege(rs.getString("college_name")); } catch (SQLException ignored) {}

        return a;
    }
}
