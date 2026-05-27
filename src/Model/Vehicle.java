package Model;

import java.time.LocalDateTime;

public abstract class Vehicle {
    protected String plat;
    protected String jenis;
    protected LocalDateTime waktuMasuk;
    protected LocalDateTime waktuKeluar;
    protected double biaya;

    public Vehicle(String plat, String jenis, LocalDateTime waktuMasuk) {
        this.plat = plat;
        this.jenis = jenis;
        this.waktuMasuk = waktuMasuk;
    }

    public abstract double hitungBiaya(long durasiMenit);

    // Getter/Setter (encapsulation)
    public String getPlat() { return plat; }
    public String getJenis() { return jenis; }
    public LocalDateTime getWaktuMasuk() { return waktuMasuk; }
    public LocalDateTime getWaktuKeluar() { return waktuKeluar; }
    public void setWaktuKeluar(LocalDateTime waktuKeluar) { this.waktuKeluar = waktuKeluar; }
    public double getBiaya() { return biaya; }
    public void setBiaya(double biaya) { this.biaya = biaya; }
}