package com.mycompany.computercourse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ComputerCourse {
    
    public static void cariPaket(String nama, ArrayList<Paket> daftarPaket) throws PaketTidakDitemukanException { 
        System.out.println("Mencari kursus dengan Nama: " + nama);
        boolean ditemukan = false;
        
        for (int i = 0; i < daftarPaket.size(); i++) {
            if (daftarPaket.get(i).getNama().equalsIgnoreCase(nama)) {
                System.out.print("- Ditemukan: ");
                daftarPaket.get(i).tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new PaketTidakDitemukanException("Gagal: Paket dengan nama '" + nama + "' tidak ada dalam sistem.");
        }
    }
    
    public static void cariPaket(int durasi, ArrayList<Paket> daftarPaket) throws PaketTidakDitemukanException {
        System.out.println("Mencari kursus dengan durasi: " + durasi);
        boolean ditemukan = false;
        for (int i = 0; i < daftarPaket.size(); i++) {
            if (daftarPaket.get(i).getDurasi() == durasi) {
                System.out.print("- Ditemukan: ");
                daftarPaket.get(i).tampilkanInfo();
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
        ArrayList<Paket> daftarPaket = new ArrayList<>();
        
        HashMap<String, String> dataAnggota = new HashMap<>();
        
        Boolean isRunning = true;
        
        System.out.println("========================================");
        System.out.println("       Welcome to Computer Course       ");
        System.out.println("========================================");
        
        while (isRunning) {
            System.out.println("\nLaman Menu Utama:");
            System.out.println("1. Tambah Paket");
            System.out.println("2. Lihat Jenis Paket");
            System.out.println("3. Cari Paket (Demo Custom Exception)");
            System.out.println("4. Manajemen Anggota (Demo HashMap)");
            System.out.println("5. Keluar");
            System.out.printf("Pilih menu 1 - 5!: ");
            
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
                        String namaBaru = scanner.nextLine();
                        
                        System.out.print("Masukkan Tutor: ");
                            String tutorBaru = scanner.nextLine();
                        
                        System.out.print("Masukkan durasi: ");
                        int durasiBaru = scanner.nextInt();
                        scanner.nextLine();
             
                        try {   
                            if (jenis == 1) {
                                System.out.println("Masukkan Jumlah Materi:");
                                int materi = scanner.nextInt();
                                scanner.nextLine();
                                daftarPaket.add(new KursusWord(namaBaru, tutorBaru, durasiBaru, materi));
                            } else if (jenis == 2) {
                                System.out.println("Masukkan Jumlah Rumus: ");
                                int rumus = scanner.nextInt();
                                scanner.nextLine();
                                daftarPaket.add(new KursusExcel(namaBaru, tutorBaru, durasiBaru, rumus));
                            } else if (jenis == 3) {
                                System.out.println("Masukkan Jenis Template: ");
                                String template = scanner.nextLine();
                                daftarPaket.add(new KursusPpt(namaBaru, tutorBaru, durasiBaru, template));
                            } else {
                                System.out.println("Pilihan jenis paket tidak valid.");
                                break;
                            }
                            
                        System.out.println("Berhasil! Paket ditambahkan. (Total Paket: " + daftarPaket.size() + ")");
                        
                       
                    } catch (Exception e) {
                        System.out.println("Gagal menambahkan paket: " + e.getMessage());
                    }
                    }
           
                case 2 -> {
                    System.out.println("\n--- Daftar Paket di ComputerCourse ---");
                    if(daftarPaket.isEmpty()) {
                        System.out.println("Belum ada kursus yang ditambahkan.");
                    } else {
                        for (int i = 0; i < daftarPaket.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            daftarPaket.get(i).tampilkanInfo();
                        }
                    }
                }

                case 3 -> {
                    System.out.println("\n-- Fitur Cari Paket --");
                    System.out.println("Masukkan Nama: ");
                    String kataKunci = scanner.nextLine();
                    
                    try {
                        cariPaket(kataKunci, daftarPaket);
                    } catch (PaketTidakDitemukanException e) {
                        System.out.println("Peringatan: " + e.getMessage());
                    } finally {
                        System.out.println("-> Sesi pencarian selesai dieksekusi.");
                    }
                }
                
                case 4 -> {
                    System.out.println("\n-- Kelola Anggota (HashMap) --");
                    System.out.println("1. Tambah Anggota Baru");
                    System.out.println("2. Cari Anggota via NPM");
                    System.out.println("3. Tampilkan Semua Anggota");
                    System.out.println("Pilih: ");
                    int menuAnggota = scanner.nextInt();
                    scanner.nextLine();
                    
                     if (menuAnggota == 1) {
                        System.out.print("Masukkan NPM (sebagai Key): ");
                        String npm = scanner.nextLine();
                        System.out.print("Masukkan Nama Lengkap (sebagai Value): ");
                        String nama = scanner.nextLine();
                        
                        dataAnggota.put(npm, nama);
                        System.out.println("Berhasil menambahkan anggota!");
                        
                    } else if (menuAnggota == 2){
                        System.out.print("Masukkan NPM yang dicari: ");
                        String searchNpm = scanner.nextLine();
                        
                        if (dataAnggota.containsKey(searchNpm)) {
                            System.out.println("Ditemukan! Nama: " + dataAnggota.get(searchNpm));
                        } else {
                        System.out.println("Anggota dengan NPM tersebut tidak terdaftar.");
                    }
                    
                    } else if (menuAnggota == 3) {
                        System.out.println("Total Anggota Terdaftar: " + dataAnggota.size());
                        for (String keyNpm : dataAnggota.keySet()) {
                            System.out.println("- NPM: " + keyNpm + " | Nama: " + dataAnggota.get(keyNpm));
                        }
                    }    
                }
                
                case 5 -> {
                    System.out.println("Terimakasih telah mengakses Computer Course");
                    isRunning = false;
                }

                default -> {
                    System.out.println("Perintah tidak valid. Harap masukkan angka 1-3.");
                    break;
                }
                }

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}