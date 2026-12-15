package com.mycompany.computercourse.model;

public class KursusPpt extends Paket implements DapatPraktik, DapatSertifikat {
     private static final long serialVersionUID = 1L;
     
    private String jenisTemplate;
    
    public KursusPpt(String nama, String tutor, int durasi, String jenisTemplate) throws Exception {
        super(nama, tutor, durasi);
        if (jenisTemplate == null || jenisTemplate.isBlank()) {
            throw new Exception("Jenis template tidak boleh kosong");
        }
        this.jenisTemplate = jenisTemplate;
    }
    
    @Override
    public String getInfoTeks() {
        return String.format("[KursusPpt]   Judul: %-15s | Tutor: %-10s | Durasi: %d | Template: %s%n",
                this.nama, this.tutor, this.durasi, this.jenisTemplate);
    }
    @Override 
    public void tampilkanInfo() {
        System.out.printf("[Kursus PPT] nama: %-15s | Tutor: %-10s | Durasi: %d | Materi: %d Mat%i",
                          this.nama, this.tutor, this.durasi, this.jenisTemplate);
    }
    @Override
    public void metodeBelajar() {
        System.out.println("-> Kursus ppt dilakukan dengan praktik membuat dan mendesain slide PPT bersama tutor.");
    }
    
    @Override
    public void tampilkanMateri() {
        System.out.println("Materi PPT: desain slide, animasi, transisi, dan presentasi.");
    }
    
    @Override
    public void lakukanPraktik() {
        System.out.println("Praktik Word: peserta membuat dokumen bersama tutor.");
    }

    @Override
    public void tampilkanSertifikat(int bintang) {
        System.out.println("Sertifikat PPT: peserta dapat memperoleh sertifikat setelah menyelesaikan kursus.");
    }  
}