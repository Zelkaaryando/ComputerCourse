package com.mycompany.computercourse;

public class KursusPpt extends Paket {
    private String jenisTemplate;
    
    public KursusPpt(String nama, String tutor, int durasi, String jenisTemplate) {
        super(nama, tutor, durasi);
        this.jenisTemplate = jenisTemplate;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.printf("[KursusPpt]   Judul: %-15s | Tutor: %-10s | Durasi: %d | Template: %s%n",
                this.nama, this.tutor, this.durasi, this.jenisTemplate);
    }
    
    @Override
    public void metodeBelajar() {
        System.out.println("-> Kursus ppt dilakukan dengan praktik membuat dan mendesain slide PPT bersama tutor.");
    }
    
}