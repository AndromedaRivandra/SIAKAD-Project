/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.controller;

import inputnilaitest.dao.KrsDAO;
import inputnilaitest.model.KRS;
import inputnilaitest.view.InputNilai;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import inputnilaitest.model.Student;
import inputnilaitest.model.Course;
import inputnilaitest.model.Lecturer;

/**
 *
 * @author andro
 */
public class KrsController {
    private InputNilai view;
    private KrsDAO dao;

    public KrsController(InputNilai view) {
        this.view = view;
        this.dao = new KrsDAO();
    }

    // 1. Method Insert
    public void insertKRS(String nim, String namaMhs, String kodeMk, String namaMk, int sks, String nidn, String namaDosen, int nilaiSikap, int nilaiUts, int nilaiUas, javax.swing.JTable table, javax.swing.JLabel labelPage) {
        
        double nilaiAngka = (nilaiSikap + nilaiUts + nilaiUas) / 3.0;
        
        if (nilaiAngka < 0 || nilaiAngka > 100) {
            JOptionPane.showMessageDialog(view, "Perhitungan gagal: Nilai tidak masuk akal (di luar 0-100)!");
            return; 
        }

        String nilaiHuruf;
        if (nilaiAngka >= 85) nilaiHuruf = "A";
        else if (nilaiAngka >= 75) nilaiHuruf = "B";
        else if (nilaiAngka >= 60) nilaiHuruf = "C";
        else nilaiHuruf = "D";

        if (dao.insertKRS(nim, kodeMk, nidn, nilaiAngka, nilaiHuruf)) {
            JOptionPane.showMessageDialog(view, "Data KRS Berhasil Disimpan! (Nilai: " + nilaiHuruf + ")");
            loadTableData(table, labelPage); // Memanggil method pagination yang benar
        } else {
            JOptionPane.showMessageDialog(view, "Gagal menyimpan data KRS!");
        }
    }
    
    // 2. Method Update
    public void updateKRS(String nim, String kodeMk, String nidn, int nilaiSikap, int nilaiUts, int nilaiUas, javax.swing.JTable table, javax.swing.JLabel labelPage) {
        
        double nilaiAngka = (nilaiSikap + nilaiUts + nilaiUas) / 3.0;
        
        if (nilaiAngka < 0 || nilaiAngka > 100) {
            JOptionPane.showMessageDialog(view, "Perhitungan gagal: Nilai tidak masuk akal (di luar 0-100)!");
            return; 
        }

        String nilaiHuruf;
        if (nilaiAngka >= 85) nilaiHuruf = "A";
        else if (nilaiAngka >= 75) nilaiHuruf = "B";
        else if (nilaiAngka >= 60) nilaiHuruf = "C";
        else nilaiHuruf = "D";

        if (dao.updateKRS(nim, kodeMk, nidn, nilaiAngka, nilaiHuruf)) {
            JOptionPane.showMessageDialog(view, "Data Nilai KRS Berhasil Diubah! (Nilai Baru: " + nilaiHuruf + ")");
            loadTableData(table, labelPage); // Memanggil method pagination yang benar
        } else {
            JOptionPane.showMessageDialog(view, "Gagal mengubah data KRS!");
        }
    }
    
    // 3. Method Delete
    public void deleteKRS(String nim, String kodeMk, javax.swing.JTable table, javax.swing.JLabel labelPage) {
        int confirm = JOptionPane.showConfirmDialog(view, "Yakin ingin menghapus data nilai ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.deleteKRS(nim, kodeMk)) {
                JOptionPane.showMessageDialog(view, "Data KRS Berhasil Dihapus!");
                loadTableData(table, labelPage); // Memanggil method pagination yang benar
            } else {
                JOptionPane.showMessageDialog(view, "Gagal menghapus data KRS!");
            }
        }
    }
    
    // Variabel untuk melacak halaman
    private int currentPage = 1;
    private int limit = 10; // Jumlah baris per halaman

    // 1. Method untuk memuat data dengan pagination
    public void loadTableData(javax.swing.JTable table, javax.swing.JLabel labelPage) {
        int offset = (currentPage - 1) * limit;
        int totalRows = dao.getTotalRowsKrs(""); // Pastikan method ini ada di KrsDAO
        int totalPages = (int) Math.ceil((double) totalRows / limit);
        
        // Update label halaman di view
        labelPage.setText("Halaman " + currentPage + " dari " + (totalPages == 0 ? 1 : totalPages));
        
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); 
        
        // Mengambil data dari DAO dengan pagination
        List<inputnilaitest.model.KRS> list = dao.getKrs("", offset, limit); 
        
        for (inputnilaitest.model.KRS krs : list) {
            
            // 1. Format nilai score menjadi 2 angka di belakang koma
            String formattedScore = String.format("%.2f", krs.getScore());
            
            model.addRow(new Object[]{
                krs.getStudent().getNim(),
                krs.getStudent().getName(),
                krs.getCourse().getCourseName(),
                krs.getCourse().getSKS(),
                formattedScore, // 2. Masukkan nilai yang sudah diformat ke sini
                krs.getLecturer().getName()
            });
        }
    }

    // 2. Method untuk tombol Next
    public void nextPage(javax.swing.JTable table, javax.swing.JLabel labelPage) {
        int totalRows = dao.getTotalRowsKrs("");
        int totalPages = (int) Math.ceil((double) totalRows / limit);
        
        if (currentPage < totalPages) {
            currentPage++;
            loadTableData(table, labelPage);
        }
    }

    // 3. Method untuk tombol Previous
    public void prevPage(javax.swing.JTable table, javax.swing.JLabel labelPage) {
        if (currentPage > 1) {
            currentPage--;
            loadTableData(table, labelPage);
        }
    }  
}
