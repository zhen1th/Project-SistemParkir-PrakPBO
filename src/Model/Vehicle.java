/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDateTime;

public abstract class Vehicle {
 
    protected String platNomor;
    protected String jenis;
    protected LocalDateTime waktuMasuk;
    protected LocalDateTime waktuKeluar;
    protected double biaya;

    public Vehicle(String platNomor, String jenis, LocalDateTime waktuMasuk) {
        this.platNomor = platNomor;
        this.jenis = jenis;
        this.waktuMasuk = waktuMasuk;
        this.waktuKeluar = null;
        this.biaya = 0.0;
    }

    public abstract double hitungBiaya(long durasiMenit);

    public String getPlatNomor() {
        return platNomor;
    }

    public void setPlatNomor(String platNomor) {
        this.platNomor = platNomor;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public LocalDateTime getWaktuMasuk() {
        return waktuMasuk;
    }

    public void setWaktuMasuk(LocalDateTime waktuMasuk) {
        this.waktuMasuk = waktuMasuk;
    }

    public LocalDateTime getWaktuKeluar() {
        return waktuKeluar;
    }

    public void setWaktuKeluar(LocalDateTime waktuKeluar) {
        this.waktuKeluar = waktuKeluar;
    }

    public double getBiaya() {
        return biaya;
    }

    public void setBiaya(double biaya) {
        this.biaya = biaya;
    }

    // Helper: hitung durasi dalam menit antara waktuMasuk dan waktuKeluar
    public long getDurasiMenit() {
        if (waktuKeluar == null) return 0;
        return java.time.Duration.between(waktuMasuk, waktuKeluar).toMinutes();
    }
}