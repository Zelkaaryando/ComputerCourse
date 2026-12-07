package com.mycompany.computercourse;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CourseApp extends Application {

    // Model dari tahap sebelumnya (dipakai ulang)
    private CourseCenter coreCenter;

    // Stage & 2 Scene
    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;

    // Komponen Dashboard yang diperbarui secara dinamis
    private Label lblPetugasAktif;
    private Label lblStatistik;
    private Label lblStatusBar;
    private TextArea taDaftarPaket;
    private TextField tfCari;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        coreCenter = new CourseCenter("Course Center Official");
        coreCenter.bukaCourseCenter();
        coreCenter.muatDataDariFile();

        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();

        primaryStage.setTitle("Computer Course - Login Petugas");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        // Simpan data otomatis saat jendela ditutup
        primaryStage.setOnCloseRequest(event -> {
            coreCenter.simpanDataKeFile();
            System.out.println("Aplikasi ditutup. Data otomatis tersimpan.");
        });

        primaryStage.show();
    }

    // =====================================================================
    // SCENE 1: LOGIN (VBox, GridPane, HBox)
    // =====================================================================
    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(15);
        rootLogin.setPadding(new Insets(25));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #f4f6f9;");

        Label lblJudul = new Label("COMPUTER COURSE");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1f3a5f;");
        Label lblSubjudul = new Label("Silakan login menggunakan akun petugas (admin / 1234)");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #555555;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        Label lblUser = new Label("Username:");
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);

        Label lblPass = new Label("Password:");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);

        gridForm.add(lblUser, 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblPass, 0, 1);
        gridForm.add(pfPassword, 1, 1);

        Label lblInfoLogin = new Label("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
        lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");

        Button btnLogin = new Button("Masuk");
        btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;");
        btnLogin.setPrefWidth(100);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b;");
        btnReset.setPrefWidth(100);

        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblInfoLogin);
        Scene scene = new Scene(rootLogin, 420, 300);

        Runnable aksiLogin = () -> {
            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();

            if (user.equalsIgnoreCase("admin") && pass.equals("1234")) {
                lblPetugasAktif.setText("Petugas: " + user);
                perbaruiTampilanPaket();
                lblStatusBar.setText("Berhasil login sebagai " + user + ".");

                primaryStage.setTitle("Computer Course - Dashboard Utama");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(820);
                primaryStage.setMinHeight(540);
                primaryStage.centerOnScreen();

                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
            } else {
                lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '1234'.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
            }
        };

        // ActionEvent
        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            lblInfoLogin.setText("Form login telah dibersihkan.");
            lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
        });

        // MouseEvent (hover)
        btnLogin.setOnMouseEntered(event ->
                btnLogin.setStyle("-fx-background-color: #1d4ed8; -fx-text-fill: white; -fx-font-weight: bold;"));
        btnLogin.setOnMouseExited(event ->
                btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;"));

        // KeyEvent (ESC)
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Shortcut [ESC] ditekan: Form direset.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #0284c7;");
            }
        });

        return scene;
    }

    // =====================================================================
    // SCENE 2: DASHBOARD (BorderPane, HBox, VBox, GridPane)
    // =====================================================================
    private Scene buatSceneDashboard() {
    BorderPane rootDashboard = new BorderPane();
    rootDashboard.setStyle("-fx-background-color: #f1f5f9;");

    String gayaKartu = "-fx-background-color: white; -fx-background-radius: 12; "
            + "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.15), 10, 0, 0, 2);";

    // ---------- TOP: Header + garis warna Word/Excel/PPT ----------
    HBox navbar = new HBox(15);
    navbar.setPadding(new Insets(14, 24, 14, 24));
    navbar.setAlignment(Pos.CENTER_LEFT);
    navbar.setStyle("-fx-background-color: linear-gradient(to right, #0f172a, #1e3a8a);");

    Label lblAppTitle = new Label("💻 COMPUTER COURSE");
    lblAppTitle.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    lblPetugasAktif = new Label("Petugas: -");
    lblPetugasAktif.setStyle("-fx-text-fill: #bfdbfe; -fx-font-size: 13px;");

    Button btnLogout = new Button("Logout");
    btnLogout.setStyle("-fx-background-color: white; -fx-text-fill: #1e3a8a; "
            + "-fx-font-weight: bold; -fx-background-radius: 20; -fx-padding: 6 18 6 18;");

    navbar.getChildren().addAll(lblAppTitle, spacer, lblPetugasAktif, btnLogout);

    Region garisWord = new Region();
    garisWord.setPrefHeight(4);
    garisWord.setStyle("-fx-background-color: #2b579a;");
    Region garisExcel = new Region();
    garisExcel.setPrefHeight(4);
    garisExcel.setStyle("-fx-background-color: #217346;");
    Region garisPpt = new Region();
    garisPpt.setPrefHeight(4);
    garisPpt.setStyle("-fx-background-color: #d24726;");
    HBox.setHgrow(garisWord, Priority.ALWAYS);
    HBox.setHgrow(garisExcel, Priority.ALWAYS);
    HBox.setHgrow(garisPpt, Priority.ALWAYS);
    HBox garisWarna = new HBox(garisWord, garisExcel, garisPpt);

    rootDashboard.setTop(new VBox(navbar, garisWarna));

    // ---------- RIGHT: Sidebar (dipindah ke kanan) ----------
    VBox sidebar = new VBox(14);
    sidebar.setPadding(new Insets(20, 16, 20, 16));
    sidebar.setPrefWidth(210);
    sidebar.setStyle("-fx-background-color: #0f172a;");

    Label lblMenu = new Label("PANEL KONTROL");
    lblMenu.setStyle("-fx-font-weight: bold; -fx-font-size: 12px; -fx-text-fill: #60a5fa;");

    lblStatistik = new Label();
    lblStatistik.setWrapText(true);
    lblStatistik.setStyle("-fx-font-size: 12px; -fx-text-fill: white; -fx-line-spacing: 4;");
    VBox kartuStatistik = new VBox(lblStatistik);
    kartuStatistik.setPadding(new Insets(12));
    kartuStatistik.setStyle("-fx-background-color: #1e293b; -fx-background-radius: 10; "
            + "-fx-border-color: #334155; -fx-border-radius: 10;");

    Button btnSimpanFile = new Button("💾  Simpan Data");
    btnSimpanFile.setMaxWidth(Double.MAX_VALUE);
    btnSimpanFile.setStyle("-fx-background-color: #217346; -fx-text-fill: white; "
            + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 12 8 12;");

    Button btnRefresh = new Button("🔄  Muat Ulang");
    btnRefresh.setMaxWidth(Double.MAX_VALUE);
    btnRefresh.setStyle("-fx-background-color: #2b579a; -fx-text-fill: white; "
            + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 12 8 12;");

    Label lblHintMouse = new Label("Tip: klik ganda area daftar paket untuk refresh cepat.");
    lblHintMouse.setWrapText(true);
    lblHintMouse.setStyle("-fx-font-size: 11px; -fx-text-fill: #94a3b8;");

    sidebar.getChildren().addAll(lblMenu, kartuStatistik, btnSimpanFile, btnRefresh, lblHintMouse);
    rootDashboard.setRight(sidebar);

    // ---------- CENTER: form (kiri) + daftar (kanan) ----------
    // Kartu form, 1 kolom: label di atas field
    Label lblFormHeader = new Label("Tambah Paket Baru");
    lblFormHeader.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #1e3a8a;");

    ComboBox<String> cbJenis = new ComboBox<>();
    cbJenis.getItems().addAll("Kursus Word", "Kursus Excel", "Kursus PPT", "Paket Lengkap");
    cbJenis.setPromptText("-");
    cbJenis.setMaxWidth(Double.MAX_VALUE);

    TextField tfNama = new TextField();
    tfNama.setPromptText("Contoh: Excel untuk Pemula");

    ComboBox<String> cbTutor = new ComboBox<>();
    cbTutor.getItems().addAll("Pak Budi", "Bu Sari", "Pak Andi", "Bu Rina");
    cbTutor.setPromptText("-");
    cbTutor.setMaxWidth(Double.MAX_VALUE);

    ComboBox<Integer> cbDurasi = new ComboBox<>();
    cbDurasi.getItems().addAll(1, 2, 4);
    cbDurasi.setPromptText("-");
    cbDurasi.setMaxWidth(Double.MAX_VALUE);
    cbDurasi.setCellFactory(lv -> new ListCell<>() {
        @Override
        protected void updateItem(Integer item, boolean empty) {
            super.updateItem(item, empty);
            setText(empty || item == null ? null : item + " jam");
        }
    });
    cbDurasi.setButtonCell(new ListCell<>() {
        @Override
        protected void updateItem(Integer item, boolean empty) {
            super.updateItem(item, empty);
            setText(empty || item == null ? null : item + " jam");
        }
    });

    Label lblKhusus = new Label("Jumlah Materi:");
    ComboBox<String> cbKhusus = new ComboBox<>();
    cbKhusus.setPromptText("-");
    cbKhusus.setMaxWidth(Double.MAX_VALUE);

    Button btnTambah = new Button("＋ Tambah Paket");
    btnTambah.setMaxWidth(Double.MAX_VALUE);
    btnTambah.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; "
            + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20 8 20;");

    GridPane gridPaket = new GridPane();
    gridPaket.setVgap(6);
    ColumnConstraints kolom = new ColumnConstraints();
    kolom.setHgrow(Priority.ALWAYS);
    kolom.setFillWidth(true);
    gridPaket.getColumnConstraints().add(kolom);

    gridPaket.add(new Label("Jenis Paket:"), 0, 0);
    gridPaket.add(cbJenis, 0, 1);
    gridPaket.add(new Label("Nama Paket:"), 0, 2);
    gridPaket.add(tfNama, 0, 3);
    gridPaket.add(new Label("Tutor:"), 0, 4);
    gridPaket.add(cbTutor, 0, 5);
    gridPaket.add(new Label("Durasi:"), 0, 6);
    gridPaket.add(cbDurasi, 0, 7);
    gridPaket.add(lblKhusus, 0, 8);
    gridPaket.add(cbKhusus, 0, 9);
    GridPane.setMargin(btnTambah, new Insets(12, 0, 0, 0));
    gridPaket.add(btnTambah, 0, 10);

    VBox kartuForm = new VBox(12, lblFormHeader, gridPaket);
    kartuForm.setPadding(new Insets(16));
    kartuForm.setPrefWidth(280);
    kartuForm.setMinWidth(260);
    kartuForm.setMaxHeight(Region.USE_PREF_SIZE);
    kartuForm.setStyle(gayaKartu);

    // Kartu daftar: tinggi penuh
    Label lblDaftarHeader = new Label("Daftar Paket");
    lblDaftarHeader.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #1e3a8a;");

    tfCari = new TextField();
    tfCari.setPromptText("🔍 Ketik nama paket untuk Live Search...");

    taDaftarPaket = new TextArea();
    taDaftarPaket.setEditable(false);
    taDaftarPaket.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 12px;");
    VBox.setVgrow(taDaftarPaket, Priority.ALWAYS);

    VBox kartuDaftar = new VBox(10, lblDaftarHeader, tfCari, taDaftarPaket);
    kartuDaftar.setPadding(new Insets(16));
    kartuDaftar.setStyle(gayaKartu);
    HBox.setHgrow(kartuDaftar, Priority.ALWAYS);

    HBox kontenUtama = new HBox(16, kartuForm, kartuDaftar);
    kontenUtama.setPadding(new Insets(18));
    rootDashboard.setCenter(kontenUtama);

    // ---------- BOTTOM: Status bar ----------
    HBox statusBar = new HBox();
    statusBar.setPadding(new Insets(8, 20, 8, 20));
    statusBar.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-width: 1 0 0 0;");
    lblStatusBar = new Label("Siap digunakan.");
    lblStatusBar.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");
    statusBar.getChildren().add(lblStatusBar);
    rootDashboard.setBottom(statusBar);

        // ================= EVENT =================

        // ActionEvent: ganti label atribut khusus sesuai jenis paket
        cbJenis.setOnAction(event -> {
            String jenis = cbJenis.getValue();
            cbKhusus.getItems().clear();

            boolean tunggal = "Kursus Word".equals(jenis)
                || "Kursus Excel".equals(jenis)
                || "Kursus PPT".equals(jenis);

            // Baris atribut khusus hanya tampil untuk paket tunggal
            lblKhusus.setVisible(tunggal);
            lblKhusus.setManaged(tunggal);
            cbKhusus.setVisible(tunggal);
            cbKhusus.setManaged(tunggal);

            if ("Kursus Word".equals(jenis)) {
                lblKhusus.setText("Jumlah Materi:");
                cbKhusus.getItems().addAll("5", "10", "15", "20");
            } else if ("Kursus Excel".equals(jenis)) {
                lblKhusus.setText("Jumlah Rumus:");
                cbKhusus.getItems().addAll("10", "25", "50", "100");
            } else if ("Kursus PPT".equals(jenis)) {
                lblKhusus.setText("Jenis Template:");
                cbKhusus.getItems().addAll("Bisnis", "Akademik", "Kreatif", "Minimalis");
            }

            cbKhusus.setValue(null);
            cbKhusus.setPromptText("-");
        });

        // ActionEvent: tambah paket
        btnTambah.setOnAction(event -> {
            try {
                String jenis = cbJenis.getValue();
                String nama = tfNama.getText().trim();
                String tutor = cbTutor.getValue();
                Integer durasi = cbDurasi.getValue();
                String khusus = cbKhusus.getValue();

                boolean tunggal = "Kursus Word".equals(jenis)
                        || "Kursus Excel".equals(jenis)
                        || "Kursus PPT".equals(jenis);

                if (jenis == null || jenis.equals("-") || nama.isEmpty()
                        || tutor == null || tutor.equals("-") || durasi == null) {
                    lblStatusBar.setText("Gagal: Semua kolom wajib diisi!");
                    return;
                }
                if (tunggal && (khusus == null || khusus.equals("-"))) {
                    lblStatusBar.setText("Gagal: Atribut khusus wajib dipilih!");
                    return;
                }

                boolean pakaiWord = jenis.contains("Word");
                boolean pakaiExcel = jenis.contains("Excel");
                boolean pakaiPpt = jenis.contains("PPT");
                if (jenis.equals("Paket Lengkap")) {
                     pakaiWord = pakaiExcel = pakaiPpt = true;
                }

                int jumlah = 0;

                if (pakaiWord) {
                    int materi = tunggal ? Integer.parseInt(khusus) : 10;
                    String namaItem = tunggal ? nama : nama + " - Word";
                    coreCenter.tambahPaket(new KursusWord(namaItem, tutor, durasi, materi));
                    jumlah++;
                }
                if (pakaiExcel) {
                    int rumus = tunggal ? Integer.parseInt(khusus) : 25;
                    String namaItem = tunggal ? nama : nama + " - Excel";
                    coreCenter.tambahPaket(new KursusExcel(namaItem, tutor, durasi, rumus));
                    jumlah++;
                }
                if (pakaiPpt) {
                    String template = tunggal ? khusus : "Bisnis";
                    String namaItem = tunggal ? nama : nama + " - PPT";
                    coreCenter.tambahPaket(new KursusPpt(namaItem, tutor, durasi, template));
                    jumlah++;
                }

                perbaruiTampilanPaket();
                lblStatusBar.setText("Sukses: Paket \"" + nama + "\" berhasil ditambahkan.");
            } catch (NumberFormatException e) {
                lblStatusBar.setText("Error: Durasi / jumlah materi / jumlah rumus harus berupa angka!");
            } catch (Exception e) {
                lblStatusBar.setText("Error: " + e.getMessage());
            }
        });

        btnSimpanFile.setOnAction(event -> {
            coreCenter.simpanDataKeFile();
            lblStatusBar.setText("Data paket & peserta berhasil disimpan ke data_coursecenter.dat.");
        });

        btnRefresh.setOnAction(event -> {
            tfCari.clear();
            perbaruiTampilanPaket();
            lblStatusBar.setText("Daftar paket berhasil dimuat ulang.");
        });

        // ActionEvent: logout kembali ke Scene Login
        btnLogout.setOnAction(event -> {
            coreCenter.simpanDataKeFile();
            primaryStage.setTitle("Computer Course - Login Petugas");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(320);
            primaryStage.setWidth(420);
            primaryStage.setHeight(330);
            primaryStage.centerOnScreen();
        });

        // KeyEvent: live search
        tfCari.setOnKeyReleased(event -> {
            String kataKunci = tfCari.getText();
            taDaftarPaket.setText(coreCenter.cariKoleksiLiveTeks(kataKunci));
            lblStatusBar.setText("Filter pencarian aktif: \"" + kataKunci + "\"");
        });

        // MouseEvent: hover tombol & double-click daftar
        btnTambah.setOnMouseEntered(event -> {
        btnTambah.setStyle("-fx-background-color: #1d4ed8; -fx-text-fill: white; "
            + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20 8 20;");
    lblStatusBar.setText("Klik untuk menambahkan paket baru.");
});
btnTambah.setOnMouseExited(event ->
        btnTambah.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20 8 20;"));
        
        taDaftarPaket.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                tfCari.clear();
                perbaruiTampilanPaket();
                lblStatusBar.setText("Double-click terdeteksi: Daftar paket disegarkan.");
            }
        });

        return new Scene(rootDashboard, 860, 560);
    }

    private void perbaruiTampilanPaket() {
        taDaftarPaket.setText(coreCenter.getSemuaKoleksiTeks());
        lblStatistik.setText(
                "Nama: " + coreCenter.getNamaGedung() + "\n"
              + "Total Paket : " + coreCenter.getJumlahPaket() + "\n"
              + "Total Peserta : " + coreCenter.getJumlahPeserta()
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}