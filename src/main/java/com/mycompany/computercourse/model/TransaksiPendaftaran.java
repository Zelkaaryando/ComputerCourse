package com.mycompany.computercourse.model;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class TransaksiPendaftaran {
    
    public static final String DEFAULT_FILE_LOG = "log_transaksi.txt";

    public static void prosesDaftar(Peserta peserta, Paket paket) throws IOException {
        catatTransaksi(peserta, paket, LocalDate.now(), DEFAULT_FILE_LOG);
    }

    // Mengembalikan ringkasan struk agar dapat ditampilkan pada Alert GUI sekaligus mencatat log .txt
    public static String catatTransaksi(Peserta peserta, Paket paket, LocalDate tanggalDaftar, String pathLog) throws IOException{
        StringBuilder struk = new StringBuilder();
        struk.append("Pendaftar : ").append(peserta.getNama()).append(" (").append(peserta.getId()).append(")\n");
        struk.append("Item     : ").append(paket.getNama()).append("\n");
        struk.append("Tanggal  : ").append(tanggalDaftar).append("\n");
        struk.append("Status   : Berhasil dicatat di sistem.\n");

        if (paket instanceof DapatPraktik) {
            ((DapatPraktik) paket).lakukanPraktik();
            struk.append("Catatan  : paket fisik wajib diserahkan di meja administrasi.");
        } else {
            struk.append("Catatan  : paket digital diakses langsung melalui aplikasi.");
        }

        try (FileWriter pipaTulis = new FileWriter(pathLog, true)) {
            String log = "[" + tanggalDaftar + "] Pendaftar: " + peserta.getNama()
                    + " (" + peserta.getId() + ") | Item: " + paket.getNama() + "\n";
            pipaTulis.write(log);
            
        }

        return struk.toString();
    }
}