package com.mycompany.javacrud; // Package sudah disesuaikan dengan folder project-mu

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class koneksi {
    
    public static Connection Koneksi() {
        try {
            // Register MySQL Driver (disarankan menggunakan 'cj' untuk versi MySQL terbaru)
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            // Membuat koneksi ke database 'tutorialjava'
            Connection koneksi = DriverManager.getConnection("jdbc:mysql://localhost/tutorialjava", "root", "");
            
            return koneksi;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Koneksi Database Gagal: " + e.getMessage());
            return null;
        }
    }
}