package com.microintern.dao;

import com.microintern.model.TaskAssignment;
import com.microintern.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for TaskAssignment operations.
 */
public class AssignmentDAO {

    public long create(TaskAssignment assignment) throws SQLException {
        String sql = "INSERT INTO task_assignments (task_id, student_id, application_id, status, " +
                     "start_date, due_date) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, assignment.getTaskId());
            ps.setLong(2, assignment.getStudentId());
            ps.setLong(3, assignment.getApplicationId());
            ps.setString(4, assignment.getStatus() != null ? assignment.getStatus().name() : "ASSIGNED");
            ps.setDate(5, assignment.getStartDate());
            ps.setDate(6, assignment.getDueDate());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getLong(1);
            return -1;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public TaskAssignment findById(long id) throws SQLException {
        String sql = "SELECT ta.*, t.title as task_title, t.budget as task_budget, " +
                     "t.description as task_description, c.company_name, " +
                     "s.first_name, s.last_name " +
                     "FROM task_assignments ta " +
                     "JOIN tasks t ON ta.task_id = t.id " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "JOIN students s ON ta.student_id = s.id " +
                     "WHERE ta.id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapAssignment(rs) : null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public List<TaskAssignment> findByStudentId(long studentId) throws SQLException {
        String sql = "SELECT ta.*, t.title as task_title, t.budget as task_budget, " +
                     "t.description as task_description, c.company_name, " +
                     "s.first_name, s.last_name " +
                     "FROM task_assignments ta " +
                     "JOIN tasks t ON ta.task_id = t.id " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "JOIN students s ON ta.student_id = s.id " +
                     "WHERE ta.student_id = ? " +
                     "ORDER BY ta.created_at DESC";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            ResultSet rs = ps.executeQuery();
            List<TaskAssignment> list = new ArrayList<>();
            while (rs.next()) list.add(mapAssignment(rs));
            return list;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public List<TaskAssignment> findByCompanyId(long companyId) throws SQLException {
        String sql = "SELECT ta.*, t.title as task_title, t.budget as task_budget, " +
                     "t.description as task_description, c.company_name, " +
                     "s.first_name, s.last_name " +
                     "FROM task_assignments ta " +
                     "JOIN tasks t ON ta.task_id = t.id " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "JOIN students s ON ta.student_id = s.id " +
                     "WHERE c.id = ? " +
                     "ORDER BY ta.created_at DESC";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, companyId);
            ResultSet rs = ps.executeQuery();
            List<TaskAssignment> list = new ArrayList<>();
            while (rs.next()) list.add(mapAssignment(rs));
            return list;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean updateStatus(long assignmentId, TaskAssignment.Status status) throws SQLException {
        String sql = "UPDATE task_assignments SET status = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status.name());
            ps.setLong(2, assignmentId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean updateProgress(long assignmentId, int progress) throws SQLException {
        String sql = "UPDATE task_assignments SET progress = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, progress);
            ps.setLong(2, assignmentId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    private TaskAssignment mapAssignment(ResultSet rs) throws SQLException {
        TaskAssignment ta = new TaskAssignment();
        ta.setId(rs.getLong("id"));
        ta.setTaskId(rs.getLong("task_id"));
        ta.setStudentId(rs.getLong("student_id"));
        ta.setApplicationId(rs.getLong("application_id"));
        ta.setStatus(TaskAssignment.Status.valueOf(rs.getString("status")));
        ta.setStartDate(rs.getDate("start_date"));
        ta.setDueDate(rs.getDate("due_date"));
        ta.setCompletedDate(rs.getDate("completed_date"));
        ta.setEmployerNotes(rs.getString("employer_notes"));
        ta.setProgress(rs.getInt("progress"));
        ta.setCreatedAt(rs.getTimestamp("created_at"));
        ta.setUpdatedAt(rs.getTimestamp("updated_at"));

        try { ta.setTaskTitle(rs.getString("task_title")); } catch (SQLException ignored) {}
        try { ta.setTaskBudget(rs.getBigDecimal("task_budget")); } catch (SQLException ignored) {}
        try { ta.setTaskDescription(rs.getString("task_description")); } catch (SQLException ignored) {}
        try { ta.setCompanyName(rs.getString("company_name")); } catch (SQLException ignored) {}
        try { ta.setStudentFirstName(rs.getString("first_name")); } catch (SQLException ignored) {}
        try { ta.setStudentLastName(rs.getString("last_name")); } catch (SQLException ignored) {}

        return ta;
    }
}
