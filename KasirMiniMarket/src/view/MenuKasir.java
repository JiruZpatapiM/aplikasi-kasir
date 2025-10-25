/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;
import java.awt.event.*;
import model.LoginForm;

public class MenuKasir extends JFrame {

    private JButton btnTransaksi, btnBarang, btnLogout;
    private JLabel lblTitle;

    public MenuKasir() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Menu Kasir");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        lblTitle = new JLabel("Menu Utama - Kasir");
        lblTitle.setBounds(130, 20, 200, 30);
        add(lblTitle);

        btnTransaksi = new JButton("Transaksi Penjualan");
        btnTransaksi.setBounds(120, 70, 160, 30);
        add(btnTransaksi);

        btnBarang = new JButton("Lihat Barang");
        btnBarang.setBounds(120, 110, 160, 30);
        add(btnBarang);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(120, 150, 160, 30);
        add(btnLogout);

        btnLogout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginForm().setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        new MenuKasir().setVisible(true);
    }
}

