package com.mycompany.computercourse;

public class KursusWord extends Paket {
    private int jumlahMateri;
    
    public KursusWord(String nama, String tutor, int durasi, int jumlahMateri){
        super(nama, tutor, durasi);
        this.jumlahMateri = jumlahMateri;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.printf("Kursus Word] Nama: %-15s | tutor: %-10s | Durasi: %d | Materi: %d Mat%n",
                          this.nama, this.tutor, this.durasi, this.jumlahMateri);
    }
    @Override
    public void metodeBelajar() {
        System.out.println(" Kursus Word dilakukan dengan praktik menggunakan Microsoft Word atau Google Docs");
    }
}