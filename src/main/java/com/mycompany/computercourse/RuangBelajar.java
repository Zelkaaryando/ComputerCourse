package com.mycompany.computercourse;

public class RuangBelajar {
    private String namaKelas;
    private int kapasitasRuangan;
    
    public RuangBelajar(String namaKelas, int kapasitasRuangan) {
        this.namaKelas = namaKelas;
        this.kapasitasRuangan = kapasitasRuangan;
    }
    
    public void bukaRuangan() {
        System.out.println("-> [" + namaKelas + "] dibuka. Kapasitas: " + kapasitasRuangan + " Ruangan.");
    }
}
