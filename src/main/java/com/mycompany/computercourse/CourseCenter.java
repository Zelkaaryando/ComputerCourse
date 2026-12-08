package com.mycompany.computercourse;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class CourseCenter {
    private String namaGedung;
    
    private RuangBelajar ruangBelajarUtama;
    
    private ArrayList<Paket> daftarPaket;
    private HashMap<String, Peserta> dataPeserta;
    
    public CourseCenter(String namaGedung) {
        this.namaGedung = namaGedung;
        
        this.ruangBelajarUtama = new RuangBelajar("Ruang Belajar Utama", 30);
        
        this.daftarPaket = new ArrayList<>();
        this.dataPeserta = new HashMap<>();
    }
    
    public String getNamaGedung() {
        return this.namaGedung;
    }
    
    public int getJumlahPeserta(){
        return this.dataPeserta.size();
    }
    
    public String getSemuaKoleksiTeks() {
        if (daftarPaket.isEmpty()) {
        return "Belum ada koleksi yang tersimpan di perpustakaan.";
    }
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < daftarPaket.size(); i++) {
        sb.append(i + 1).append(". ")
          .append(daftarPaket.get(i).getInfoTeks())
          .append("\n");
    }
    return sb.toString();
}

// Pencarian real-time (Live Search) untuk KeyEvent di GUI
public String cariKoleksiLiveTeks(String kataKunci) {
    if (kataKunci == null || kataKunci.trim().isEmpty()) {
        return getSemuaKoleksiTeks();
    }
    StringBuilder sb = new StringBuilder();
    int nomor = 1;
    for (Paket k : daftarPaket) {
        if (k.getNama().toLowerCase().contains(kataKunci.trim().toLowerCase())) {
            sb.append(nomor++).append(". ")
              .append(k.getInfoTeks())
              .append("\n");
        }
    }
    if (sb.length() == 0) {
        return "Tidak ada koleksi yang cocok dengan kata kunci: \"" + kataKunci + "\"";
    }
    return sb.toString();
}
    
    
    public void simpanDataKeFile() {
        try {
            FileOutputStream fileKeluar = new FileOutputStream("data_coursecenter.dat");
            ObjectOutputStream mesinPembeku = new ObjectOutputStream(fileKeluar);

            // Kita bisa langsung membekukan seluruh struktur ArrayList & HashMap sekaligus
            mesinPembeku.writeObject (this.daftarPaket);
            mesinPembeku.writeObject (this.dataPeserta);

            mesinPembeku.close();
            System.out.println("-> [SYSTEM LOG] Seluruh data berhasil disimpan (Serialization) ke dalam Harddisk!");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal menyimpan data: " + e.getMessage ());
        }
    }
    
    @SuppressWarnings ("unchecked")
    public void muatDataDariFile() {
        try {
            File cekFile = new File ("data_coursecenter.dat");
            if (!cekFile.exists()) return; // Jika file belum ada (baru pertama kali buka), batalkan proses

            FileInputStream fileMasuk = new FileInputStream (cekFile);
            ObjectInputStream mesinPembangkit = new ObjectInputStream (fileMasuk);

            //Merakit kembali (Deserialize) byte menjadi bentuk ArrayList & HashMap
            this.daftarPaket = (ArrayList<Paket>) mesinPembangkit.readObject();
            this.dataPeserta = (HashMap<String, Peserta>) mesinPembangkit.readObject () ;

            // Mengembalikan nilai static karena variabel static tidak ikut di-serialize
            Paket.totalPaketBerhasilDitambahkan = this.daftarPaket.size () ;
            mesinPembangkit.close ();
            System.out.println("-> [SYSTEM LOG] Data sistem berhasil dimuat ulang dari penyimpanan.");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        }
    }
    
    public void bacaLogTransaksi() {
        System.out.println("\n--- Riwayat Log Transaksi ---");
        try {
            File fileLog = new File ("log_transaksi.txt");
            if (!fileLog.exists()) {
                System.out.println("Belum ada log transaksi perpustakaan.");
                return;
            }
            
            // Menggunakan Scanner untuk membaca teks di dalam file, baris demi baris
            Scanner mesinBaca = new Scanner (fileLog);
            while (mesinBaca.hasNextLine()){
                System.out.println (mesinBaca.nextLine ());
            }
            mesinBaca.close();
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log.");
        }
    }

    
    public void bukaCourseCenter() {
        System.out.println("\n*** Menginisialisasi sistem " + this.namaGedung + " ***");
        ruangBelajarUtama.bukaRuangan();
    }
    
    public void tambahPaket(Paket p) {
        daftarPaket.add(p);
        System.out.println("Berhasil ! Paket telah ditambahkan. (Total Paket: " + daftarPaket.size() + ")");
    }
    
    public void tambahPeserta(Peserta p) {
        dataPeserta.put(p.getId(), p);
        System.out.println("Berhasil menambahkan Pesertas!");
    }
    
    public void lihatSemuaPaket() {
        if (daftarPaket.isEmpty()) {
            System.out.println("Belum ada paket yang ditambahkan.");
            return;
        }
        for (int i = 0; i < daftarPaket.size(); i++) {
            System.out.print((i +1) + ". ");
            daftarPaket.get(i).getInfoTeks();
        }
    }
    
    public void cariPaket(String nama) throws PaketTidakDitemukanException {
        System.out.println("Mencari Paket dengan Nama: " + nama);
        boolean ditemukan = false;
        for (Paket p : daftarPaket) {
            if (p.getNama().equalsIgnoreCase(nama)) {
                p.getInfoTeks();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new PaketTidakDitemukanException("Gagal: Paket dengan nama '" + nama + "' tidak terdaftar.");
        }
    }
    
    public void cariPeserta(String id) {
        if (dataPeserta.containsKey(id)) {
            System.out.println("Ditemukan! Nama: " + dataPeserta.get(id).getNama());
        } else {
            System.out.println("Peserta dengan ID tersebut tida terdaftar.");
        }
    }
    
    public void lihatSemuaPeserta() {
        System.out.println("Total Peserta Terdaftar: " + dataPeserta.size());
        for (Peserta p : dataPeserta.values()) {
            System.out.println("- NPM: " + p.getId() + " | Nama: " + p.getNama());
        }
    }
    
    public Peserta getPeserta(String id) { return dataPeserta.get(id); }
    public Paket getPaketInt(int index) { return daftarPaket.get(index); }
    public int getJumlahPaket() { return daftarPaket.size(); }


    public void setNamaGedung(String namaGedung) {
        this.namaGedung = namaGedung;
    }

    public boolean isidTerdaftar(String id) {
        return dataPeserta.containsKey(id);
    }

    public ArrayList<Paket> getDaftarPaket() {
        return this.daftarPaket;
    }

    public ArrayList<Peserta> getDaftarPeserta() {
        return new ArrayList<>(this.dataPeserta.values());
    }

    public void hapusKoleksi(int index) {
        if (index < 0 || index >= daftarPaket.size()) {
            throw new IndexOutOfBoundsException("Indeks koleksi tidak valid.");
        }
        daftarPaket.remove(index);
        Paket.totalPaketBerhasilDitambahkan = daftarPaket.size();
    }

    // Mengembalikan objek Koleksi atau melempar Custom Exception
    public Paket cariKoleksiObjek(String nama) throws PaketTidakDitemukanException {
        for (Paket p : daftarPaket) {
            if (p.getNama().equalsIgnoreCase(nama.trim())) {
                return p;
            }
        }
        throw new PaketTidakDitemukanException(
                "Koleksi dengan judul '" + nama + "' tidak terdaftar di sistem.");
    }

    // Membaca isi log_transaksi.txt ke dalam String untuk TextArea GUI
    public String bacaLogTransaksiTeks() {
        File fileLog = new File("log_transaksi.txt");
        if (!fileLog.exists()) {
            return "Belum ada catatan transaksi pada log_transaksi.txt.";
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner mesinBaca = new Scanner(fileLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca file log: " + e.getMessage();
        }
        return sb.toString();
    }
}
