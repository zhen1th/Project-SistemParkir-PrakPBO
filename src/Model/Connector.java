package Model;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Connector {
    private static Connection conn;
    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void connect() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:parkir.db");
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS kendaraan (" +
                    "id INTEGER PRIMARY KEY, " +
                    "plat TEXT, jenis TEXT, masuk TEXT, keluar TEXT, biaya REAL)");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public static boolean simpanMasuk(Vehicle v) {
        String sql = "INSERT INTO kendaraan (plat, jenis, masuk) VALUES (?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getPlat());
            ps.setString(2, v.getJenis());
            ps.setString(3, v.getWaktuMasuk().format(fmt));
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { return false; }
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
        } catch (SQLException e) {}
        return null;
    }

    public static boolean prosesKeluar(String plat, LocalDateTime keluar, double biaya) {
        String sql = "UPDATE kendaraan SET keluar=?, biaya=? WHERE plat=? AND keluar IS NULL";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, keluar.format(fmt));
            ps.setDouble(2, biaya);
            ps.setString(3, plat);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public static ResultSet getLaporanAktif() throws SQLException {
        return conn.createStatement().executeQuery("SELECT plat, jenis, masuk FROM kendaraan WHERE keluar IS NULL");
    }

    public static ResultSet getLaporanRiwayat() throws SQLException {
        return conn.createStatement().executeQuery("SELECT plat, jenis, masuk, keluar, biaya FROM kendaraan WHERE keluar IS NOT NULL");
    }
}