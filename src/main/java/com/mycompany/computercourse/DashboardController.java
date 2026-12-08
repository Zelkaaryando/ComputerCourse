package com.mycompany.computercourse;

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
        cbKategori.getItems().addAll("Perkantoran", "Desain Presentasi", "Pengolahan Data", "Umum");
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
        aturLabelKhusus();
        lblErrorKhusus.setText("");
        tfKhusus.setStyle("");
    }

    private void aturLabelKhusus() {
        if (rbWord.isSelected()) {
            lblKhusus.setText("Jumlah Materi:");
            tfKhusus.setPromptText("Contoh: 10");
        } else if (rbExcel.isSelected()) {
            lblKhusus.setText("Jumlah Rumus:");
            tfKhusus.setPromptText("Contoh: 25");
        } else {
            lblKhusus.setText("Jenis Template:");
            tfKhusus.setPromptText("Contoh: Bisnis");
        }
    }

    // ActionEvent.getSource() untuk membedakan 2 tombol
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

    // KeyEvent.getCode() untuk tombol Enter
    @FXML
    private void handleKeyFormPaket(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahPaket();
        }
    }

    private void prosesTambahPaket() {
        bersihkanErrorPaket();
        boolean isValid = true;

        String nama = tfNama.getText().trim();
        String tutor = tfTutor.getText().trim();
        String kategori = cbKategori.getValue();
        String teksDurasi = tfDurasi.getText().trim();
        LocalDate tanggalMasuk = dpTanggalMasuk.getValue();
        String teksKhusus = tfKhusus.getText().trim();

        // VALIDASI 1: Presence & Length
        if (nama.isEmpty()) {
            setErrorField(tfNama, lblErrorNama, "Nama paket wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNama, lblErrorNama, "Nama paket minimal 3 karakter.");
            isValid = false;
        }

        if (tutor.isEmpty()) {
            setErrorField(tfTutor, lblErrorTutor, "Nama tutor wajib diisi.");
            isValid = false;
        }

        // VALIDASI 2: Null check ComboBox & DatePicker
        if (kategori == null) {
            cbKategori.setStyle("-fx-border-color: #dc2626;");
            lblErrorKategori.setText("Silakan pilih salah satu kategori.");
            isValid = false;
        }

        if (tanggalMasuk == null) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tanggalMasuk.isAfter(LocalDate.now())) {
            // VALIDASI 3: Range / Boundary tanggal
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (teksDurasi.isEmpty()) {
            setErrorField(tfDurasi, lblErrorDurasi, "Durasi wajib diisi.");
            isValid = false;
        }

        if (teksKhusus.isEmpty()) {
            setErrorField(tfKhusus, lblErrorKhusus, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Paket Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah sebelum menyimpan.");
            return;
        }

        // ERROR HANDLING BERLAPIS
        try {
            int durasi = Integer.parseInt(teksDurasi);
            if (durasi < 1 || durasi > 100) {
                throw new IllegalArgumentException("Durasi harus berada di antara 1 dan 100 jam.");
            }

            Paket paketBaru;
            if (rbWord.isSelected()) {
                paketBaru = new KursusWord(nama, tutor, durasi, Integer.parseInt(teksKhusus));
            } else if (rbExcel.isSelected()) {
                paketBaru = new KursusExcel(nama, tutor, durasi, Integer.parseInt(teksKhusus));
            } else {
                paketBaru = new KursusPpt(nama, tutor, durasi, teksKhusus);
            }

            paketBaru.setKategori(kategori);
            paketBaru.setTanggalMasuk(tanggalMasuk);
            paketBaru.setDeskripsi(taDeskripsi.getText().trim());
            paketBaru.setTersedia(chkTersedia.isSelected());

            center.tambahPaket(paketBaru);
            resetFormPaket();
            refreshSemuaTampilan();

            lblStatusBar.setText("Paket \"" + nama + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Paket berhasil ditambahkan ke " + center.getNamaGedung() + ".");

        } catch (NumberFormatException e) {
            if (!teksDurasi.matches("-?\\d{1,9}")) {
                setErrorField(tfDurasi, lblErrorDurasi, "Durasi harus berupa angka bulat.");
            }
            if (!rbPpt.isSelected() && !teksKhusus.matches("-?\\d{1,9}")) {
                setErrorField(tfKhusus, lblErrorKhusus, "Harus berupa angka bulat.");
            }
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Kolom Durasi / Jumlah Materi / Jumlah Rumus hanya boleh diisi angka bulat.");
        } catch (IllegalArgumentException e) {
            setErrorField(tfDurasi, lblErrorDurasi, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Nilai Di Luar Rentang", e.getMessage());
        } catch (Exception e) {
            // Exception dari constructor model (durasi/materi/rumus <= 0, template kosong)
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Menambahkan Paket", e.getMessage());
            e.printStackTrace();
        }
    }

    // KeyEvent: Live Search
    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListPaket(tfCariPaket.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariPaket.getText() + "\"");
    }

    // MouseEvent: klik ganda (getClickCount) & klik kanan (getButton, getX, getY)
    @FXML
    private void handleKlikDaftarPaket(MouseEvent event) {
        int idxList = lvPaket.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) return;

        Paket terpilih = center.getPaketInt(indeksTampil.get(idxList));

        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Paket",
                    terpilih.getNama(), terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di koordinat (%.0f, %.0f) - gunakan tombol di bawah untuk Aksi/Hapus.",
                    terpilih.getNama(), event.getX(), event.getY()));
        }
    }

    // TextInputDialog + Custom Exception (PaketTidakDitemukanException)
    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Paket (Exact)", "Pencarian Nama Tepat",
                "Masukkan nama lengkap paket:", "");

        hasil.ifPresent(namaCari -> {
            if (namaCari.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong",
                        "Nama pencarian tidak boleh kosong.");
                return;
            }
            try {
                Paket ditemukan = center.cariKoleksiObjek(namaCari);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Paket Ditemukan",
                        ditemukan.getNama(), ditemukan.getDetailLengkap());
            } catch (PaketTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan",
                        "Custom Exception Tertangkap", e.getMessage());
            }
        });
    }

    // ChoiceDialog + pengecekan interface DapatPraktik / DapatSertifikat
    @FXML
    private void handlePilihAksi(ActionEvent event) {
        try {
            int idxList = lvPaket.getSelectionModel().getSelectedIndex();
            if (idxList < 0) {
                throw new NullPointerException("Pilih terlebih dahulu satu paket pada daftar.");
            }
            Paket terpilih = center.getPaketInt(indeksTampil.get(idxList));

            List<String> pilihan = List.of("Lihat Materi", "Jalankan Praktik", "Tampilkan Sertifikat");
            Optional<String> hasil = DialogHelper.tampilkanPilihan(
                    "Aksi Paket", "Paket: " + terpilih.getNama(),
                    "Pilih aksi yang ingin dijalankan:", "Lihat Materi", pilihan);

            hasil.ifPresent(aksi -> {
                switch (aksi) {
                    case "Lihat Materi" -> {
                        terpilih.tampilkanMateri();
                        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Materi",
                                "Materi \"" + terpilih.getNama() + "\" ditampilkan (lihat konsol).");
                    }
                    case "Jalankan Praktik" -> {
                        if (terpilih instanceof DapatPraktik) {
                            ((DapatPraktik) terpilih).lakukanPraktik();
                            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Praktik",
                                    "Sesi praktik \"" + terpilih.getNama() + "\" dijalankan (lihat konsol).");
                        } else {
                            DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Didukung",
                                    "Paket \"" + terpilih.getNama() + "\" tidak menerapkan DapatPraktik.");
                        }
                    }
                    case "Tampilkan Sertifikat" -> {
                        if (terpilih instanceof DapatSertifikat) {
                            ((DapatSertifikat) terpilih).tampilkanSertifikat();
                            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Sertifikat",
                                    "Sertifikat \"" + terpilih.getNama() + "\" ditampilkan (lihat konsol).");
                        } else {
                            DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Didukung",
                                    "Paket \"" + terpilih.getNama() + "\" tidak menerapkan DapatSertifikat.");
                        }
                    }
                    default -> { }
                }
                lblStatusBar.setText("Aksi \"" + aksi + "\" dijalankan untuk " + terpilih.getNama() + ".");
            });
        } catch (NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan", e.getMessage());
        }
    }

    // AlertType.CONFIRMATION untuk hapus
    @FXML
    private void handleHapusPaket(ActionEvent event) {
        int idxList = lvPaket.getSelectionModel().getSelectedIndex();
        if (idxList < 0) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih paket yang ingin dihapus dari daftar terlebih dahulu.");
            return;
        }

        int idxAsli = indeksTampil.get(idxList);
        Paket target = center.getPaketInt(idxAsli);

        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Paket: " + target.getNama(),
                "Apakah Anda yakin ingin menghapus paket ini secara permanen?");

        if (setuju) {
            center.hapusKoleksi(idxAsli);
            refreshSemuaTampilan();
            lblStatusBar.setText("Paket \"" + target.getNama() + "\" telah dihapus.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus", "Data paket berhasil dihapus.");
        }
    }

    // =====================================================================
    // TAB 2: PESERTA
    // =====================================================================

    @FXML
    private void handleAksiPeserta(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetPeserta".equals(sumber.getId())) {
            resetFormPeserta();
            return;
        }

        bersihkanErrorPeserta();
        boolean isValid = true;

        String id = tfId.getText().trim();
        String nama = tfNamaPeserta.getText().trim();
        String email = tfEmail.getText().trim();

        // Presence + Regex 10 digit + Uniqueness
        if (id.isEmpty()) {
            setErrorField(tfId, lblErrorId, "ID peserta wajib diisi.");
            isValid = false;
        } else if (!id.matches("\\d{10}")) {
            setErrorField(tfId, lblErrorId, "ID harus terdiri dari tepat 10 digit angka.");
            isValid = false;
        } else if (center.isidTerdaftar(id)) {
            setErrorField(tfId, lblErrorId, "ID " + id + " sudah terdaftar (duplikasi ditolak).");
            isValid = false;
        }

        // Presence + Length
        if (nama.isEmpty()) {
            setErrorField(tfNamaPeserta, lblErrorNamaPeserta, "Nama lengkap wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaPeserta, lblErrorNamaPeserta, "Nama minimal 3 karakter.");
            isValid = false;
        }

        // Format email (Regex)
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            setErrorField(tfEmail, lblErrorEmail, "Format email tidak valid (cth: nama@gmail.com).");
            isValid = false;
        }

        // CheckBox persetujuan
        if (!chkSetujuAturan.isSelected()) {
            lblErrorSetuju.setText("Wajib menyetujui tata tertib kursus.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Peserta Gagal",
                    "Periksa kembali kolom ID, Nama, Email, dan persetujuan tata tertib.");
            return;
        }

        center.tambahPeserta(new Peserta(id, nama, email));
        resetFormPeserta();
        refreshSemuaTampilan();
        lblStatusBar.setText("Peserta baru terdaftar: " + nama + " (" + id + ")");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                "Peserta " + nama + " berhasil didaftarkan ke HashMap.");
    }

    // =====================================================================
    // TAB 3: PENDAFTARAN & LOG
    // =====================================================================

    @FXML
    private void handleProsesDaftar(ActionEvent event) {
        String id = tfIdDaftar.getText().trim();
        int idxPaket = cbPilihPaket.getSelectionModel().getSelectedIndex();
        LocalDate tglDaftar = dpTanggalDaftar.getValue();

        if (id.isEmpty() || idxPaket < 0 || tglDaftar == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap",
                    "Lengkapi ID peserta, pilihan paket, dan tanggal pendaftaran.");
            return;
        }

        Peserta pendaftar = center.getPeserta(id);
        if (pendaftar == null) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Peserta Tidak Ditemukan",
                    "ID \"" + id + "\" belum terdaftar. Daftarkan di tab Manajemen Peserta terlebih dahulu.");
            return;
        }

        Paket item = center.getPaketInt(idxPaket);
        if (!item.isTersedia()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Paket Tidak Tersedia",
                    "Paket \"" + item.getNama() + "\" berstatus tidak tersedia untuk didaftar.");
            return;
        }

        String struk = TransaksiPendaftaran.prosesDaftarGUI(pendaftar, item, tglDaftar);
        taLogTransaksi.setText(center.bacaLogTransaksiTeks());
        lblStatusBar.setText("Pendaftaran dicatat untuk " + pendaftar.getNama() + ".");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Struk Pendaftaran",
                "Transaksi Berhasil", struk);
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogTransaksi.setText(center.bacaLogTransaksiTeks());
        lblStatusBar.setText("File log_transaksi.txt berhasil dimuat ulang.");
    }

    // =====================================================================
    // TOOLBAR TOP
    // =====================================================================

    @FXML
    private void handleUbahNamaCenter(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Center", "Pembaruan Identitas Sistem",
                "Masukkan nama course center baru:", center.getNamaGedung());

        hasil.ifPresent(namaBaru -> {
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek",
                        "Nama course center minimal 3 karakter.");
            } else {
                center.setNamaGedung(namaBaru.trim());
                lblJudulCenter.setText(center.getNamaGedung().toUpperCase());
                lblStatusBar.setText("Nama center diubah menjadi: " + namaBaru.trim());
            }
        });
    }

    @FXML
    public void handleSimpanData() {
        center.simpanDataKeFile();
        lblStatusBar.setText("Data berhasil disimpan ke data_coursecenter.dat.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                "Seluruh data paket dan peserta telah diserialisasi ke data_coursecenter.dat.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            center.simpanDataKeFile();
            onLogoutCallback.run();
        }
    }

    // =====================================================================
    // HELPER INTERNAL
    // =====================================================================

    private void refreshSemuaTampilan() {
        muatListPaket(tfCariPaket.getText());

        lvPeserta.getItems().clear();
        for (Peserta p : center.getDaftarPeserta()) {
            lvPeserta.getItems().add(p.getId() + " - " + p.getNama() + " (" + p.getEmail() + ")");
        }

        cbPilihPaket.getItems().clear();
        for (Paket p : center.getDaftarPaket()) {
            cbPilihPaket.getItems().add(p.getNama() + " (" + p.getKategori() + ")");
        }

        taLogTransaksi.setText(center.bacaLogTransaksiTeks());
        lblStatistik.setText("Paket: " + center.getJumlahPaket()
                + " | Peserta: " + center.getJumlahPeserta());
    }

    private void muatListPaket(String filter) {
        lvPaket.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        ArrayList<Paket> semua = center.getDaftarPaket();

        for (int i = 0; i < semua.size(); i++) {
            Paket p = semua.get(i);
            if (kunci.isEmpty() || p.getNama().toLowerCase().contains(kunci)) {
                lvPaket.getItems().add((indeksTampil.size() + 1) + ". "
                        + p.getInfoTeks().trim() + " [" + p.getKategori() + "]");
                indeksTampil.add(i);
            }
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #dc2626;");
        labelError.setText(pesan);
    }

    private void bersihkanErrorPaket() {
        tfNama.setStyle("");          lblErrorNama.setText("");
        tfTutor.setStyle("");         lblErrorTutor.setText("");
        cbKategori.setStyle("");      lblErrorKategori.setText("");
        tfDurasi.setStyle("");        lblErrorDurasi.setText("");
        dpTanggalMasuk.setStyle("");  lblErrorTanggal.setText("");
        tfKhusus.setStyle("");        lblErrorKhusus.setText("");
    }

    private void resetFormPaket() {
        tfNama.clear();
        tfTutor.clear();
        tfDurasi.clear();
        tfKhusus.clear();
        taDeskripsi.clear();
        cbKategori.setValue(null);
        dpTanggalMasuk.setValue(LocalDate.now());
        chkTersedia.setSelected(true);
        rbWord.setSelected(true);
        aturLabelKhusus();
        bersihkanErrorPaket();
    }

    private void bersihkanErrorPeserta() {
        tfId.setStyle("");            lblErrorId.setText("");
        tfNamaPeserta.setStyle("");   lblErrorNamaPeserta.setText("");
        tfEmail.setStyle("");         lblErrorEmail.setText("");
        lblErrorSetuju.setText("");
    }

    private void resetFormPeserta() {
        tfId.clear();
        tfNamaPeserta.clear();
        tfEmail.clear();
        chkSetujuAturan.setSelected(false);
        bersihkanErrorPeserta();
    }
}