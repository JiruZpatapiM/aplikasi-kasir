/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;
import java.awt.event.*;
import view.LoginForm;

public class MenuAdmin extends JFrame {

    private JButton btnBarang, btnUser, btnTransaksi, btnLogout;
    private JLabel lblTitle;

    public MenuAdmin() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Menu Admin");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        lblTitle = new JLabel("Menu Utama - Admin");
        lblTitle.setBounds(120, 20, 200, 30);
        add(lblTitle);

        btnBarang = new JButton("Kelola Barang");
        btnBarang.setBounds(120, 70, 150, 30);
        add(btnBarang);

        btnUser = new JButton("Kelola User");
        btnUser.setBounds(120, 110, 150, 30);
        add(btnUser);

        btnTransaksi = new JButton("Laporan Transaksi");
        btnTransaksi.setBounds(120, 150, 150, 30);
        add(btnTransaksi);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(120, 190, 150, 30);
        add(btnLogout);

        // Tombol Logout
        btnLogout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); // tutup form ini
                new LoginForm().setVisible(true); // kembali ke login
            }
        });
    }

    public static void main(String[] args) {
        new MenuAdmin().setVisible(true);
    }
}

