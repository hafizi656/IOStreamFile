package bagian1.berkas;

import java.io.File;
import java.io.IOException;

public class LatihanMandiri1 {

    public static void main(String[] args) {

        // Nomor 1
        File laporan = new File("laporan.txt");

        if (laporan.exists()) {
            System.out.println("Berkas ada, ukuran: "
                    + laporan.length() + " byte");
        } else {
            System.out.println("Berkas laporan.txt tidak ditemukan.");
        }

        // Nomor 2
        File arsip = new File("arsip");

        if (arsip.mkdir()) {
            System.out.println("Folder arsip berhasil dibuat.");
        } else {
            System.out.println("Folder arsip gagal dibuat atau sudah ada.");
        }

        // Nomor 3
        File berkas = new File("sementara.txt");

        try {
            berkas.createNewFile();

            System.out.println("Sebelum dihapus, ada? "
                    + berkas.exists());

            berkas.delete();

            System.out.println("Sesudah dihapus, ada? "
                    + berkas.exists());

        } catch (IOException e) {
            System.out.println("Kesalahan: "
                    + e.getMessage());
        }
    }
}