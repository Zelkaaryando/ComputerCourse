package com.mycompany.computercourse.test;

import com.mycompany.computercourse.model.*;
import java.io.File;
import java.time.LocalDate;
import java.util.List;

public class ModelTest {

    public static void main(String[] args) {
        System.out.println("=== MENJALANKAN UNIT & INTEGRATION TEST COMPUTERCOURSE ===");

        // TC-01 (Positive): Pembuatan objek KursusWord valid
        try {
            KursusWord word = new KursusWord("Dasar Word", "Budi Santoso", 60, 15);
            assert "Dasar Word".equals(word.getNama()) : "Nama tidak sesuai";
            System.out.println("[PASS] TC-01: Pembuatan objek KursusWord valid.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-01: " + e.getMessage());
        }

        // TC-02 (Negative): Menolak durasi di luar batas valid
        try {
            new KursusWord("Kursus Tidak Valid", "Anonim", -5, 10);
            System.out.println("[FAIL] TC-02: Seharusnya melempar IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-02: Durasi tidak valid ditolak -> " + e.getMessage());
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-02: " + e.getMessage());
        }

        // TC-03 (Negative): Menolak jenis template KursusPpt kosong
        try {
            new KursusPpt("Presentasi Efektif", "Tim Pengajar", 10, "   ");
            System.out.println("[FAIL] TC-03: Seharusnya menolak jenis template kosong.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-03: Validasi KursusPpt tepat -> " + e.getMessage());
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-03: " + e.getMessage());
        }

        // TC-04 (Negative & Encapsulation): Daftar paket read-only & jumlah paket akurat
        try {
            CourseCenter center = new CourseCenter("Uji Enkapsulasi", "test_db.dat", "test_log.txt");
            center.tambahPaket(new KursusExcel("Excel Dasar", "Tim Kursus", 90, 120));
            assert center.getDaftarPaket().size() == 1 : "Jumlah paket pada daftar seharusnya 1";
            List<Paket> readOnly = center.getDaftarPaket();
            readOnly.clear();
            System.out.println("[FAIL] TC-04: Seharusnya melempar UnsupportedOperationException.");
        } catch (UnsupportedOperationException e) {
            System.out.println("[PASS] TC-04: Enkapsulasi unmodifiableList pada getDaftarPaket() valid.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-04: " + e.getMessage());
        }

        // TC-05 (Negative): Penolakan duplikasi ID Peserta di CourseCenter
        try {
            CourseCenter center = new CourseCenter("Uji Peserta", "test_db.dat", "test_log.txt");
            center.tambahPeserta(new Peserta("2417051040", "Budi Santoso", "budi@unila.ac.id"));
            center.tambahPeserta(new Peserta("2417051040", "Budi Kedua", "budi2@unila.ac.id"));
            System.out.println("[FAIL] TC-05: Seharusnya menolak duplikasi ID peserta.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-05: Duplikasi ID peserta ditolak di CourseCenter.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-05: " + e.getMessage());
        }

        // TC-06 (Integration): Persistensi File I/O (.dat dan log .txt)
        String fileDbUji = "test_computercourse.dat";
        String fileLogUji = "test_log.txt";
        try {
            CourseCenter centerSimpan = new CourseCenter("Uji I/O", fileDbUji, fileLogUji);
            centerSimpan.tambahPaket(new KursusWord("Uji File I/O", "Unila", 120, 12));
            centerSimpan.tambahPeserta(new Peserta("2417051065", "Maulana", "maulana@unila.ac.id"));
            centerSimpan.prosesPendaftaran("2417051065", 0, LocalDate.now());
            centerSimpan.simpanDataKeFile();

            CourseCenter centerMuat = new CourseCenter("Uji I/O", fileDbUji, fileLogUji);
            centerMuat.muatDataDariFile();
            Paket ditemukan = centerMuat.cariPaketObjek("Uji File I/O");
            assert ditemukan != null && centerMuat.getDaftarPaket().size() == 1 : "Paket gagal dimuat";
            assert centerMuat.getJumlahAnggota() == 1 : "Peserta gagal dimuat";
            assert centerMuat.bacaLogTransaksiTeks().contains("2417051065") : "Log transaksi tidak tercatat";
            System.out.println("[PASS] TC-06: Integrasi File I/O (.dat & .txt) berhasil.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-06: " + e.getMessage());
        } finally {
            new File(fileDbUji).delete();
            new File(fileLogUji).delete();
        }
    }
}