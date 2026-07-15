package com.microintern.dao;

import com.microintern.model.Task;
import com.microintern.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Bookmark (saved tasks) operations.
 */
public class BookmarkDAO {

    public boolean add(long userId, long taskId) throws SQLException {
        String sql = "INSERT IGNORE INTO bookmarks (user_id, task_id) VALUES (?, ?)";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, userId);
            ps.setLong(2, taskId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean remove(long userId, long taskId) throws SQLException {
        String sql = "DELETE FROM bookmarks WHERE user_id = ? AND task_id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, userId);
            ps.setLong(2, taskId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean isBookmarked(long userId, long taskId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM bookmarks WHERE user_id = ? AND task_id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, userId);
            ps.setLong(2, taskId);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public List<Task> findByUserId(long userId, int page, int pageSize) throws SQLException {
        String sql = "SELECT t.*, c.company_name, c.logo_path, cat.name as category_name, cat.slug as category_slug, " +
                     "GROUP_CONCAT(sk.name) as skills, b.created_at as bookmarked_at " +
                     "FROM bookmarks b " +
                     "JOIN tasks t ON b.task_id = t.id " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "LEFT JOIN categories cat ON t.category_id = cat.id " +
                     "LEFT JOIN task_skills ts ON t.id = ts.task_id " +
                     "LEFT JOIN skills sk ON ts.skill_id = sk.id " +
                     "WHERE b.user_id = ? " +
                     "GROUP BY t.id ORDER BY b.created_at DESC LIMIT ? OFFSET ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, userId);
            ps.setInt(2, pageSize);
            ps.setInt(3, (page - 1) * pageSize);
            ResultSet rs = ps.executeQuery();
            List<Task> tasks = new ArrayList<>();
            while (rs.next()) {
                Task t = new Task();
                t.setId(rs.getLong("id"));
                t.setCompanyId(rs.getLong("company_id"));
                t.setTitle(rs.getString("title"));
                t.setDescription(rs.getString("description"));
                t.setBudget(rs.getBigDecimal("budget"));
                t.setDurationDays(rs.getInt("duration_days"));
                t.setDeadline(rs.getDate("deadline"));
                t.setDifficulty(Task.Difficulty.valueOf(rs.getString("difficulty")));
                t.setStatus(Task.Status.valueOf(rs.getString("status")));
                t.setApplicationsCount(rs.getInt("applications_count"));
                t.setCreatedAt(rs.getTimestamp("created_at"));
                try { t.setCompanyName(rs.getString("company_name")); } catch (SQLException ignored) {}
                try { t.setSkills(rs.getString("skills")); } catch (SQLException ignored) {}
                tasks.add(t);
            }
            return tasks;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public int countByUserId(long userId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM bookmarks WHERE user_id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, userId);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }
}
