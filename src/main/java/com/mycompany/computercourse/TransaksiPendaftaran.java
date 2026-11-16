package com.mycompany.computercourse;

import java.io.FileWriter;
import java.io.IOException;

public class TransaksiPendaftaran {
    public static void prosesDaftar(Peserta peserta, Paket paket) {
        System.out.println("\n===== STRUK TRANSAKSI =====");
        System.out.println("Pendaptar : " + peserta.getNama() + " (" + peserta.getId() + ")");
        System.out.println("Item     : " + paket.getNama());
        System.out.println("Status   : Berhasil dicatat dalam sistem.");
        
        paket.metodeBelajar();
        
        if (paket instanceof DapatPraktik) {
            ((DapatPraktik) paket).lakukanPraktik();
        }
        System.out.println("===========================");
        
        try (FileWriter pipaTulis = new FileWriter("log_transaksi.txt", true)) {
            String log = "pendaptar: " + peserta.getNama() + " | Item: " + paket.getNama() + "\n";
            pipaTulis.write(log);
        } catch (IOException e) {
            System.out.println("Peringatan: Gagal menulis log transaksi ke file. " + e.getMessage());
        }
    }
}
