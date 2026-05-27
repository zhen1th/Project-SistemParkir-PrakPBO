package Controller;

import Model.*;
import java.time.LocalDateTime;

public class ParkirController {
    public boolean masuk(String jenis, String plat) {
        if (plat.trim().isEmpty()) return false;
        if (Connector.cariPlatAktif(plat) != null) return false;
        Vehicle v = jenis.equals("Mobil") ? new Mobil(plat, LocalDateTime.now()) : new Motor(plat, LocalDateTime.now());
        return Connector.simpanMasuk(v);
    }

    public double keluar(String plat) {
        Vehicle v = Connector.cariPlatAktif(plat);
        if (v == null) return -1;
        LocalDateTime keluar = LocalDateTime.now();
        long menit = java.time.Duration.between(v.getWaktuMasuk(), keluar).toMinutes();
        double biaya = v.hitungBiaya(menit);
        boolean ok = Connector.prosesKeluar(plat, keluar, biaya);
        return ok ? biaya : -1;
    }
}