package com.microintern.dao;

import com.microintern.model.Category;
import com.microintern.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Category operations.
 */
public class CategoryDAO {

    public List<Category> findAllActive() throws SQLException {
        String sql = "SELECT c.*, (SELECT COUNT(*) FROM tasks t WHERE t.category_id = c.id AND t.status = 'OPEN') as task_count " +
                     "FROM categories c WHERE c.is_active = TRUE ORDER BY c.sort_order ASC";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            List<Category> categories = new ArrayList<>();
            while (rs.next()) {
                Category cat = new Category();
                cat.setId(rs.getLong("id"));
                cat.setName(rs.getString("name"));
                cat.setSlug(rs.getString("slug"));
                cat.setIcon(rs.getString("icon"));
                cat.setDescription(rs.getString("description"));
                cat.setActive(rs.getBoolean("is_active"));
                cat.setSortOrder(rs.getInt("sort_order"));
                cat.setTaskCount(rs.getInt("task_count"));
                categories.add(cat);
            }
            return categories;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public Category findById(long id) throws SQLException {
        String sql = "SELECT * FROM categories WHERE id = ?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Category cat = new Category();
                cat.setId(rs.getLong("id"));
                cat.setName(rs.getString("name"));
                cat.setSlug(rs.getString("slug"));
                cat.setIcon(rs.getString("icon"));
                cat.setDescription(rs.getString("description"));
                cat.setActive(rs.getBoolean("is_active"));
                cat.setSortOrder(rs.getInt("sort_order"));
                return cat;
            }
            return null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Get all skills from the skills table (for task posting / filtering).
     */
    public List<String[]> findAllSkills() throws SQLException {
        String sql = "SELECT id, name, category FROM skills ORDER BY category, name";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            List<String[]> skills = new ArrayList<>();
            while (rs.next()) {
                skills.add(new String[]{
                    String.valueOf(rs.getLong("id")),
                    rs.getString("name"),
                    rs.getString("category")
                });
            }
            return skills;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }
}
