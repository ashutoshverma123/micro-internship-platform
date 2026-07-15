package com.microintern.dao;

import com.microintern.model.Company;
import com.microintern.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Company operations.
 */
public class CompanyDAO {

    public long create(Company company) throws SQLException {
        String sql = "INSERT INTO companies (user_id, company_name, contact_person_name, phone, website, " +
                     "industry, company_size, description, linkedin_page, location, verification_status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, company.getUserId());
            ps.setString(2, company.getCompanyName());
            ps.setString(3, company.getContactPersonName());
            ps.setString(4, company.getPhone());
            ps.setString(5, company.getWebsite());
            ps.setString(6, company.getIndustry());
            ps.setString(7, company.getCompanySize());
            ps.setString(8, company.getDescription());
            ps.setString(9, company.getLinkedinPage());
            ps.setString(10, company.getLocation());
            ps.setString(11, company.getVerificationStatus().name());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                long id = rs.getLong(1);
                company.setId(id);
                return id;
            }
            return -1;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public Company findByUserId(long userId) throws SQLException {
        String sql = "SELECT c.*, u.email, u.status FROM companies c " +
                     "JOIN users u ON c.user_id = u.id WHERE c.user_id = ?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, userId);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapCompany(rs) : null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public Company findById(long id) throws SQLException {
        String sql = "SELECT c.*, u.email, u.status FROM companies c " +
                     "JOIN users u ON c.user_id = u.id WHERE c.id = ?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapCompany(rs) : null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean update(Company company) throws SQLException {
        String sql = "UPDATE companies SET company_name=?, contact_person_name=?, phone=?, website=?, " +
                     "industry=?, company_size=?, description=?, linkedin_page=?, logo_path=?, location=? " +
                     "WHERE user_id=?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, company.getCompanyName());
            ps.setString(2, company.getContactPersonName());
            ps.setString(3, company.getPhone());
            ps.setString(4, company.getWebsite());
            ps.setString(5, company.getIndustry());
            ps.setString(6, company.getCompanySize());
            ps.setString(7, company.getDescription());
            ps.setString(8, company.getLinkedinPage());
            ps.setString(9, company.getLogoPath());
            ps.setString(10, company.getLocation());
            ps.setLong(11, company.getUserId());
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public boolean updateVerificationStatus(long companyId, Company.VerificationStatus status,
                                            String notes, Long verifiedBy) throws SQLException {
        String sql = "UPDATE companies SET verification_status=?, verification_notes=?, " +
                     "verified_by=?, verified_at=? WHERE id=?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status.name());
            ps.setString(2, notes);
            if (verifiedBy != null) ps.setLong(3, verifiedBy);
            else ps.setNull(3, Types.BIGINT);
            ps.setTimestamp(4, status == Company.VerificationStatus.VERIFIED ? new Timestamp(System.currentTimeMillis()) : null);
            ps.setLong(5, companyId);
            return ps.executeUpdate() > 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public List<Company> findAll(String verificationFilter, String search, int page, int pageSize) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT c.*, u.email, u.status FROM companies c JOIN users u ON c.user_id = u.id WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (verificationFilter != null && !verificationFilter.isEmpty()) {
            sql.append(" AND c.verification_status = ?");
            params.add(verificationFilter);
        }
        if (search != null && !search.isEmpty()) {
            sql.append(" AND (c.company_name LIKE ? OR c.industry LIKE ?)");
            String sp = "%" + search + "%";
            params.add(sp);
            params.add(sp);
        }

        sql.append(" ORDER BY c.created_at DESC LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add((page - 1) * pageSize);

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                Object p = params.get(i);
                if (p instanceof String) ps.setString(i + 1, (String) p);
                else if (p instanceof Integer) ps.setInt(i + 1, (Integer) p);
            }

            ResultSet rs = ps.executeQuery();
            List<Company> companies = new ArrayList<>();
            while (rs.next()) companies.add(mapCompany(rs));
            return companies;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public int countAll(String verificationFilter) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM companies WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (verificationFilter != null && !verificationFilter.isEmpty()) {
            sql.append(" AND verification_status = ?");
            params.add(verificationFilter);
        }

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) ps.setString(i + 1, params.get(i));

            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public int countVerified() throws SQLException {
        return countAll("VERIFIED");
    }

    private Company mapCompany(ResultSet rs) throws SQLException {
        Company c = new Company();
        c.setId(rs.getLong("id"));
        c.setUserId(rs.getLong("user_id"));
        c.setCompanyName(rs.getString("company_name"));
        c.setContactPersonName(rs.getString("contact_person_name"));
        c.setPhone(rs.getString("phone"));
        c.setWebsite(rs.getString("website"));
        c.setIndustry(rs.getString("industry"));
        c.setCompanySize(rs.getString("company_size"));
        c.setDescription(rs.getString("description"));
        c.setLinkedinPage(rs.getString("linkedin_page"));
        c.setLogoPath(rs.getString("logo_path"));
        c.setVerificationDocPath(rs.getString("verification_doc_path"));
        c.setVerificationStatus(Company.VerificationStatus.valueOf(rs.getString("verification_status")));
        c.setVerificationNotes(rs.getString("verification_notes"));
        c.setVerifiedAt(rs.getTimestamp("verified_at"));
        c.setLocation(rs.getString("location"));
        c.setTasksPosted(rs.getInt("tasks_posted"));
        c.setTasksCompleted(rs.getInt("tasks_completed"));
        c.setCreatedAt(rs.getTimestamp("created_at"));
        c.setUpdatedAt(rs.getTimestamp("updated_at"));

        try {
            c.setEmail(rs.getString("email"));
            c.setStatus(rs.getString("status"));
        } catch (SQLException ignored) {}

        return c;
    }
}
