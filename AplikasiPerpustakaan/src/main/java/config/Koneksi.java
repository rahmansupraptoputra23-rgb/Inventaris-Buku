package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static Connection konek;
    
    public static Connection getKoneksi() {
        if (konek == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/db_library";
                String user = "root";
                String password = "";
                
                Class.forName("com.mysql.cj.jdbc.Driver");
                konek = DriverManager.getConnection(url, user, password);
                System.out.println("Koneksi Berhasil!");
            } catch (ClassNotFoundException e) {
                System.out.println("Driver tidak ditemukan: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Koneksi Gagal: " + e.getMessage());
            }
        }
        return konek;
    }
}