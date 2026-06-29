/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.dao;

import inputnilaitest.model.Course;
import inputnilaitest.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author andro
 */
public class CourseDAO {
    
    public boolean insert(Course course) {
        String sql = "INSERT INTO course (code, course_name, sks, semester) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getCode());
            ps.setString(2, course.getCourseName());
            ps.setInt(3, course.getSKS());
            ps.setInt(4, course.getSemester());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); return false;
        }
    }
    
    public boolean update(Course course) {
        String sql = "UPDATE course SET course_name = ?, sks = ?, semester = ? WHERE code = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getCourseName());
            ps.setInt(2, course.getSKS());
            ps.setInt(3, course.getSemester());
            ps.setString(4, course.getCode());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); return false;
        }
    }
    
    public boolean delete(String code) {
        String sql = "DELETE FROM course WHERE code = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); return false;
        }
    }
    
    public List<Course> getCourses(String keyword) {
        List<Course> list = new ArrayList<>();
        // HAPUS TULISAN LIMIT & OFFSET DI SINI
        String sql = "SELECT * FROM course WHERE course_name LIKE ? OR code LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Course(
                    rs.getString("code"), 
                    rs.getString("course_name"), 
                    rs.getInt("sks"), 
                    rs.getInt("semester")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // 1. Method Pagination (LIMIT & OFFSET)
    public List<Course> getCourses(String keyword, int offset, int limit) {
        List<Course> list = new ArrayList<>();
        // UBAH 'name' menjadi 'course_name'
        String sql = "SELECT * FROM course WHERE course_name LIKE ? OR code LIKE ? LIMIT ? OFFSET ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setInt(3, limit);
            ps.setInt(4, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Course(
                    rs.getString("code"), 
                    rs.getString("course_name"), // <--- UBAH JUGA DI SINI JADI 'course_name'
                    rs.getInt("sks"), 
                    rs.getInt("semester")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 2. Method Hitung Total Baris
    public int getTotalRows(String keyword) {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM course WHERE course_name LIKE ? OR code LIKE ?";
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
}
