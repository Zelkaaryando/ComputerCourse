package com.mycompany.computercourse;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CourseApp extends Application {

    private CourseCenter coreCenter;
    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        coreCenter = new CourseCenter("Course Center Official");
        coreCenter.bukaCourseCenter();
        coreCenter.muatDataDariFile();

        sceneLogin = buatSceneLogin();

        primaryStage.setTitle("Computer Course - Login Petugas");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        // WindowEvent + consume(): konfirmasi sebelum jendela ditutup
        primaryStage.setOnCloseRequest(event -> {
            boolean keluar = DialogHelper.tampilkanKonfirmasi("Konfirmasi Keluar",
                    "Tutup Aplikasi", "Data akan disimpan otomatis. Yakin ingin keluar?");
            if (keluar) {
                coreCenter.simpanDataKeFile();
            } else {
                event.consume();
            }
        });

        primaryStage.show();
    }

    // =====================================================================
    // SCENE 1: LOGIN (Java programmatic)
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

        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);

        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);

        gridForm.add(new Label("Username:"), 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(new Label("Password:"), 0, 1);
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
                bukaDashboard(user);

                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
            } else {
                lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '1234'.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
            }
        };

        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            lblInfoLogin.setText("Form login telah dibersihkan.");
            lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
        });

        btnLogin.setOnMouseEntered(event ->
                btnLogin.setStyle("-fx-background-color: #1d4ed8; -fx-text-fill: white; -fx-font-weight: bold;"));
        btnLogin.setOnMouseExited(event ->
                btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;"));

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
    // SCENE 2: DASHBOARD (dimuat dari FXML + Error Handling)
    // =====================================================================
    private void bukaDashboard(String namaPetugas) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/DashboardView.fxml"));
            Parent root = loader.load();

            DashboardController controller = loader.getController();
            controller.initData(coreCenter, namaPetugas, this::kembaliKeLogin);

            sceneDashboard = new Scene(root);
            primaryStage.setTitle("Computer Course - Dashboard Utama");
            primaryStage.setScene(sceneDashboard);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(820);
            primaryStage.setMinHeight(540);
            primaryStage.centerOnScreen();
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memuat Dashboard",
                    "FXML tidak dapat dimuat",
                    "Periksa path file FXML, fx:controller, dan nama fx:id.\n" + e);
            e.printStackTrace();
        }
    }

    private void kembaliKeLogin() {
        primaryStage.setTitle("Computer Course - Login Petugas");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.setWidth(420);
        primaryStage.setHeight(330);
        primaryStage.centerOnScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}