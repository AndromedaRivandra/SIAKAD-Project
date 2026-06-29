/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.controller;

import inputnilaitest.dao.CourseDAO;
import inputnilaitest.model.Course;
import inputnilaitest.view.CourseForm;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author andro
 */
public class CourseController {
    private CourseForm view;
    private CourseDAO dao;
    
    // Inisialisasi Logger
    private static final Logger logger = Logger.getLogger(CourseController.class.getName());
    
    private int currentPage = 1;
    private int recordsPerPage = 16;
    private int totalPages = 1;
    private String currentKeyword = "";
    
    public CourseController(CourseForm view) {
        this.view = view;
        this.dao = new CourseDAO();
    }
    
    public void loadTableData(String keyword, javax.swing.JTable table, javax.swing.JLabel lblPage) {
        this.currentKeyword = keyword;
        
        int totalRows = dao.getTotalRows(keyword);
        totalPages = (int) Math.ceil((double) totalRows / recordsPerPage);
        if (totalPages == 0) totalPages = 1; 
        
        if (currentPage > totalPages) currentPage = totalPages;

        int offset = (currentPage - 1) * recordsPerPage;

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); 
        
        List<Course> courses = dao.getCourses(keyword, offset, recordsPerPage);
        for (Course c : courses) {
            model.addRow(new Object[]{c.getCode(), c.getCourseName(), c.getSKS(), c.getSemester()});
        }
        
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
    
    // VALIDASI & LOGGING PADA METHOD INSERT
    public void insertCourse(String kode, String nama, int sks, int smt) {
        // Pengecekan field kosong
        if (kode.trim().isEmpty() || nama.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Kode MK dan Nama Matakuliah tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (dao.insert(new Course(kode, nama, sks, smt))) {
            JOptionPane.showMessageDialog(view, "Mata Kuliah Disimpan!");
        } else {
            logger.log(Level.WARNING, "Gagal menyimpan Mata Kuliah dengan Kode: {0}", kode);
            JOptionPane.showMessageDialog(view, "Gagal menyimpan Mata Kuliah!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // VALIDASI & LOGGING PADA METHOD UPDATE
    public void updateCourse(String kode, String nama, int sks, int smt) {
        // Pengecekan field kosong
        if (kode.trim().isEmpty() || nama.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (dao.update(new Course(kode, nama, sks, smt))) {
            JOptionPane.showMessageDialog(view, "Mata Kuliah Diubah!");
        } else {
            logger.log(Level.WARNING, "Gagal mengubah Mata Kuliah dengan Kode: {0}", kode);
            JOptionPane.showMessageDialog(view, "Gagal mengubah Mata Kuliah!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // VALIDASI & LOGGING PADA METHOD DELETE
    public void deleteCourse(String kode) {
        if (kode.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel yang akan dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Tambahan konfirmasi sebelum menghapus agar lebih aman
        int confirm = JOptionPane.showConfirmDialog(view, "Yakin hapus Mata Kuliah ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.delete(kode)) {
                JOptionPane.showMessageDialog(view, "Mata Kuliah Dihapus!");
            } else {
                logger.log(Level.WARNING, "Gagal menghapus Mata Kuliah dengan Kode: {0}", kode);
                JOptionPane.showMessageDialog(view, "Gagal menghapus Mata Kuliah!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
