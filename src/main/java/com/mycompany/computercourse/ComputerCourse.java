package com.mycompany.computercourse;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ComputerCourse {

    public static void simulasiBelajar(Paket item) {
        item.metodeBelajar();
    }
    
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        CourseCenter coreCenter  = new  CourseCenter("Course Center Official");
        coreCenter.bukaCourseCenter();
        coreCenter.muatDataDariFile();
        
        boolean isRunning = true;
        
        System.out.println("========================================");
        System.out.println("       Welcome to Computer Course       ");
        System.out.println("========================================");
        
        while (isRunning) {
            System.out.println("\nLaman Menu Utama:");
            System.out.println("1. Tambah Paket");
            System.out.println("2. Lihat Jenis Paket");
            System.out.println("3. Cari Paket");
            System.out.println("4. Manajemen Anggota");
            System.out.println("5. Pendaftaran");
            System.out.println("6. Baca File Log Transaksi (Demo File I/O Teks)");
            System.out.println("7. Simpan & Keluar");
            System.out.printf("Pilih menu 1 - 7!: ");
            
            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();
            
                switch(pilihan) {
                    case 1 -> {
                        System.out.println("\n-- Pilih Jenis Paket --");
                        System.out.println("1. Kursus Word");
                        System.out.println("2. Kursus Excel");
                        System.out.println("3. Kursus Ppt");
                        System.out.print("Pilihan (1/2/3): ");
            
                        int jenis = scanner.nextInt();
                        scanner.nextLine();
                        
                        System.out.print("Masukkan nama: ");
                        String nama = scanner.nextLine();
                        
                        System.out.print("Masukkan Tutor: ");
                            String tutor = scanner.nextLine();
                        
                        System.out.print("Masukkan durasi: ");
                        int durasi = scanner.nextInt();
                        scanner.nextLine();
                
                        if (jenis == 1) {
                            System.out.print("Masukkan Jumlah Materi:");
                            coreCenter.tambahPaket(new KursusWord(nama, tutor, durasi, scanner.nextInt())); 
                        } else if (jenis == 2) {
                            System.out.println("Masukkan Jumlah Rumus: ");
                            coreCenter.tambahPaket(new KursusExcel(nama, tutor, durasi, scanner.nextInt()));
                        } else if (jenis == 3) {
                            System.out.println("Masukkan Jenis Template: ");
                            coreCenter.tambahPaket(new KursusPpt(nama, tutor, durasi, scanner.nextLine()));
                        }
                    }
           
                case 2 -> {
                    System.out.println("\n--- Daftar Paket di ComputerCourse ---");
                    coreCenter.lihatSemuaPaket();
                }

                case 3 -> {
                    System.out.println("\n-- Fitur Cari Paket --");
                    System.out.println("Masukkan Nama: ");
                    String kataKunci = scanner.nextLine();
                    
                    try {
                        coreCenter.cariPaket(kataKunci);
                    } catch (PaketTidakDitemukanException e) {
                        System.out.println("Peringatan: " + e.getMessage());
                    }
                }
                
                case 4 -> {
                    System.out.println("\n-- Kelola Anggota --");
                    System.out.println("1. Tambah Anggota");
                    System.out.println("2. Cari Anggota");
                    System.out.println("3. Lihat Semua ");
                    System.out.println("Pilih: ");
                    int menuP = scanner.nextInt();
                    scanner.nextLine();
                    
                    if (menuP == 1) {
                        System.out.print("Masukkan NPM (sebagai Key): ");
                        String id = scanner.nextLine();
                        System.out.print("Masukkan Nama Lengkap (sebagai Value): ");
                        String nama = scanner.nextLine();
                        coreCenter.tambahPeserta(new Peserta(id, nama));
                        
                    } else if (menuP == 2){
                        System.out.print("Masukkan NPM yang dicari: ");
                        coreCenter.cariPeserta(scanner.nextLine());
                      
                    } else if (menuP == 3) {
                        coreCenter.lihatSemuaPeserta();
                    }    
                }
                
                case 5 -> {
                    System.out.println("\n-- Sistem Pendaftaran (Asosiasi) --");
                    System.out.print("Masukkan ID pendaptar: ");
                    String inputId = scanner.nextLine();
                    
                    Peserta pendaftar = coreCenter.getPeserta(inputId);
                    
                    if (pendaftar == null) {
                        System.out.println("Gagal: Peserta belum terdaftar!");
                    } else if (coreCenter.getJumlahPaket() == 0) {
                        System.out.println("Gagal: Belum ada paket yang bisa didaftar.");
                    } else {
                        coreCenter.lihatSemuaPaket();
                        System.out.println("Pilih Nomor Paket yang ingin anda ambil: ");
                        int noPaket = scanner.nextInt() - 1;
                        scanner.nextLine();
                        
                        if (noPaket >= 0 && noPaket < coreCenter.getJumlahPaket()) {
                            Paket itemDaftar = coreCenter.getPaketInt(noPaket);
                            
                            TransaksiPendaftaran.prosesDaftar(pendaftar, itemDaftar);
                        } else {
                            System.out.println("Nomor paket tidak valid!");
                        }
                                
                    }
                }
                
                case 6 -> {
                    System.out.println("Terimakasih telah mengakses Computer Course");
                    isRunning = false;
                }
                
                case 7 -> {
                    System.out.println("Menyimpan sesi ke database internal...");
                    coreCenter.simpanDataKeFile();
                    System.out.println("Terima kasih telah menggunakan Computer Course!");
                    isRunning = false;
                }

                default -> {
                    System.out.println("Perintah tidak valid. Harap masukkan angka 1-6.");
                }    
            }
        } catch (InputMismatchException e) {
            System.out.println("Input tidak valid! Harap masukkan angka.");
            scanner.nextLine();
        }
    }
        scanner.close();
    }
}
