package Controller;

import Model.Connector;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.Duration;
import javax.swing.JOptionPane;

public class MonitorThread implements Runnable {
    private volatile boolean running = true;

    public void stop() { running = false; }

    @Override
    public void run() {
        while (running) {
            try {
                ResultSet rs = Connector.getLaporanAktif();
                LocalDateTime now = LocalDateTime.now();
                while (rs.next()) {
                    LocalDateTime masuk = LocalDateTime.parse(rs.getString("masuk"), java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    long jam = Duration.between(masuk, now).toHours();
                    if (jam >= 12) {
                        javax.swing.SwingUtilities.invokeLater(() ->
                            {
                            try {
                                JOptionPane.showMessageDialog(null, "⚠️ Plat " + rs.getString("plat") + " parkir lebih dari 12 jam!");
                            } catch (SQLException ex) {
                                System.getLogger(MonitorThread.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                            }
                        }
                        );
                    }
                }
                Thread.sleep(60000); // cek tiap menit
            } catch (Exception e) {}
        }
    }
}