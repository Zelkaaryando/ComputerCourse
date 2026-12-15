package com.mycompany.computercourse.model;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Paket implements Serializable {
    private static final long  seriaVersionUID = 1L;
    
    public static final int DURASI_KURSUS_MINIMAL = 45;
    public static final int DURASI_KURSUS_MAKSIMAL = 180;
    
    protected String nama;
    protected String tutor;
    protected int durasi;
    
    protected String kategori = "Umum";
    protected LocalDate tanggalMasuk;
    protected String deskripsi = "-";
    protected boolean tersedia = true;
    
    public static int totalPaketBerhasilDitambahkan = 0;
    
    public Paket(String nama, String tutor, int durasi) {
        if (nama == null || nama.isBlank()) { 
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
        if (tutor == null || tutor.isBlank()) {
            throw new IllegalArgumentException("Tutor tidak boleh kosong");
        }
        if (durasi < DURASI_KURSUS_MINIMAL || durasi > DURASI_KURSUS_MAKSIMAL) {
            throw new IllegalArgumentException("Durasi harus berada di antara " + DURASI_KURSUS_MINIMAL + " dan " + DURASI_KURSUS_MAKSIMAL + "!");
        }
        this.nama = nama.trim();
        this.tutor = tutor.trim();
        this.durasi = durasi;
        totalPaketBerhasilDitambahkan++;
    }
    
    public String getNama() { return this.nama; }
    public String getTutor() { return this.tutor; }
    public int getDurasi() { return this.durasi; }
    
    public String getKategori() { return (kategori == null) ? "Umum" : kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public void setTanggalMasuk(LocalDate tanggalMasuk) { this.tanggalMasuk = tanggalMasuk; }

    public String getDeskripsi() { return (deskripsi == null || deskripsi.isBlank()) ? "-" : deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }
    
    public void tampilkanInfo() {
        System.out.printf("Nama: %-20s | Tutor: %-15s | Durasi: %d%n",
                this.nama, this.tutor, this.durasi);
    }
    
    public String getInfoTeks() {
        return String.format("Nama: %-20s | Judul: %-15s | Durasi: %d%n",
                this.nama, this.tutor, this.durasi);
    }
    
    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = tersedia ? "Tersedia untuk didaftar" : "Tidak tersedia ";
        return getInfoTeks()
                + "\nKategori    : " + getKategori()
                + "\nTanggal Masuk: " + tgl
                + "\nStatus      : " + status
                + "\nDeskripsi    : " + getDeskripsi();
    }
    
    public void metodeBelajar() {
        System.out.println("Kursus dilakukan dengan pembelajaran dan arahan dari tutor.");
    }
    
    public abstract void tampilkanMateri();
}
