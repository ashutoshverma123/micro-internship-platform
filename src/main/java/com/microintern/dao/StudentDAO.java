package com.microintern.dao;

import com.microintern.model.Student;
import com.microintern.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Student operations.
 */
public class StudentDAO {

    /**
     * Create a student profile.
     */
    public long create(Student student) throws SQLException {
        String sql = "INSERT INTO students (user_id, first_name, last_name, phone, college_name, degree, " +
                     "branch, graduation_year, bio, technical_skills, soft_skills, location, availability, profile_completion) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, student.getUserId());
            ps.setString(2, student.getFirstName());
            ps.setString(3, student.getLastName());
            ps.setString(4, student.getPhone());
            ps.setString(5, student.getCollegeName());
            ps.setString(6, student.getDegree());
            ps.setString(7, student.getBranch());
            ps.setInt(8, student.getGraduationYear());
            ps.setString(9, student.getBio());
            ps.setString(10, student.getTechnicalSkills());
            ps.setString(11, student.getSoftSkills());
            ps.setString(12, student.getLocation());
            ps.setString(13, student.getAvailability() != null ? student.getAvailability().name() : "AVAILABLE");
            ps.setInt(14, student.calculateProfileCompletion());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                long id = rs.getLong(1);
                student.setId(id);
                return id;
            }
            return -1;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Find student by user ID.
     */
    public Student findByUserId(long userId) throws SQLException {
        String sql = "SELECT s.*, u.email, u.profile_image, u.status FROM students s " +
                     "JOIN users u ON s.user_id = u.id WHERE s.user_id = ?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapStudent(rs);
            }
            return null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Find student by student ID.
     */
    public Student findById(long id) throws SQLException {
        String sql = "SELECT s.*, u.email, u.profile_image, u.status FROM students s " +
                     "JOIN users u ON s.user_id = u.id WHERE s.id = ?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapStudent(rs);
            }
            return null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Update student profile.
     */
    public boolean update(Student student) throws SQLException {
        String sql = "UPDATE students SET first_name=?, last_name=?, phone=?, college_name=?, degree=?, " +
                     "branch=?, graduation_year=?, bio=?, technical_skills=?, soft_skills=?, experience=?, " +
                     "projects=?, portfolio_url=?, github_url=?, linkedin_url=?, resume_path=?, location=?, " +
                     "availability=?, profile_completion=? WHERE user_id=?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, student.getFirstName());
            ps.setString(2, student.getLastName());
            ps.setString(3, student.getPhone());
            ps.setString(4, student.getCollegeName());
            ps.setString(5, student.getDegree());
            ps.setString(6, student.getBranch());
            ps.setInt(7, student.getGraduationYear());
            ps.setString(8, student.getBio());
            ps.setString(9, student.getTechnicalSkills());
            ps.setString(10, student.getSoftSkills());
            ps.setString(11, student.getExperience());
            ps.setString(12, student.getProjects());
            ps.setString(13, student.getPortfolioUrl());
            ps.setString(14, student.getGithubUrl());
            ps.setString(15, student.getLinkedinUrl());
            ps.setString(16, student.getResumePath());
            ps.setString(17, student.getLocation());
            ps.setString(18, student.getAvailability() != null ? student.getAvailability().name() : "AVAILABLE");
            ps.setInt(19, student.calculateProfileCompletion());
            ps.setLong(20, student.getUserId());
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Get all students with pagination and search.
     */
    public List<Student> findAll(String search, int page, int pageSize) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT s.*, u.email, u.profile_image, u.status FROM students s " +
            "JOIN users u ON s.user_id = u.id WHERE u.status = 'ACTIVE'");
        List<Object> params = new ArrayList<>();

        if (search != null && !search.isEmpty()) {
            sql.append(" AND (s.first_name LIKE ? OR s.last_name LIKE ? OR s.technical_skills LIKE ? OR s.college_name LIKE ?)");
            String searchParam = "%" + search + "%";
            params.add(searchParam);
            params.add(searchParam);
            params.add(searchParam);
            params.add(searchParam);
        }

        sql.append(" ORDER BY s.average_rating DESC, s.created_at DESC LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add((page - 1) * pageSize);

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql.toString());

            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) ps.setString(i + 1, (String) param);
                else if (param instanceof Integer) ps.setInt(i + 1, (Integer) param);
            }

            ResultSet rs = ps.executeQuery();
            List<Student> students = new ArrayList<>();
            while (rs.next()) {
                students.add(mapStudent(rs));
            }
            return students;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Count total students.
     */
    public int countAll(String search) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT COUNT(*) FROM students s JOIN users u ON s.user_id = u.id WHERE u.status = 'ACTIVE'");
        List<String> params = new ArrayList<>();

        if (search != null && !search.isEmpty()) {
            sql.append(" AND (s.first_name LIKE ? OR s.last_name LIKE ? OR s.technical_skills LIKE ?)");
            String searchParam = "%" + search + "%";
            params.add(searchParam);
            params.add(searchParam);
            params.add(searchParam);
        }

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql.toString());

            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }

            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Update student rating.
     */
    public boolean updateRating(long studentId, double avgRating, int totalRatings) throws SQLException {
        String sql = "UPDATE students SET average_rating = ?, total_ratings = ? WHERE id = ?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, avgRating);
            ps.setInt(2, totalRatings);
            ps.setLong(3, studentId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Increment tasks completed count.
     */
    public boolean incrementTasksCompleted(long studentId) throws SQLException {
        String sql = "UPDATE students SET tasks_completed = tasks_completed + 1 WHERE id = ?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Get top-rated students.
     */
    public List<Student> getTopRated(int limit) throws SQLException {
        String sql = "SELECT s.*, u.email, u.profile_image, u.status FROM students s " +
                     "JOIN users u ON s.user_id = u.id WHERE u.status = 'ACTIVE' AND s.total_ratings > 0 " +
                     "ORDER BY s.average_rating DESC LIMIT ?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();

            List<Student> students = new ArrayList<>();
            while (rs.next()) {
                students.add(mapStudent(rs));
            }
            return students;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    /**
     * Map ResultSet to Student.
     */
    private Student mapStudent(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setId(rs.getLong("id"));
        s.setUserId(rs.getLong("user_id"));
        s.setFirstName(rs.getString("first_name"));
        s.setLastName(rs.getString("last_name"));
        s.setPhone(rs.getString("phone"));
        s.setCollegeName(rs.getString("college_name"));
        s.setDegree(rs.getString("degree"));
        s.setBranch(rs.getString("branch"));
        s.setGraduationYear(rs.getInt("graduation_year"));
        s.setBio(rs.getString("bio"));
        s.setTechnicalSkills(rs.getString("technical_skills"));
        s.setSoftSkills(rs.getString("soft_skills"));
        s.setExperience(rs.getString("experience"));
        s.setProjects(rs.getString("projects"));
        s.setPortfolioUrl(rs.getString("portfolio_url"));
        s.setGithubUrl(rs.getString("github_url"));
        s.setLinkedinUrl(rs.getString("linkedin_url"));
        s.setResumePath(rs.getString("resume_path"));
        s.setLocation(rs.getString("location"));

        String avail = rs.getString("availability");
        if (avail != null) s.setAvailability(Student.Availability.valueOf(avail));

        s.setProfileCompletion(rs.getInt("profile_completion"));
        s.setAverageRating(rs.getDouble("average_rating"));
        s.setTotalRatings(rs.getInt("total_ratings"));
        s.setTasksCompleted(rs.getInt("tasks_completed"));
        s.setCreatedAt(rs.getTimestamp("created_at"));
        s.setUpdatedAt(rs.getTimestamp("updated_at"));

        // Transient fields from join
        try {
            s.setEmail(rs.getString("email"));
            s.setProfileImage(rs.getString("profile_image"));
            s.setStatus(rs.getString("status"));
        } catch (SQLException ignored) { /* columns may not exist in all queries */ }

        return s;
    }
}
