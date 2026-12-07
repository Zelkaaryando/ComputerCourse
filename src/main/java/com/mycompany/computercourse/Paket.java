package com.mycompany.computercourse;

import java.io.Serializable;

public abstract class Paket implements Serializable {
    private static final long  seriaVersionUID = 1L;
    
    protected String nama;
    protected String tutor;
    protected int durasi;
    
    public static int totalPaketBerhasilDitambahkan = 0;
    
    public Paket(String nama, String tutor, int durasi) throws Exception {
        if (durasi <=0) {
            throw new Exception("Durasi tidak valid (tidak boleh nol atau negatif");
        }
        this.nama = nama;
        this.tutor = tutor;
        this.durasi = durasi;
        totalPaketBerhasilDitambahkan++;
    }
    
    public String getNama() { return this.nama; }
    public int getDurasi() { return this.durasi; }
    
    public String getInfoTeks() {
        return String.format("Judul: %-20s | Pengarang: %-15s | Tahun: %d%n",
                this.nama, this.tutor, this.durasi);
    }
    
    public void metodeBelajar() {
        System.out.println("Kursus dilakukan dengan pembelajaran dan arahan dari tutor.");
    }
    
    public abstract void tampilkanMateri();
}
