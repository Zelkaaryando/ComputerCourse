# ComputerCourse — Aplikasi Manajemen Lembaga Kursus Komputer (JavaFX MVC)

Aplikasi desktop berbasis JavaFX untuk mengelola paket kursus komputer (`KursusWord`, `KursusExcel`, `KursusPpt`), data peserta, serta transaksi pendaftaran dengan penerapan prinsip **Separation of Concerns (SoC)**, arsitektur **Model-View-Controller (MVC)**, dan persistensi data berbasis **File I/O** (`.dat` dan `.txt`).

## Arsitektur Paket (MVC)
- `com.mycompany.computercourse` — Bootstrapper aplikasi (`Launcher`, `ComputerCourse`) untuk inisialisasi Model dan *Dependency Injection* ke Controller.
- `com.mycompany.computercourse.model` — Entitas domain (`Paket`, `KursusWord`, `KursusExcel`, `KursusPpt`, `Peserta`), interface/fitur kursus, layanan transaksi (`TransaksiPendaftaran`), serta pengelola data/File I/O (`CourseCenter`).
- `com.mycompany.computercourse.view` — Utilitas dialog UI (`DialogHelper`) serta tampilan deklaratif FXML pada `src/main/resources/fxml/` (`LoginView.fxml`, `DashboardView.fxml`).
- `com.mycompany.computercourse.controller` — Pengendali interaksi pengguna, validasi form, dan sinkronisasi View (`LoginController`, `DashboardController`).
- `com.mycompany.computercourse.test` — Pengujian unit dan integrasi lapisan Model (`ModelTest`).

## Prasyarat Sistem
- Java Development Kit (JDK) sesuai konfigurasi `pom.xml`
- JavaFX (dikelola melalui Maven)
- Apache Maven / IDE (Apache NetBeans, IntelliJ IDEA, atau VS Code)

## Cara Menjalankan Aplikasi & Pengujian
1. Jalankan aplikasi JavaFX menggunakan Maven:
   mvn clean javafx:run
2. Jalankan pengujian lapisan Model (`ModelTest.java`) dengan opsi VM `-ea` (*Enable Assertions*) untuk memverifikasi seluruh skenario unit & integrasi.
