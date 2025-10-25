/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kasirminimarket;

import koneksi.Koneksi;

import java.sql.Connection;

public class KasirMiniMarket {
    public static void main(String[] args) {
        Connection conn = Koneksi.getConnection();
    }
}
