package com.microintern.dao;

import com.microintern.model.Certificate;
import com.microintern.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Certificate operations.
 */
public class CertificateDAO {

    public List<Certificate> findByStudentId(long studentId) throws SQLException {
        String sql = "SELECT * FROM certificates WHERE student_id = ? ORDER BY created_at DESC";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            ResultSet rs = ps.executeQuery();
            List<Certificate> certs = new ArrayList<>();
            while (rs.next()) certs.add(mapCertificate(rs));
            return certs;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public Certificate findByCertificateNumber(String number) throws SQLException {
        String sql = "SELECT * FROM certificates WHERE certificate_number = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, number);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapCertificate(rs) : null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public Certificate findById(long id) throws SQLException {
        String sql = "SELECT * FROM certificates WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? mapCertificate(rs) : null;
        } finally {
            DBConnection.returnConnection(conn);
        }
    }

    public int countByStudentId(long studentId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM certificates WHERE student_id = ?";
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

    private Certificate mapCertificate(ResultSet rs) throws SQLException {
        Certificate c = new Certificate();
        c.setId(rs.getLong("id"));
        c.setCertificateNumber(rs.getString("certificate_number"));
        c.setAssignmentId(rs.getLong("assignment_id"));
        c.setTaskId(rs.getLong("task_id"));
        c.setStudentId(rs.getLong("student_id"));
        c.setCompanyId(rs.getLong("company_id"));
        c.setStudentName(rs.getString("student_name"));
        c.setCompanyName(rs.getString("company_name"));
        c.setTaskTitle(rs.getString("task_title"));
        c.setCompletionDate(rs.getDate("completion_date"));
        c.setQrCode(rs.getString("qr_code"));
        c.setPdfPath(rs.getString("pdf_path"));
        c.setStatus(Certificate.Status.valueOf(rs.getString("status")));
        c.setCreatedAt(rs.getTimestamp("created_at"));
        return c;
    }
}
