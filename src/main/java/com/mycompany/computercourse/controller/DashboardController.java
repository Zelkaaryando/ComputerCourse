package com.mycompany.computercourse.controller;

import com.mycompany.computercourse.model.*;
import com.mycompany.computercourse.view.DialogHelper;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;


public class DashboardController {
    
    private static final String STYLE_ERROR_BORDER = "-fx-border-color: #dc2626;";
    private static final int PANJANG_MINIMAL_TEKS = 3;
    private static final List<String> DAFTAR_KATEGORI =
            List.of("Dasar", "Menengah", "Lanjutan",
                "Administrasi", "Pengolahan Data", "Presentasi");

    private CourseCenter center;
    private Runnable onLogoutCallback;

    // Menyimpan indeks asli agar ListView tetap akurat saat difilter Live Search
    private final List<Integer> indeksTampil = new ArrayList<>();

    // --- TOP & BOTTOM ---
    @FXML private Label lblJudulCenter;
    @FXML private Label lblPetugasAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

    // --- TAB 1: PAKET ---
    @FXML private ToggleGroup tgJenisPaket;
    @FXML private RadioButton rbExcel;
    @FXML private RadioButton rbWord;
    @FXML private RadioButton rbPpt;

    @FXML private TextField tfNama;
    @FXML private Label lblErrorNama;
    @FXML private TextField tfTutor;
    @FXML private Label lblErrorTutor;
    @FXML private ComboBox<String> cbKategori;
    @FXML private Label lblErrorKategori;
    @FXML private TextField tfDurasi;
    @FXML private Label lblErrorDurasi;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private Label lblErrorTanggal;
    @FXML private Label lblKhusus;
    @FXML private TextField tfKhusus;
    @FXML private Label lblErrorKhusus;
    @FXML private TextArea taDeskripsi;
    @FXML private CheckBox chkTersedia;

    @FXML private TextField tfCariPaket;
    @FXML private ListView<String> lvPaket;

    // --- TAB 2: PESERTA ---
    @FXML private TextField tfId;
    @FXML private Label lblErrorId;
    @FXML private TextField tfNamaPeserta;
    @FXML private Label lblErrorNamaPeserta;
    @FXML private TextField tfEmail;
    @FXML private Label lblErrorEmail;
    @FXML private CheckBox chkSetujuAturan;
    @FXML private Label lblErrorSetuju;
    @FXML private ListView<String> lvPeserta;

    // --- TAB 3: PENDAFTARAN & LOG ---
    @FXML private TextField tfIdDaftar;
    @FXML private ComboBox<String> cbPilihPaket;
    @FXML private DatePicker dpTanggalDaftar;
    @FXML private TextArea taLogTransaksi;

    // Dipanggil otomatis oleh FXMLLoader setelah injeksi @FXML selesai
    @FXML
    public void initialize() {
        cbKategori.getItems().addAll(DAFTAR_KATEGORI);
        dpTanggalMasuk.setValue(LocalDate.now());
        dpTanggalDaftar.setValue(LocalDate.now());
    }

    // Dipanggil dari CourseApp setelah FXMLLoader.load() selesai
    public void initData(CourseCenter center, String namaPetugas, Runnable onLogout) {
        this.center = center;
        this.onLogoutCallback = onLogout;

        lblJudulCenter.setText(center.getNamaGedung().toUpperCase());
        lblPetugasAktif.setText("Petugas: " + namaPetugas);
        refreshSemuaTampilan();
    }

    // =====================================================================
    // TAB 1: PAKET
    // =====================================================================

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        if (rbExcel.isSelected()) {
            lblKhusus.setText("Jumlah Rumus:");
            tfKhusus.setPromptText("Contoh: 350");
        } else if (rbWord.isSelected()) {
            lblKhusus.setText("Jumlah Materi:");
            tfKhusus.setPromptText("Contoh: 15");
        } else {
            lblKhusus.setText("Jenis Template:");
            tfKhusus.setPromptText("Contoh: Modern Minimalist");
        }
        lblErrorKhusus.setText("");
        tfKhusus.setStyle("");
    }
    
    @FXML
    private void handleAksiPaket(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnTambahPaket".equals(sumber.getId())) {
            prosesTambahPaket();
        } else if ("btnResetPaket".equals(sumber.getId())) {
            resetFormPaket();
            lblStatusBar.setText("Form paket dibersihkan.");
        }
    }
    
    @FXML
    private void handleKeyFormPaket(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahPaket();
        }
    }


    private void prosesTambahPaket() {
    if (!validasiInputPaket()) {
        return;
    }
    try {
        Paket paketBaru = buatPaketDariForm();
        String namaTersimpan = paketBaru.getNama();

        center.tambahPaket(paketBaru);
        resetFormPaket();
        refreshSemuaTampilan();

        lblStatusBar.setText("Paket \"" + namaTersimpan + "\" berhasil ditambahkan.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                "Paket berhasil ditambahkan ke " + center.getNamaGedung() + ".");
    } catch (NumberFormatException e) {
        setErrorField(tfDurasi, lblErrorDurasi, "Pastikan durasi & nilai numerik berupa angka bulat.");
        DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                "NumberFormatException Terdeteksi",
                "Kolom Durasi / Jumlah rumus hanya boleh diisi angka bulat.");
    } catch (IllegalArgumentException e) {
        setErrorField(tfDurasi, lblErrorDurasi, e.getMessage());
        DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                "Data Tidak Memenuhi Ketentuan", e.getMessage());
    } catch (Exception e) {
        DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Membuat Paket",
                "Terjadi Kesalahan", e.getMessage());
    }
}


    private boolean validasiInputPaket() {
        bersihkanErrorPaket();
        boolean isValid = true;


        String judul = tfNama.getText().trim();
        if (judul.isEmpty()) {
            setErrorField(tfNama, lblErrorNama, "Nama wajib diisi.");
            isValid = false;
        } else if (judul.length() < PANJANG_MINIMAL_TEKS) {
            setErrorField(tfNama, lblErrorNama,
                    "Nama minimal terdiri dari " + PANJANG_MINIMAL_TEKS + " karakter.");
            isValid = false;
        }


        if (tfTutor.getText().trim().isEmpty()) {
            setErrorField(tfTutor, lblErrorTutor, "Tutor wajib diisi.");
            isValid = false;
        }


        if (cbKategori.getValue() == null) {
            cbKategori.setStyle(STYLE_ERROR_BORDER);
            lblErrorKategori.setText("Silakan pilih salah satu kategori.");
            isValid = false;
        }


        LocalDate tanggalMasuk = dpTanggalMasuk.getValue();
        if (tanggalMasuk == null) {
            dpTanggalMasuk.setStyle(STYLE_ERROR_BORDER);
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tanggalMasuk.isAfter(LocalDate.now())) {
            dpTanggalMasuk.setStyle(STYLE_ERROR_BORDER);
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }


        if (tfDurasi.getText().trim().isEmpty()) {
            setErrorField(tfDurasi, lblErrorDurasi, "Durasi terbit wajib diisi.");
            isValid = false;
        }


        if (tfKhusus.getText().trim().isEmpty()) {
            setErrorField(tfKhusus, lblErrorKhusus, "Kolom ini wajib diisi.");
            isValid = false;
        }


        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Paket Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah sebelum menyimpan.");
        }
        return isValid;
    }


    private Paket buatPaketDariForm() throws Exception {
        String nama = tfNama.getText().trim();
        String tutor = tfTutor.getText().trim();
        int durasi = Integer.parseInt(tfDurasi.getText().trim());
        String teksKhusus = tfKhusus.getText().trim();


        Paket paketBaru;
        if (rbExcel.isSelected()) {
            paketBaru = new KursusExcel(nama, tutor, durasi, Integer.parseInt(teksKhusus));
        } else if (rbWord.isSelected()) {
            paketBaru = new KursusWord(nama, tutor, durasi, Integer.parseInt(teksKhusus));
        } else {
            paketBaru = new KursusPpt(nama, tutor, durasi, teksKhusus);
        }


        paketBaru.setKategori(cbKategori.getValue());
        paketBaru.setTanggalMasuk(dpTanggalMasuk.getValue());
        paketBaru.setDeskripsi(taDeskripsi.getText().trim());
        paketBaru.setTersedia(chkTersedia.isSelected());
        return paketBaru;
    }


    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListPaket(tfCariPaket.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariPaket.getText() + "\"");
    }


    @FXML
    private void handleKlikDaftarPaket(MouseEvent event) {
        int idxList = lvPaket.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            return;
        }


        Paket terpilih = center.getPaketInt(indeksTampil.get(idxList));
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Paket",
                    terpilih.getNama(), terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di koordinat (%.0f, %.0f) — Gunakan tombol di bawah untuk Rating/Hapus.",
                    terpilih.getNama(), event.getX(), event.getY()));
        }
    }


    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Paket (Exact)", "Pencarian Nama Tepat",
                "Masukkan nama lengkap paket:", "");


        hasil.ifPresent(namaCari -> {
            if (namaCari.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong", "nama pencarian tidak boleh kosong.");
                return;
            }
            try {
                Paket ditemukan = center.cariPaketObjek(namaCari);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Koleksi Ditemukan",
                        ditemukan.getNama(), ditemukan.getDetailLengkap());
            } catch (PaketTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan",
                        "Custom Exception Tertangkap", e.getMessage());
            }
        });
    }


    @FXML
    private void handleBeriRating(ActionEvent event) {
        int idxList = lvPaket.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan",
                    "Pilih terlebih dahulu satu paket pada daftar sebelum memberi rating.");
            return;
        }


        int idxAsli = indeksTampil.get(idxList);
        Paket terpilih = center.getPaketInt(idxAsli);


        if (!center.apakahDapatSertifikat(idxAsli)) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Didukung",
                    "Koleksi \"" + terpilih.getNama()
                            + "\" tidak menerapkan kontrak DapatSertifikat (tidak dapat diberi rating).");
            return;
        }


        List<Integer> pilihanBintang = List.of(1, 2, 3, 4, 5);
        Optional<Integer> hasilRating = DialogHelper.tampilkanPilihan(
                "Beri Rating Paket", "Ulasan untuk: " + terpilih.getNama(),
                "Pilih jumlah bintang (1 - 5):", 5, pilihanBintang);


        hasilRating.ifPresent(bintang -> {
            try {
                center.beriRatingPaket(idxAsli, bintang);
                lblStatusBar.setText("Rating " + bintang + "/5 diberikan untuk \"" + terpilih.getNama() + "\".");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Rating Tersimpan",
                        "Terima kasih! Anda memberi " + bintang + "/5 bintang untuk \"" + terpilih.getNama() + "\".");
            } catch (IllegalArgumentException | IllegalStateException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memberi Rating", e.getMessage());
            }
        });
    }


    @FXML
    private void handleHapusPaket(ActionEvent event) {
        int idxList = lvPaket.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih paket yang ingin dihapus dari daftar terlebih dahulu.");
            return;
        }


        int idxAsli = indeksTampil.get(idxList);
        Paket target = center.getPaketInt(idxAsli);


        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Koleksi: " + target.getNama(),
                "Apakah Anda yakin ingin menghapus koleksi ini secara permanen?");


        if (setuju) {
            center.hapusPaket(idxAsli);
            refreshSemuaTampilan();
            lblStatusBar.setText("Paket \"" + target.getNama() + "\" telah dihapus.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus", "Data paket berhasil dihapus.");
        }
    }


    @FXML
    private void handleAksiPeserta(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetPeserta".equals(sumber.getId())) {
            resetFormPeserta();
            return;
        }
        prosesDaftarPeserta();
    }


    private void prosesDaftarPeserta() {
        if (!validasiFormPeserta()) {
            return;
        }
        String id = tfId.getText().trim();
        String nama = tfNamaPeserta.getText().trim();
        String email = tfEmail.getText().trim();


        try {
            center.tambahPeserta(new Peserta(id, nama, email));
            resetFormPeserta();
            refreshSemuaTampilan();
            lblStatusBar.setText("Peserta baru terdaftar: " + nama + " (" + id + ")");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                    "Peserta " + nama + " berhasil didaftarkan ke HashMap perpustakaan.");
        } catch (IllegalArgumentException e) {
            setErrorField(tfId, lblErrorId, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Pendaftaran Ditolak", e.getMessage());
        }
    }


    private boolean validasiFormPeserta() {
        bersihkanErrorPeserta();
        boolean isValid = true;


        String npm = tfId.getText().trim();
        String nama = tfNamaPeserta.getText().trim();
        String email = tfEmail.getText().trim();


        if (npm.isEmpty()) {
            setErrorField(tfId, lblErrorId, "NPM wajib diisi.");
            isValid = false;
        } else if (!npm.matches(Peserta.POLA_ID)) {
            setErrorField(tfId, lblErrorId, "ID harus terdiri dari tepat 10 digit angka.");
            isValid = false;
        }


        if (nama.isEmpty()) {
            setErrorField(tfNamaPeserta, lblErrorNamaPeserta, "Nama lengkap wajib diisi.");
            isValid = false;
        } else if (nama.length() < PANJANG_MINIMAL_TEKS) {
            setErrorField(tfNamaPeserta, lblErrorNamaPeserta,
                    "Nama minimal " + PANJANG_MINIMAL_TEKS + " karakter.");
            isValid = false;
        }


        if (!email.matches(Peserta.POLA_EMAIL)) {
            setErrorField(tfEmail, lblErrorEmail, "Format email tidak valid (cth: nama@unila.ac.id).");
            isValid = false;
        }


        if (!chkSetujuAturan.isSelected()) {
            lblErrorSetuju.setText("Wajib menyetujui tata tertib kursus.");
            isValid = false;
        }


        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Peserta Gagal",
                    "Periksa kembali kolom ID, Nama, Email, dan persetujuan tata tertib.");
        }
        return isValid;
    }


    @FXML
    private void handleProsesDaftar(ActionEvent event) {
        String id = tfIdDaftar.getText().trim();
        int idxPaket = cbPilihPaket.getSelectionModel().getSelectedIndex();
        LocalDate tglDaftar = dpTanggalDaftar.getValue();


        if (id.isEmpty() || idxPaket < 0 || tglDaftar == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap",
                    "Lengkapi ID Pendaftar, pilihan paket, dan tanggal pendaftaran.");
            return;
        }


        try {
            String struk = center.prosesPendaftaran(id, idxPaket, tglDaftar);
            taLogTransaksi.setText(center.bacaLogTransaksiTeks());
            lblStatusBar.setText("Transaksi pendaftaran dicatat untuk ID " + id + ".");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Struk Pendaftaran",
                    "Transaksi Berhasil", struk);
        } catch (IllegalArgumentException | IllegalStateException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Pendaftaran Ditolak", e.getMessage());
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Mencatat Log",
                    "Gagal menulis log transaksi: " + e.getMessage());
        }
    }


    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogTransaksi.setText(center.bacaLogTransaksiTeks());
        lblStatusBar.setText("File log_transaksi.txt berhasil dimuat ulang.");
    }


    @FXML
    private void handleUbahNamaGedung(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Gedung", "Pembaruan Identitas Sistem",
                "Masukkan nama gedung baru:", center.getNamaGedung());


        hasil.ifPresent(namaBaru -> {
            try {
                center.setNamaGedung(namaBaru);
                lblJudulCenter.setText(center.getNamaGedung().toUpperCase());
                lblStatusBar.setText("Nama gedung diubah menjadi: " + center.getNamaGedung());
            } catch (IllegalArgumentException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Tidak Valid", e.getMessage());
            }
        });
    }


    @FXML
    public void handleSimpanData() {
        try {
            center.simpanDataKeFile();
            lblStatusBar.setText("Data perpustakaan berhasil disimpan ke data_perpustakaan.dat.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                    "Seluruh data paket dan peserta telah diserialisasi ke data_perpustakaan.dat.");
        } catch (IOException e) {
            lblStatusBar.setText("Gagal menyimpan data: " + e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menyimpan",
                    "Terjadi kesalahan saat menulis data_perpustakaan.dat: " + e.getMessage());
        }
    }


    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            try {
                center.simpanDataKeFile();
            } catch (IOException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Peringatan Simpan Data",
                        "Gagal menyimpan otomatis saat logout: " + e.getMessage());
            }
            onLogoutCallback.run();
        }
    }


    private void refreshSemuaTampilan() {
        muatListPaket(tfCariPaket.getText());


        lvPeserta.getItems().clear();
        for (Peserta a : center.getDaftarPeserta()) {
            lvPeserta.getItems().add(a.getId() + " — " + a.getNama() + " (" + a.getEmail() + ")");
        }


        cbPilihPaket.getItems().clear();
        for (Paket p : center.getDaftarPaket()) {
            cbPilihPaket.getItems().add(p.getNama() + " (" + p.getKategori() + ")");
        }


        taLogTransaksi.setText(center.bacaLogTransaksiTeks());
        lblStatistik.setText("Paket: " + center.getJumlahPaket()
                + " | Peserta: " + center.getJumlahPaket());
    }


    private void muatListPaket(String filter) {
        lvPaket.getItems().clear();
        indeksTampil.clear();


        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        List<Paket> semua = center.getDaftarPaket();


        for (int i = 0; i < semua.size(); i++) {
            Paket p = semua.get(i);
            if (kunci.isEmpty() || p.getNama().toLowerCase().contains(kunci)) {
                lvPaket.getItems().add((indeksTampil.size() + 1) + ". " + p.getInfoTeks()
                        + " [" + p.getKategori() + "]");
                indeksTampil.add(i);
            }
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle(STYLE_ERROR_BORDER);
        labelError.setText(pesan);
    }

    private void bersihkanErrorPaket() {
        tfNama.setStyle("");         lblErrorNama.setText("");
        tfTutor.setStyle("");     lblErrorTutor.setText("");
        cbKategori.setStyle("");      lblErrorKategori.setText("");
        tfDurasi.setStyle("");         lblErrorDurasi.setText("");
        dpTanggalMasuk.setStyle("");  lblErrorTanggal.setText("");
        tfKhusus.setStyle("");        lblErrorKhusus.setText("");
    }


    private void resetFormPaket() {
        bersihkanErrorPaket();
        tfNama.clear();
        tfTutor.clear();
        cbKategori.setValue(null);
        tfDurasi.clear();
        dpTanggalMasuk.setValue(LocalDate.now());
        tfKhusus.clear();
        taDeskripsi.clear();
        chkTersedia.setSelected(true);
        rbExcel.setSelected(true);
        handlePilihJenis(null);
    }


    private void bersihkanErrorPeserta() {
        tfId.setStyle("");         lblErrorId.setText("");
        tfNamaPeserta.setStyle(""); lblErrorNamaPeserta.setText("");
        tfEmail.setStyle("");       lblErrorEmail.setText("");
        lblErrorSetuju.setText("");
    }


    private void resetFormPeserta() {
        bersihkanErrorPeserta();
        tfId.clear();
        tfNamaPeserta.clear();
        tfEmail.clear();
        chkSetujuAturan.setSelected(false);
    }
}
