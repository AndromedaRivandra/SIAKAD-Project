/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.controller;

import inputnilaitest.dao.LecturerDAO;
import inputnilaitest.model.Lecturer;
import inputnilaitest.view.LecturerForm;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author andro
 */
public class LecturerController {
    
    private LecturerForm view;
    private LecturerDAO dao;
    
    // Inisialisasi Logger
    private static final Logger logger = Logger.getLogger(LecturerController.class.getName());
    
    private int currentPage = 1;
    private int recordsPerPage = 10; 
    private int totalPages = 1;
    private String currentKeyword = "";

    public LecturerController(LecturerForm view) {
        this.view = view;
        this.dao = new LecturerDAO();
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
        
        List<Lecturer> lecturers = dao.getLecturers(keyword, offset, recordsPerPage);
        for (Lecturer l : lecturers) {
            model.addRow(new Object[]{l.getNidn(), l.getName()});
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
    public void insertLecturer(String nidn, String name) {
        if (nidn.trim().isEmpty() || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "NIDN dan Nama Dosen tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (dao.insert(new Lecturer("-", name, nidn))) {
            JOptionPane.showMessageDialog(view, "Data Dosen Disimpan!");
        } else {
            logger.log(Level.WARNING, "Gagal menyimpan Data Dosen dengan NIDN: {0}", nidn);
            JOptionPane.showMessageDialog(view, "Gagal menyimpan Data Dosen!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // VALIDASI & LOGGING PADA METHOD UPDATE
    public void updateLecturer(String nidn, String name) {
        if (nidn.trim().isEmpty() || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (dao.update(new Lecturer("-", name, nidn))) {
            JOptionPane.showMessageDialog(view, "Data Dosen Diubah!");
        } else {
            logger.log(Level.WARNING, "Gagal mengubah Data Dosen dengan NIDN: {0}", nidn);
            JOptionPane.showMessageDialog(view, "Gagal mengubah Data Dosen!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // VALIDASI & LOGGING PADA METHOD DELETE
    public void deleteLecturer(String nidn) {
        if (nidn.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel yang akan dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(view, "Yakin hapus data Dosen ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.delete(nidn)) {
                JOptionPane.showMessageDialog(view, "Data Terhapus!");
            } else {
                logger.log(Level.WARNING, "Gagal menghapus Data Dosen dengan NIDN: {0}", nidn);
                JOptionPane.showMessageDialog(view, "Gagal menghapus Data Dosen!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
