/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.dao;

import inputnilaitest.model.Course;
import inputnilaitest.model.KRS;
import inputnilaitest.model.Lecturer;
import inputnilaitest.model.Student;
import inputnilaitest.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class KrsDAO {
    // Standarisasi Logger untuk menggantikan e.printStackTrace()
    private static final Logger logger = Logger.getLogger(KrsDAO.class.getName());

    public boolean insertKRS(String nim, String courseCode, String nidn, double score, String grade) {
        String sql = "INSERT INTO krs (nim, course_code, nidn, score, grade) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, nim);
            ps.setString(2, courseCode);
            ps.setString(3, nidn);
            ps.setDouble(4, score);
            ps.setString(5, grade);
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saat insert data KRS", e);
            return false;
        }
    }
    
    // Method untuk memuat data dengan PENCARIAN & PAGINATION
    public List<KRS> getKrs(String keyword, int offset, int limit) {
        List<KRS> list = new ArrayList<>();
        String sql = "SELECT k.nim, m.name AS nama_mhs, k.course_code, c.course_name AS nama_mk, c.sks, k.nidn, d.name AS nama_dosen, k.score, k.grade " +
                     "FROM krs k " +
                     "JOIN student m ON k.nim = m.nim " +
                     "JOIN course c ON k.course_code = c.code " +
                     "JOIN lecturer d ON k.nidn = d.nidn " +
                     "WHERE m.name LIKE ? OR c.course_name LIKE ? " +
                     "LIMIT ? OFFSET ?";
                     
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setInt(3, limit);
            ps.setInt(4, offset);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student mhs = new Student(rs.getString("nim"), rs.getString("nama_mhs"), rs.getString("nim"), "");
                    Course mk = new Course(rs.getString("course_code"), rs.getString("nama_mk"), rs.getInt("sks"), 0);
                    Lecturer dosen = new Lecturer(rs.getString("nidn"), rs.getString("nama_dosen"), rs.getString("nidn"));
                    
                    KRS dataKrs = new KRS(mk, dosen, rs.getDouble("score"));
                    dataKrs.setStudent(mhs); 
                    list.add(dataKrs);
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saat mengambil data KRS dengan pagination", e);
        }
        return list;
    }
    
    // Method untuk hitung total baris (penting untuk Pagination)
    public int getTotalRowsKrs(String keyword) {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM krs k " +
                     "JOIN student m ON k.nim = m.nim " +
                     "JOIN course c ON k.course_code = c.code " +
                     "WHERE m.name LIKE ? OR c.course_name LIKE ?";
                     
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    total = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saat menghitung total baris KRS", e);
        }
        return total;
    }

    public boolean updateKRS(String nim, String courseCode, String nidn, double score, String grade) {
        String sql = "UPDATE krs SET nidn = ?, score = ?, grade = ? WHERE nim = ? AND course_code = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, nidn);
            ps.setDouble(2, score);
            ps.setString(3, grade);
            ps.setString(4, nim);
            ps.setString(5, courseCode);
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saat update data KRS", e);
            return false;
        }
    }

    public boolean deleteKRS(String nim, String courseCode) {
        String sql = "DELETE FROM krs WHERE nim = ? AND course_code = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, nim);
            ps.setString(2, courseCode);
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saat hapus data KRS", e);
            return false;
        }
    }

    public List<KRS> getAllKrs() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}