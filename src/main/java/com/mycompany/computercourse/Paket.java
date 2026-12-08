package com.mycompany.computercourse;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Paket implements Serializable {
    private static final long  seriaVersionUID = 1L;
    
    protected String nama;
    protected String tutor;
    protected int durasi;
    
    protected String kategori = "Umum";
    protected LocalDate tanggalMasuk;
    protected String deskripsi = "-";
    protected boolean tersedia = true;
    
    public static int totalPaketBerhasilDitambahkan = 0;
    
    public Paket(String nama, String tutor, int durasi) throws Exception {
        if (durasi <=0) {
            throw new Exception("Durasi tidak valid (tidak boleh nol atau negatif");
        }
        this.nama = nama;
        this.tutor = tutor;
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
        System.out.printf("Judul: %-20s | Pengarang/Penerbit: %-15s | Tahun: %d%n",
                this.nama, this.tutor, this.durasi);
    }
    
    public String getInfoTeks() {
        return String.format("Judul: %-20s | Pengarang: %-15s | Tahun: %d%n",
                this.nama, this.tutor, this.durasi);
    }
    
    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = tersedia ? "Tersedia untuk dipinjam" : "Tidak tersedia / Referensi";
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
