package Model;

import java.time.LocalDateTime;


public class Mobil extends Vehicle {
    public Mobil(String plat, LocalDateTime waktuMasuk) {
        super(plat, "Mobil", waktuMasuk);
    }

    @Override
    public double hitungBiaya(long durasiMenit) {
        long jam = (long) Math.ceil(durasiMenit / 60.0);
        if (jam <= 0) jam = 1;
        return 5000 + (jam - 1) * 3000; // jam pertama 5000, berikutnya 3000
    }
}