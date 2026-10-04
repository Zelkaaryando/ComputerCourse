package com.mycompany.computercourse;

public class Paket {
    protected String nama;
    protected String tutor;
    protected int durasi;
    
    public static int totalPaketBerhasilDitambahkan = 0;
    
    public Paket(String nama, String tutor, int durasi) {
        this.nama = nama;
        this.tutor = tutor;
        this.durasi = durasi;
        totalPaketBerhasilDitambahkan++;
    }
    
    public String getNama() { return this.nama; }
    public int getDurasi() { return this.durasi; }
    
    public void tampilkanInfo() {
        System.out.printf("Judul: %-20s | Pengarang: %-15s | Tahun: %d%n",
                this.nama, this.tutor, this.durasi);
    }
    
    public void metodeBelajar() {
        System.out.println("Kursus dilakukan dengan pembelajaran dan arahan dari tutor.");
    }
}
