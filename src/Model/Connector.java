package Model;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Connector {
    private static Connection conn;
    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    // Ganti dengan konfigurasi MySQL Anda
    private static final String URL = "jdbc:mysql://localhost:3306/parkir_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // isi password MySQL Anda

    public static void connect() {
        try {
            // Load driver MySQL (opsional untuk JDBC 4+)
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            
            // Tabel akan sudah ada dari skema SQL, tapi untuk jaga-jaga buat jika belum
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS kendaraan (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "plat VARCHAR(20) NOT NULL, " +
                    "jenis ENUM('Mobil','Motor') NOT NULL, " +
                    "masuk DATETIME NOT NULL, " +
                    "keluar DATETIME NULL, " +
                    "biaya DECIMAL(10,2) DEFAULT 0.00)");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean simpanMasuk(Vehicle v) {
        String sql = "INSERT INTO kendaraan (plat, jenis, masuk) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getPlat());
            ps.setString(2, v.getJenis());
            ps.setString(3, v.getWaktuMasuk().format(fmt));
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Vehicle cariPlatAktif(String plat) {
        String sql = "SELECT * FROM kendaraan WHERE plat=? AND keluar IS NULL";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, plat);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                LocalDateTime masuk = LocalDateTime.parse(rs.getString("masuk"), fmt);
                String jenis = rs.getString("jenis");
                Vehicle v = jenis.equals("Mobil") ? new Mobil(plat, masuk) : new Motor(plat, masuk);
                return v;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean prosesKeluar(String plat, LocalDateTime keluar, double biaya) {
        String sql = "UPDATE kendaraan SET keluar=?, biaya=? WHERE plat=? AND keluar IS NULL";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, keluar.format(fmt));
            ps.setDouble(2, biaya);
            ps.setString(3, plat);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static ResultSet getLaporanAktif() throws SQLException {
        Statement stmt = conn.createStatement();
        return stmt.executeQuery("SELECT plat, jenis, masuk FROM kendaraan WHERE keluar IS NULL");
    }

    public static ResultSet getLaporanRiwayat() throws SQLException {
        Statement stmt = conn.createStatement();
        return stmt.executeQuery("SELECT plat, jenis, masuk, keluar, biaya FROM kendaraan WHERE keluar IS NOT NULL");
    }
}