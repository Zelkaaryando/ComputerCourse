package com.mycompany.computercourse.model;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

/**
 * Mengelola paket kursus {@link Paket}, data peserta {@link Peserta},
 * aturan validasi pendaftaran, pencatatan transaksi, serta penyimpanan data
 * persisten berbasis File I/O.
 *
 * @author Tim ComputerCourse
 * @version 1.0
 */
public class CourseCenter {
    
    /**
     * Memvalidasi aturan bisnis peminjaman dan mencatat log transaksi ke berkas teks.
     *
     * @param npm           NPM anggota terdaftar
     * @param indexKoleksi  indeks koleksi yang dipinjam
     * @param tanggalPinjam tanggal peminjaman
     * @return ringkasan struk peminjaman untuk ditampilkan pada antarmuka
     * @throws IOException              jika gagal menulis log ke berkas teks
     * @throws IllegalArgumentException jika anggota tidak ditemukan atau parameter kosong
     * @throws IllegalStateException    jika koleksi berstatus tidak tersedia untuk dipinjam
     */

    
    private static final String DEFAULT_FILE_DATABASE = "data_perpustakaan.dat";
    private static final String DEFAULT_FILE_LOG = TransaksiPendaftaran.DEFAULT_FILE_LOG;
    private static final int RATING_MINIMAL = 1;
    private static final int RATING_MAKSIMAL = 5;
    private static final int PANJANG_MINIMAL_NAMA_GEDUNG = 3;
    
    private String namaGedung;
    private final String fileDatabase;
    private final String fileLog;
    private RuangBelajar ruangBelajarUtama;
    private ArrayList<Paket> daftarPaket;
    private HashMap<String, Peserta> dataPeserta;
    
    public CourseCenter(String namaGedung) {
        this(namaGedung, DEFAULT_FILE_DATABASE, DEFAULT_FILE_LOG);
    }
    
    public CourseCenter(String namaGedung, String fileDatabase, String fileLog) {
        this.namaGedung = namaGedung;
        this.fileDatabase = fileDatabase;
        this.fileLog = fileLog;
        this.ruangBelajarUtama = new RuangBelajar("Ruang Belajar Utama", 30);
        this.daftarPaket = new ArrayList<>();
        this.dataPeserta = new HashMap<>();
    }
    
    public String getNamaGedung() {
        return this.namaGedung;
    }
    
    public void setNamaGedung(String namaGedung) {
        if (namaGedung == null || namaGedung.trim().length() < PANJANG_MINIMAL_NAMA_GEDUNG) {
            throw new IllegalArgumentException("Nama Gedung minimal " + PANJANG_MINIMAL_NAMA_GEDUNG + " karakter.");
        }
        this.namaGedung = namaGedung.trim();
    }
    
    public int getJumlahPaket() {
        // Sengaja dibiarkan seperti Materi 14 untuk dideteksi pada Tahap 6 (Debugging)
        return dataPeserta.size();
    }


    public int getJumlahAnggota() {
        return this.dataPeserta.size();
    }


    public boolean isNpmTerdaftar(String id) {
        return dataPeserta.containsKey(id);
    }


    public Peserta getPeserta(String id) {
        return dataPeserta.get(id);
    }


    public Paket getPaketInt(int index) {
        if (index < 0 || index >= daftarPaket.size()) {
            throw new IndexOutOfBoundsException("Indeks Paket tidak valid.");
        }
        return daftarPaket.get(index);
    }


    public List<Paket> getDaftarPaket() {
        return Collections.unmodifiableList(this.daftarPaket);
    }


    public List<Peserta> getDaftarPeserta() {
        return Collections.unmodifiableList(new ArrayList<>(this.dataPeserta.values()));
    }


    public void tambahPaket(Paket paketBaru) {
        if (paketBaru == null) {
            throw new IllegalArgumentException("Objek paket tidak boleh null.");
        }
        daftarPaket.add(paketBaru);
    }


    public void tambahPeserta(Peserta pesertaBaru) {
        if (pesertaBaru == null) {
            throw new IllegalArgumentException("Objek peserta tidak boleh null.");
        }
        if (dataPeserta.containsKey(pesertaBaru.getId())) {
            throw new IllegalArgumentException(
                    "ID " + pesertaBaru.getId() + " sudah terdaftar (duplikasi ditolak).");
        }
        dataPeserta.put(pesertaBaru.getId(), pesertaBaru);
    }


    public void hapusPaket(int index) {
        if (index < 0 || index >= daftarPaket.size()) {
            throw new IndexOutOfBoundsException("Indeks paket tidak valid.");
        }
        daftarPaket.remove(index);
        Paket.totalPaketBerhasilDitambahkan = daftarPaket.size();
    }


    public Paket cariPaketObjek(String nama) throws PaketTidakDitemukanException {
        if (nama == null || nama.isBlank()) {
            throw new PaketTidakDitemukanException("Judul pencarian tidak boleh kosong.");
        }
        for (Paket p : daftarPaket) {
            if (p.getNama().equalsIgnoreCase(nama.trim())) {
                return p;
            }
        }
        throw new PaketTidakDitemukanException(
                "Paket dengan judul '" + nama + "' tidak terdaftar di sistem.");
    }


    public boolean apakahDapatSertifikat(int index) {
        return getPaketInt(index) instanceof DapatSertifikat;
    }


    public void beriRatingPaket(int index, int bintang) {
        if (bintang < RATING_MINIMAL || bintang > RATING_MAKSIMAL) {
            throw new IllegalArgumentException(
                    "Rating harus bernilai antara " + RATING_MINIMAL + " hingga " + RATING_MAKSIMAL + ".");
        }
        Paket target = getPaketInt(index);
        if (!(target instanceof DapatSertifikat)) {
            throw new IllegalStateException(
                    "Paket \"" + target.getNama() + "\" tidak menerapkan kontrak DapatSertifikat.");
        }
        ((DapatSertifikat) target).tampilkanSertifikat(bintang);
    }


    public String prosesPendaftaran(String id, int indexPaket, LocalDate tanggalDaftar) throws IOException {
        if (id == null || id.isBlank() || tanggalDaftar == null) {
            throw new IllegalArgumentException("ID pendaftar dan tanggal daftar wajib diisi.");
        }
        Peserta pendaftar = dataPeserta.get(id.trim());
        if (pendaftar == null) {
            throw new IllegalArgumentException(
                    "ID \"" + id + "\" belum terdaftar. Daftarkan di tab Manajemen Anggota terlebih dahulu.");
        }
        Paket item = getPaketInt(indexPaket);
        if (!item.isTersedia()) {
            throw new IllegalStateException(
                    "Paket \"" + item.getNama() + "\" berstatus tidak tersedia untuk didaftar.");
        }
        return TransaksiPendaftaran.catatTransaksi(pendaftar, item, tanggalDaftar, fileLog);
    }


    public void simpanDataKeFile() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileDatabase))) {
            oos.writeObject(this.daftarPaket);
            oos.writeObject(this.dataPeserta);
        }
    }


    @SuppressWarnings("unchecked")
    public void muatDataDariFile() throws IOException, ClassNotFoundException {
        File fileDb = new File(fileDatabase);
        if (!fileDb.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileDb))) {
            this.daftarPaket = (ArrayList<Paket>) ois.readObject();
            this.dataPeserta = (HashMap<String, Peserta>) ois.readObject();
            Paket.totalPaketBerhasilDitambahkan = this.daftarPaket.size();
        }
    }


    public String bacaLogTransaksiTeks() {
        File berkasLog = new File(fileLog);
        if (!berkasLog.exists()) {
            return "Belum ada catatan transaksi pada " + fileLog + ".";
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner mesinBaca = new Scanner(berkasLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca file log: " + e.getMessage();
        }
        return sb.toString();
    }
    
}