package com.mycompany.computercourse;

public class KursusPpt extends Paket implements DapatSertifikat {
    private String jenisTemplate;
    
    public KursusPpt(String nama, String tutor, int durasi, String jenisTemplate) throws Exception {
        super(nama, tutor, durasi);
        if (jenisTemplate.isEmpty()) throw new Exception("Jenis template tidak boleh kosong");
        this.jenisTemplate = jenisTemplate;
    }
    
    @Override
    public String getInfoTeks() {
        return String.format("[KursusPpt]   Judul: %-15s | Tutor: %-10s | Durasi: %d | Template: %s%n",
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
    public void tampilkanSertifikat() {
        System.out.println("Sertifikat PPT: peserta dapat memperoleh sertifikat setelah menyelesaikan kursus.");
    }  
}