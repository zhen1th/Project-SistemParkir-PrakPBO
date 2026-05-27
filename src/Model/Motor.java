package Model;
import java.time.LocalDateTime;


public class Motor extends Vehicle {
    public Motor(String plat, LocalDateTime waktuMasuk) {
        super(plat, "Motor", waktuMasuk);
    }

    @Override
    public double hitungBiaya(long durasiMenit) {
        long jam = (long) Math.ceil(durasiMenit / 60.0);
        if (jam <= 0) jam = 1;
        return 3000 + (jam - 1) * 1500;
    }
}