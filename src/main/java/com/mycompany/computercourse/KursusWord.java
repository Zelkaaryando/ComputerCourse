package com.mycompany.computercourse;

public class KursusWord extends Paket implements DapatPraktik {
    private int jumlahMateri;
    
    public KursusWord(String nama, String tutor, int durasi, int jumlahMateri) throws Exception {
        super(nama, tutor, durasi);
        if (jumlahMateri <= 0) throw new Exception("jumlahMateri tidak valid (tidak boleh nol atau negatif");

        this.jumlahMateri = jumlahMateri;
    }
    
    @Override
    public String getInfoTeks() {
        return String.format("Kursus Word] Nama: %-15s | tutor: %-10s | Durasi: %d | Materi: %d Mat%n",
                          this.nama, this.tutor, this.durasi, this.jumlahMateri);
    }
    @Override
    public void metodeBelajar() {
        System.out.println(" Kursus Word dilakukan dengan praktik menggunakan Microsoft Word atau Google Docs");
    }
    
    @Override
    public void tampilkanMateri() {
        System.out.println("Materi Word: membuat dokumen, mengatur format teks, dan membuat tabel.");
    }

    @Override
    public void lakukanPraktik() {
        System.out.println("Praktik Word: peserta membuat dokumen bersama tutor.");
    }
}