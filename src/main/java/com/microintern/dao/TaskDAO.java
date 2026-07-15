package com.microintern.dao;

import com.microintern.model.Task;
import com.microintern.util.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Task operations.
 */
public class TaskDAO {

    public long create(Task task) throws SQLException {
        String sql = "INSERT INTO tasks (company_id, category_id, title, description, requirements, " +
                     "deliverables, budget, duration_days, deadline, difficulty, positions, task_type, " +
                     "visibility, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, task.getCompanyId());
            if (task.getCategoryId() != null) ps.setLong(2, task.getCategoryId());
            else ps.setNull(2, Types.BIGINT);
            ps.setString(3, task.getTitle());
            ps.setString(4, task.getDescription());
            ps.setString(5, task.getRequirements());
            ps.setString(6, task.getDeliverables());
            ps.setBigDecimal(7, task.getBudget());
            ps.setInt(8, task.getDurationDays());
            ps.setDate(9, task.getDeadline());
            ps.setString(10, task.getDifficulty().name());
            ps.setInt(11, task.getPositions());
            ps.setString(12, task.getTaskType().name());
            ps.setString(13, task.getVisibility().name());
            ps.setString(14, task.getStatus().name());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                long id = rs.getLong(1);
                task.setId(id);
                return id;
            }
            return -1;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public Task findById(long id) throws SQLException {
        String sql = "SELECT t.*, c.company_name, c.logo_path, cat.name as category_name, cat.slug as category_slug, " +
                     "GROUP_CONCAT(sk.name) as skills " +
                     "FROM tasks t " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "LEFT JOIN categories cat ON t.category_id = cat.id " +
                     "LEFT JOIN task_skills ts ON t.id = ts.task_id " +
                     "LEFT JOIN skills sk ON ts.skill_id = sk.id " +
                     "WHERE t.id = ? GROUP BY t.id";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapTask(rs) : null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Search tasks with filters for marketplace.
     */
    public List<Task> search(String keyword, Long categoryId, String difficulty, BigDecimal minBudget,
                              BigDecimal maxBudget, String sortBy, int page, int pageSize) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT t.*, c.company_name, c.logo_path, cat.name as category_name, cat.slug as category_slug, " +
            "GROUP_CONCAT(sk.name) as skills " +
            "FROM tasks t " +
            "JOIN companies c ON t.company_id = c.id " +
            "LEFT JOIN categories cat ON t.category_id = cat.id " +
            "LEFT JOIN task_skills ts ON t.id = ts.task_id " +
            "LEFT JOIN skills sk ON ts.skill_id = sk.id " +
            "WHERE t.status = 'OPEN' AND t.visibility = 'PUBLIC'");

        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (t.title LIKE ? OR t.description LIKE ?)");
            String kw = "%" + keyword + "%";
            params.add(kw);
            params.add(kw);
        }
        if (categoryId != null) {
            sql.append(" AND t.category_id = ?");
            params.add(categoryId);
        }
        if (difficulty != null && !difficulty.isEmpty()) {
            sql.append(" AND t.difficulty = ?");
            params.add(difficulty);
        }
        if (minBudget != null) {
            sql.append(" AND t.budget >= ?");
            params.add(minBudget);
        }
        if (maxBudget != null) {
            sql.append(" AND t.budget <= ?");
            params.add(maxBudget);
        }

        sql.append(" GROUP BY t.id");

        // Sorting
        if ("budget_asc".equals(sortBy)) sql.append(" ORDER BY t.budget ASC");
        else if ("budget_desc".equals(sortBy)) sql.append(" ORDER BY t.budget DESC");
        else if ("deadline".equals(sortBy)) sql.append(" ORDER BY t.deadline ASC");
        else if ("popular".equals(sortBy)) sql.append(" ORDER BY t.applications_count DESC");
        else sql.append(" ORDER BY t.created_at DESC");

        sql.append(" LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add((page - 1) * pageSize);

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql.toString());

            int idx = 1;
            for (Object p : params) {
                if (p instanceof String) ps.setString(idx, (String) p);
                else if (p instanceof Long) ps.setLong(idx, (Long) p);
                else if (p instanceof Integer) ps.setInt(idx, (Integer) p);
                else if (p instanceof BigDecimal) ps.setBigDecimal(idx, (BigDecimal) p);
                idx++;
            }

            ResultSet rs = ps.executeQuery();
            List<Task> tasks = new ArrayList<>();
            while (rs.next()) tasks.add(mapTask(rs));
            return tasks;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Count tasks matching search criteria.
     */
    public int countSearch(String keyword, Long categoryId, String difficulty,
                           BigDecimal minBudget, BigDecimal maxBudget) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT COUNT(*) FROM tasks t WHERE t.status = 'OPEN' AND t.visibility = 'PUBLIC'");
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND (t.title LIKE ? OR t.description LIKE ?)");
            String kw = "%" + keyword + "%";
            params.add(kw);
            params.add(kw);
        }
        if (categoryId != null) {
            sql.append(" AND t.category_id = ?");
            params.add(categoryId);
        }
        if (difficulty != null && !difficulty.isEmpty()) {
            sql.append(" AND t.difficulty = ?");
            params.add(difficulty);
        }
        if (minBudget != null) {
            sql.append(" AND t.budget >= ?");
            params.add(minBudget);
        }
        if (maxBudget != null) {
            sql.append(" AND t.budget <= ?");
            params.add(maxBudget);
        }

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql.toString());
            int idx = 1;
            for (Object p : params) {
                if (p instanceof String) ps.setString(idx, (String) p);
                else if (p instanceof Long) ps.setLong(idx, (Long) p);
                else if (p instanceof BigDecimal) ps.setBigDecimal(idx, (BigDecimal) p);
                idx++;
            }
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Get tasks by company.
     */
    public List<Task> findByCompanyId(long companyId, String statusFilter, int page, int pageSize) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT t.*, c.company_name, c.logo_path, cat.name as category_name, cat.slug as category_slug, " +
            "GROUP_CONCAT(sk.name) as skills FROM tasks t " +
            "JOIN companies c ON t.company_id = c.id " +
            "LEFT JOIN categories cat ON t.category_id = cat.id " +
            "LEFT JOIN task_skills ts ON t.id = ts.task_id " +
            "LEFT JOIN skills sk ON ts.skill_id = sk.id " +
            "WHERE t.company_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(companyId);

        if (statusFilter != null && !statusFilter.isEmpty()) {
            sql.append(" AND t.status = ?");
            params.add(statusFilter);
        }

        sql.append(" GROUP BY t.id ORDER BY t.created_at DESC LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add((page - 1) * pageSize);

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql.toString());
            int idx = 1;
            for (Object p : params) {
                if (p instanceof Long) ps.setLong(idx, (Long) p);
                else if (p instanceof String) ps.setString(idx, (String) p);
                else if (p instanceof Integer) ps.setInt(idx, (Integer) p);
                idx++;
            }
            ResultSet rs = ps.executeQuery();
            List<Task> tasks = new ArrayList<>();
            while (rs.next()) tasks.add(mapTask(rs));
            return tasks;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean updateStatus(long taskId, Task.Status status) throws SQLException {
        String sql = "UPDATE tasks SET status = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status.name());
            ps.setLong(2, taskId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean update(Task task) throws SQLException {
        String sql = "UPDATE tasks SET category_id=?, title=?, description=?, requirements=?, " +
                     "deliverables=?, budget=?, duration_days=?, deadline=?, difficulty=?, " +
                     "positions=?, task_type=?, visibility=?, status=? WHERE id=?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            if (task.getCategoryId() != null) ps.setLong(1, task.getCategoryId());
            else ps.setNull(1, Types.BIGINT);
            ps.setString(2, task.getTitle());
            ps.setString(3, task.getDescription());
            ps.setString(4, task.getRequirements());
            ps.setString(5, task.getDeliverables());
            ps.setBigDecimal(6, task.getBudget());
            ps.setInt(7, task.getDurationDays());
            ps.setDate(8, task.getDeadline());
            ps.setString(9, task.getDifficulty().name());
            ps.setInt(10, task.getPositions());
            ps.setString(11, task.getTaskType().name());
            ps.setString(12, task.getVisibility().name());
            ps.setString(13, task.getStatus().name());
            ps.setLong(14, task.getId());
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean incrementViews(long taskId) throws SQLException {
        String sql = "UPDATE tasks SET views_count = views_count + 1 WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, taskId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean incrementApplications(long taskId) throws SQLException {
        String sql = "UPDATE tasks SET applications_count = applications_count + 1 WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, taskId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Add skills to a task.
     */
    public void addSkills(long taskId, List<Long> skillIds) throws SQLException {
        String sql = "INSERT IGNORE INTO task_skills (task_id, skill_id) VALUES (?, ?)";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            for (Long skillId : skillIds) {
                ps.setLong(1, taskId);
                ps.setLong(2, skillId);
                ps.addBatch();
            }
            ps.executeBatch();
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Remove all skills from a task (before re-adding).
     */
    public void removeAllSkills(long taskId) throws SQLException {
        String sql = "DELETE FROM task_skills WHERE task_id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, taskId);
            ps.executeUpdate();
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Count all tasks (for admin dashboard).
     */
    public int countAll(String statusFilter) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM tasks WHERE 1=1");
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps;
            if (statusFilter != null && !statusFilter.isEmpty()) {
                sql.append(" AND status = ?");
                ps = conn.prepareStatement(sql.toString());
                ps.setString(1, statusFilter);
            } else {
                ps = conn.prepareStatement(sql.toString());
            }
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Get recent tasks for dashboard.
     */
    public List<Task> getRecent(int limit) throws SQLException {
        String sql = "SELECT t.*, c.company_name, c.logo_path, cat.name as category_name, cat.slug as category_slug, " +
                     "GROUP_CONCAT(sk.name) as skills FROM tasks t " +
                     "JOIN companies c ON t.company_id = c.id " +
                     "LEFT JOIN categories cat ON t.category_id = cat.id " +
                     "LEFT JOIN task_skills ts ON t.id = ts.task_id " +
                     "LEFT JOIN skills sk ON ts.skill_id = sk.id " +
                     "WHERE t.status = 'OPEN' AND t.visibility = 'PUBLIC' " +
                     "GROUP BY t.id ORDER BY t.created_at DESC LIMIT ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();
            List<Task> tasks = new ArrayList<>();
            while (rs.next()) tasks.add(mapTask(rs));
            return tasks;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    private Task mapTask(ResultSet rs) throws SQLException {
        Task t = new Task();
        t.setId(rs.getLong("id"));
        t.setCompanyId(rs.getLong("company_id"));
        long catId = rs.getLong("category_id");
        t.setCategoryId(rs.wasNull() ? null : catId);
        t.setTitle(rs.getString("title"));
        t.setDescription(rs.getString("description"));
        t.setRequirements(rs.getString("requirements"));
        t.setDeliverables(rs.getString("deliverables"));
        t.setBudget(rs.getBigDecimal("budget"));
        t.setDurationDays(rs.getInt("duration_days"));
        t.setDeadline(rs.getDate("deadline"));
        t.setDifficulty(Task.Difficulty.valueOf(rs.getString("difficulty")));
        t.setPositions(rs.getInt("positions"));
        t.setFilledPositions(rs.getInt("filled_positions"));
        t.setTaskType(Task.TaskType.valueOf(rs.getString("task_type")));
        t.setVisibility(Task.Visibility.valueOf(rs.getString("visibility")));
        t.setStatus(Task.Status.valueOf(rs.getString("status")));
        t.setAttachments(rs.getString("attachments"));
        t.setViewsCount(rs.getInt("views_count"));
        t.setApplicationsCount(rs.getInt("applications_count"));
        t.setCreatedAt(rs.getTimestamp("created_at"));
        t.setUpdatedAt(rs.getTimestamp("updated_at"));

        try { t.setCompanyName(rs.getString("company_name")); } catch (SQLException ignored) {}
        try { t.setCompanyLogo(rs.getString("logo_path")); } catch (SQLException ignored) {}
        try { t.setCategoryName(rs.getString("category_name")); } catch (SQLException ignored) {}
        try { t.setCategorySlug(rs.getString("category_slug")); } catch (SQLException ignored) {}
        try { t.setSkills(rs.getString("skills")); } catch (SQLException ignored) {}

        return t;
    }
}
