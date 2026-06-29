/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.dao;

import inputnilaitest.model.Lecturer;
import inputnilaitest.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author andro
 */
public class LecturerDAO {
    
    public boolean insert(Lecturer lecturer) {
        // Hapus kolom expertise dan satu tanda tanya (?) di VALUES
        String sql = "INSERT INTO lecturer (nidn, name) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lecturer.getNidn());
            ps.setString(2, lecturer.getName());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); return false;
        }
    }
    
    public boolean update(Lecturer lecturer) {
        // Hapus update expertise dari query
        String sql = "UPDATE lecturer SET name = ? WHERE nidn = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lecturer.getName());
            ps.setString(2, lecturer.getNidn());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); return false;
        }
    }
    
    public boolean delete(String nidn) {
        String sql = "DELETE FROM lecturer WHERE nidn = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nidn);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); return false;
        }
    }
    
    public List<Lecturer> getLecturers(String keyword) {
        List<Lecturer> list = new ArrayList<>();
        String sql = "SELECT * FROM lecturer WHERE name LIKE ? OR nidn LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // Di model Lecturer baru, konstruktornya butuh (idCard, name, nidn) saja
                list.add(new Lecturer(
                    rs.getString("nidn"), 
                    rs.getString("name"), 
                    rs.getString("nidn")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Method baru untuk Pagination (LIMIT & OFFSET) di Tabel Dosen
    public List<Lecturer> getLecturers(String keyword, int offset, int limit) {
        List<Lecturer> list = new ArrayList<>();
        String sql = "SELECT * FROM lecturer WHERE name LIKE ? OR nidn LIKE ? LIMIT ? OFFSET ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setInt(3, limit);
            ps.setInt(4, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Lecturer(
                    rs.getString("nidn"), rs.getString("name"), 
                    rs.getString("nidn")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Method untuk menghitung total baris (untuk mengetahui jumlah halaman)
    public int getTotalRows(String keyword) {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM lecturer WHERE name LIKE ? OR nidn LIKE ?";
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