import java.util.Scanner;

/**
 * Sistem Lampu Otomatis (simulasi console)
 * Project UTS Algoritma Pemrograman - Teknik Elektro
 *
 * Aturan keputusan:
 *   Lampu MENYALA hanya jika ruangan GELAP dan ADA ORANG.
 *   Selain itu lampu MATI untuk menghemat energi.
 */
public class LampuOtomatis {

    // Konstanta kode pilihan
    static final int MENU_PERIKSA = 1;
    static final int MENU_KELUAR = 2;
    static final int TERANG = 1;
    static final int GELAP = 2;
    static final int ADA_ORANG = 1;
    static final int TIDAK_ADA_ORANG = 2;

    // Membaca satu bilangan bulat dari pengguna.
    // Jika yang diketik bukan angka, dikembalikan -1 supaya
    // diperlakukan sebagai input tidak valid oleh pemanggil.
    static int bacaAngka(Scanner input) {
        if (!input.hasNextLine()) {      // input habis (mis. dari file)
            System.out.println("Input berakhir. Program dihentikan.");
            System.exit(0);
        }
        String teks = input.nextLine().trim();
        try {
            return Integer.parseInt(teks);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Menampilkan menu utama
    static void tampilkanMenu() {
        System.out.println();
        System.out.println("===== SISTEM LAMPU OTOMATIS =====");
        System.out.println("1. Periksa kondisi ruangan");
        System.out.println("2. Keluar");
        System.out.print("Pilih menu: ");
    }

    // Proses menu 1: baca kondisi cahaya dan keberadaan orang,
    // lalu tentukan status lampu.
    static void periksaKondisiRuangan(Scanner input) {
        String statusLampu;

        // --- Input kondisi cahaya (diulang sampai valid) ---
        System.out.println("Kondisi cahaya:");
        System.out.println("1. Terang");
        System.out.println("2. Gelap");
        System.out.print("Masukkan kondisi cahaya: ");
        int kondisiCahaya = bacaAngka(input);
        while (kondisiCahaya < 1 || kondisiCahaya > 2) {
            System.out.println("Input kondisi cahaya tidak valid");
            System.out.print("Masukkan kondisi cahaya: ");
            kondisiCahaya = bacaAngka(input);
        }

        // --- Input keberadaan orang (diulang sampai valid) ---
        System.out.println("Apakah ada orang di ruangan?");
        System.out.println("1. Ada orang");
        System.out.println("2. Tidak ada orang");
        System.out.print("Masukkan keberadaan orang: ");
        int adaOrang = bacaAngka(input);
        while (adaOrang < 1 || adaOrang > 2) {
            System.out.println("Input keberadaan orang tidak valid");
            System.out.print("Masukkan keberadaan orang: ");
            adaOrang = bacaAngka(input);
        }

        // --- Keputusan lampu ---
        if (kondisiCahaya == GELAP && adaOrang == ADA_ORANG) {
            statusLampu = "MENYALA";
            System.out.println("Ruangan gelap dan terdapat orang");
            System.out.println("Lampu dinyalakan");
        } else {
            statusLampu = "MATI";
            System.out.println("Lampu dimatikan untuk menghemat energi");
        }

        System.out.println("Status lampu: " + statusLampu);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        // Perulangan menu utama: berhenti hanya jika pengguna memilih 2
        do {
            tampilkanMenu();
            pilihan = bacaAngka(input);

            if (pilihan == MENU_PERIKSA) {
                periksaKondisiRuangan(input);
            } else if (pilihan == MENU_KELUAR) {
                System.out.println("Program selesai");
            } else {
                System.out.println("Pilihan menu tidak valid");
            }
        } while (pilihan != MENU_KELUAR);

        input.close();
    }
}
