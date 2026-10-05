package com.mycompany.computercourse;

import java.util.Scanner;

public class ComputerCourse {
    
    public static void cariPaket(String nama, Paket[] daftarPaket, int jumlahPaket) {
        System.out.println("Mencari kursus dengan Nama: " + nama);
        boolean ditemukan = false;
        for (int i = 0; i < jumlahPaket; i++) {
            if (daftarPaket[i].getNama().equalsIgnoreCase(nama)) {
                System.out.print("- Ditemukan: ");
                daftarPaket[i].tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) System.out.println("Paket tidak ditemukan.");
    }
    
    public static void cariPaket(int durasi, Paket[] daftarPaket, int jumlahPaket) {
        System.out.println("Mencari kursus dengan durasi: " + durasi);
        boolean ditemukan = false;
        for (int i = 0; i < jumlahPaket; i++) {
            if (daftarPaket[i].getDurasi() == durasi) {
                System.out.print("- Ditemukan: ");
                daftarPaket[i].tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) System.out.println("Paket tidak ditemukan.");
    }

    public static void simulasiBelajar(Paket item) {
        item.metodeBelajar();
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Paket[] daftarPaket = new Paket[10];
        
        int jumlahPaket = 0;
        Boolean isRunning = true;
        
        System.out.println("========================================");
        System.out.println("       Welcome to Computer Course       ");
        System.out.println("========================================");
        
        while (isRunning) {
            System.out.println("\nLaman Menu Utama:");
            System.out.println("1. Tambah Paket");
            System.out.println("2. Lihat Jenis Paket");
            System.out.println("3. Cari Paket");
            System.out.println("4. Keluar");
            System.out.printf("Pilih menu 1 - 4!: ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine();
            
            switch(pilihan) {
                case 1 -> {
                    if (jumlahPaket < daftarPaket.length) {
                        System.out.println("\n-- Pilih Jenis Paket --");
                        System.out.println("1. Kursus Word");
                        System.out.println("2. Kursus Excel");
                        System.out.println("3. Kursus Ppt");
                        System.out.print("Pilihan (1/2/3): ");
                        
                        int jenis = scanner.nextInt();
                        scanner.nextLine();
                        
                        System.out.print("Masukkan nama: ");
                        String namaBaru = scanner.nextLine();
                        
                        System.out.print("Masukkan Tutor: ");
                        String tutorBaru = scanner.nextLine();
                        
                        System.out.print("Masukkan durasi: ");
                        int durasiBaru = scanner.nextInt();
                        scanner.nextLine();
                        
                        if (jenis == 1) {
                            System.out.println("Masukkan Jumlah Materi:");
                            int materi = scanner.nextInt();
                            scanner.nextLine();
                            daftarPaket[jumlahPaket] = new KursusWord(namaBaru, tutorBaru, durasiBaru, materi);
                        } else if (jenis == 2) {
                            System.out.println("Masukkan Jumlah Rumus: ");
                            int rumus = scanner.nextInt();
                            scanner.nextLine();
                            daftarPaket[jumlahPaket] = new KursusExcel(namaBaru, tutorBaru, durasiBaru, rumus);
                        } else if (jenis == 3) {
                            System.out.println("Masukkan Jenis Template: ");
                            String template = scanner.nextLine();
                            daftarPaket[jumlahPaket] = new KursusPpt(namaBaru, tutorBaru, durasiBaru, template);
                        }
                        
                        jumlahPaket++;
                        System.out.println("Berhasil! Paket ditambahkan.");
                    } else {
                        System.out.println("Maaf, daftar paket kursus sudah penuh!");
                    }
                }
           
                case 2 -> {
                    System.out.println("\n--- Daftar Paket di ComputerCourse ---");
                    if(jumlahPaket == 0) {
                        System.out.println("Belum ada kursus yang ditambahkan.");
                    } else {
                        for (int i = 0; i < jumlahPaket; i++) {
                            System.out.print((i + 1) + ". ");
                            daftarPaket[i].tampilkanInfo();
                            simulasiBelajar(daftarPaket[i]);
                            System.out.println("");
                        }
                        
                        System.out.println("\n* Total Paket yang terdaftar: " + Paket.totalPaketBerhasilDitambahkan);
                    }
                    System.out.print("Tekan Enter untuk melanjutkan...");
                    scanner.nextLine();
                }
                
                case 3 -> {
                    System.out.println("\n-- Fitur Cari Paket --");
                    System.out.println("1. Cari berdasarkan Nama");
                    System.out.println("2. Cari berdasarkan Durasi");
                    System.out.print("Pilih (1/2): ");
                    int modeCari = scanner.nextInt();
                    scanner.nextLine();
                    
                    if (modeCari == 1) {
                        System.out.print("Masukkan Nama: ");
                        String kataKunci = scanner.nextLine();
                        cariPaket(kataKunci, daftarPaket, jumlahPaket);
                    } else if (modeCari == 2){
                        System.out.print("Masukkan Durasi: ");
                        int angkaKunci = scanner.nextInt();
                        scanner.nextLine();
                        cariPaket(angkaKunci, daftarPaket, jumlahPaket);
                    } else {
                        System.out.println("Pilihan tidak valid.");
                    }
                    
                    System.out.print("Tekan Enter untuk melanjutkan...");
                    scanner.nextLine();
                }
                
                case 4 -> {
                    System.out.println("Terimakasih telah mengakses Computer Course");
                    isRunning = false;
                }

                default -> {
                    System.out.println("Perintah tidak valid. Harap masukkan angka 1-3.");
                    break;
                }
            }
        }
    }
}
        

   

