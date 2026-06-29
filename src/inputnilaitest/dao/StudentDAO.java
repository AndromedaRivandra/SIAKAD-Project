/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.dao;

import inputnilaitest.model.Student;
import inputnilaitest.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author andro
 */
public class StudentDAO {
    
    // 1. CREATE (Simpan)
    public boolean insert(Student student) {
        String sql = "INSERT INTO student (nim, name, study_program) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.getNim());
            ps.setString(2, student.getName());
            ps.setString(3, student.getStudyProgram());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // 2. UPDATE (Ubah)
    public boolean update(Student student) {
        String sql = "UPDATE student SET name = ?, study_program = ? WHERE nim = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getStudyProgram());
            ps.setString(3, student.getNim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // 3. DELETE (Hapus)
    public boolean delete(String nim) {
        String sql = "DELETE FROM student WHERE nim = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nim);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // READ & SEARCH dengan Pagination (LIMIT & OFFSET)
   public List<Student> getStudents(String keyword, int offset, int limit) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student WHERE name LIKE ? OR nim LIKE ? LIMIT ? OFFSET ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setInt(3, limit);
            ps.setInt(4, offset);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                students.add(new Student(
                    rs.getString("nim"), rs.getString("name"), 
                    rs.getString("nim"), rs.getString("study_program")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
   
   // Method untuk menghitung total baris (untuk menentukan jumlah halaman)
    public int getTotalRows(String keyword) {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM student WHERE name LIKE ? OR nim LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }
    
    // Method khusus untuk ComboBox (Mengambil SEMUA data tanpa batas/pagination)
    public List<Student> getStudents(String keyword) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student WHERE name LIKE ? OR nim LIKE ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                students.add(new Student(
                    rs.getString("nim"), 
                    rs.getString("name"), 
                    rs.getString("nim"), 
                    rs.getString("study_program")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
}
