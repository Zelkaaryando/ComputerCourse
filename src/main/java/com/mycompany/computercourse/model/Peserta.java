package com.mycompany.computercourse.model;

import java.io.Serializable;

public class Peserta implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public static final String POLA_ID = "\\d{10}";
    public static final String POLA_EMAIL = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
    private static final int PANJANG_MINIMAL_NAMA = 3;
    
    private String id;
    private String nama;
    private String email;
    
    public Peserta(String id, String nama) {
        validasiIdDanNama(id, nama);
        this.id = id.trim();
        this.nama =nama.trim();
        this.email = "-";
    }
    
    public Peserta(String id, String nama, String email) {
        validasiIdDanNama(id, nama);
        if (email == null || !email.trim().matches(POLA_EMAIL)) {
            throw new IllegalArgumentException("Format email tidak valid (contoh: nama@unila.ac.id).");
        }
        this.id = id.trim();
        this.nama = nama.trim();
        this.email = email.trim();
    }
    
    private void validasiIdDanNama(String id, String nama) {
        if (id == null || !id.trim().matches(POLA_ID)) {
            throw new IllegalArgumentException("ID harus terdiri dari 10 digit angka.");
        }
        if (nama == null || nama.trim().length() < PANJANG_MINIMAL_NAMA) {
            throw new IllegalArgumentException("Nama Lengkap minimal " + PANJANG_MINIMAL_NAMA + " karakter.");
        }
    }
    
    public String getId() { return id; }
    public String getNama() { return nama;}
    public String getEmail() { return (email ==null || email.isBlank()) ? "-" : email; }
}
