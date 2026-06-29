/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.controller;

import inputnilaitest.dao.StudentDAO;
import inputnilaitest.model.Student;
import inputnilaitest.view.StudentForm;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author andro
 */
public class StudentController {
    
    private StudentForm view;
    private StudentDAO dao;
    
    private int currentPage = 1;
    private int recordsPerPage = 10; // Tampilkan 10 baris per halaman
    private int totalPages = 1;
    private String currentKeyword = "";
    
    // Constructor menerima view agar bisa mengontrol elemen di dalamnya
    public StudentController(StudentForm view) {
        this.view = view;
        this.dao = new StudentDAO();
    }
    
    // Method untuk memuat data ke tabel dengan Pagination
   public void loadTableData(String keyword, javax.swing.JTable table, javax.swing.JLabel lblPage) {
        this.currentKeyword = keyword;
        
        // Hitung total halaman
        int totalRows = dao.getTotalRows(keyword);
        totalPages = (int) Math.ceil((double) totalRows / recordsPerPage);
        if (totalPages == 0) totalPages = 1; // Minimal 1 halaman
        
        if (currentPage > totalPages) currentPage = totalPages;

        int offset = (currentPage - 1) * recordsPerPage;

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); 
        
        List<Student> students = dao.getStudents(keyword, offset, recordsPerPage);
        for (Student s : students) {
            model.addRow(new Object[]{s.getNim(), s.getName(), s.getStudyProgram()});
        }
        
        // Update tulisan di Label
        lblPage.setText("Halaman " + currentPage + " dari " + totalPages);
    }
    
   public void nextPage(javax.swing.JTable table, javax.swing.JLabel lblPage) {
        if (currentPage < totalPages) {
            currentPage++;
            loadTableData(currentKeyword, table, lblPage);
        }
    }
    
    public void prevPage(javax.swing.JTable table, javax.swing.JLabel lblPage) {
        if (currentPage > 1) {
            currentPage--;
            loadTableData(currentKeyword, table, lblPage);
        }
    }
   
    // Method untuk Simpan
    public void insertStudent(String nim, String name, String prodi) {
        if (nim.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(view, "NIM dan Nama tidak boleh kosong!");
            return;
        }
        
        Student student = new Student(nim, name, nim, prodi);
        if (dao.insert(student)) {
            JOptionPane.showMessageDialog(view, "Data berhasil disimpan!");
        } else {
            JOptionPane.showMessageDialog(view, "Gagal menyimpan! NIM mungkin sudah ada.");
        }
    }
    
    // Method untuk Ubah
    public void updateStudent(String nim, String name, String prodi) {
        if (nim.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel terlebih dahulu!");
            return;
        }
        
        Student student = new Student(nim, name, nim, prodi);
        if (dao.update(student)) {
            JOptionPane.showMessageDialog(view, "Data berhasil diubah!");
        } else {
            JOptionPane.showMessageDialog(view, "Gagal mengubah data!");
        }
    }
    
    // Method untuk Hapus
    public void deleteStudent(String nim) {
        if (nim.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel yang akan dihapus!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(view, "Yakin hapus data Mahasiswa ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.delete(nim)) {
                JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
            } else {
                JOptionPane.showMessageDialog(view, "Gagal menghapus data!");
            }
        }
    }
}
