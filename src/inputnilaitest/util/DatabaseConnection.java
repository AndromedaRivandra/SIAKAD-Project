/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author andro
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/dbkrs";
    private static final String USER = "root"; // Username default MySQL
    private static final String PASS = "bali758365.";     // Password default biasanya kosong
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    
    public static void main(String[] args) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            System.out.println("Mantap! Koneksi ke Database dbkrs Berhasil!");
        } catch (SQLException e) {
            System.out.println("Waduh, Koneksi Gagal! Error: " + e.getMessage());
        }
    }
}
