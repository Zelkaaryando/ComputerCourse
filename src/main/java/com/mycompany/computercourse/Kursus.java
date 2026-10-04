package com.mycompany.computercourse;

public class Kursus {
    private String nama;
    private String tutor;
    private int durasi;
    
    public static int totalKursusBerhasilDitambahkan = 0;
    
    public Kursus(String namaKursus, String tutorKursus, int durasiKursus) {
        this.nama = namaKursus;
        this.tutor = tutorKursus;
        this.durasi = durasiKursus;
        
        totalKursusBerhasilDitambahkan++;
    }
    
    public String getNama() {
        return this.nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public String getTutor() {
        return this.tutor;
    }
    
    public void setTutor(String tutor) {
        this.tutor = tutor;
    }
    
    public int getDurasi() {
        return this.durasi;
    }
    
    public void setDurasi(int durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        } else {
            System.out.println("Durasi kursus tidak valid");
        }
    }
    
    public void tampilkanInfoKursus() {
        System.out.printf("Judul: %-20s | Tutor: %-15s | Durasi: %d%n", nama, tutor, durasi);
        
    }
}
