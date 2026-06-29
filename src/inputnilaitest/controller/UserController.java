/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaitest.controller;

import inputnilaitest.dao.UserDAO;
import inputnilaitest.view.LoginForm;
import inputnilaitest.view.DashBoard;
import javax.swing.JOptionPane;

/**
 *
 * @author andro
 */
public class UserController {
    private LoginForm view;
    private UserDAO dao;

    public UserController(LoginForm view) {
        this.view = view;
        this.dao = new UserDAO();
    }

    public void login(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Username dan Password tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (dao.login(username, password)) {
            JOptionPane.showMessageDialog(view, "Login Berhasil!");
            new DashBoard().setVisible(true);
            view.dispose(); 
        } else {
            JOptionPane.showMessageDialog(view, "Username atau Password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }
}
