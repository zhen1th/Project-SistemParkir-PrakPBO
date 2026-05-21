/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDateTime;

public class Motor extends Vehicle {

  
    private static final int TARIF_JAM_PERTAMA = 3000;
    private static final int TARIF_JAM_BERIKUTNYA = 1500;

    public Motor(String platNomor, LocalDateTime waktuMasuk) {
        super(platNomor, "Motor", waktuMasuk);
    }

    @Override
    public double hitungBiaya(long durasiMenit) {
        if (durasiMenit <= 0) return 0;
        
        long jam = (long) Math.ceil(durasiMenit / 60.0);
        
        if (jam == 0) return TARIF_JAM_PERTAMA;
        
        double total = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;
        return total;
    }
}
