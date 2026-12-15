package com.mycompany.computercourse.model;

public class KursusExcel extends Paket implements DapatPraktik, DapatSertifikat {
    private int jumlahRumus;
    
    public KursusExcel(String nama, String tutor, int durasi, int jumlahRumus) throws Exception {
        super(nama, tutor, durasi);
        if (jumlahRumus <= 0) {
            throw new IllegalArgumentException("Jumlah rumus tidak boleh nol f");
        }
        this.jumlahRumus = jumlahRumus;
    }
    
    @Override
    public String getInfoTeks() {
        return String.format("Kursus Excel] Nama: %-15s | tutor: %-10s | Durasi: %d | Rumus: %d Rum%n",
                          this.nama, this.tutor, this.durasi, this.jumlahRumus);
    }
    @Override 
    public void tampilkanInfo() {
        System.out.printf("[Kursus Excel] nama: %-15s | Tutor: %-10s | Durasi: %d | Materi: %d Mat%i",
                          this.nama, this.tutor, this.durasi, this.jumlahRumus);
    }
    @Override
    public void metodeBelajar() {
        System.out.println(" Kursus Excel dilakukan dengan praktik menggunakan spreadsheet atau excel");
    }
    
    @Override
    public void tampilkanMateri() {
        System.out.println("Materi Excel: rumus dasar, fungsi statistik, dan pengolahan data.");
    }

    @Override
    public void lakukanPraktik() {
        System.out.println("Praktik Excel: peserta mengolah data dan menggunakan rumus.");
    }

    @Override
    public void tampilkanSertifikat(int bintang) {
        System.out.println("Sertifikat Excel: peserta dapat memperoleh sertifikat setelah menyelesaikan kursus.");
    }
}
