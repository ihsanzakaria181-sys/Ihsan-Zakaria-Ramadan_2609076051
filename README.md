# Ihsan-Zakaria-Ramadan_2609076051
Tugas UTS Algoritma Pemrograman
Project UTS Algoritma Pemrograman: Sistem Lampu Otomatis (Java)
3 Des 2026 · @Ihsan

Latar Belakang
Lampu yang menyala di ruangan kosong atau di ruangan yang sudah terang adalah pemborosan energi listrik yang sering terjadi di rumah, kampus, dan perkantoran. Penggunaan lampu secara manual bergantung pada kebiasaan penghuni: lampu sering lupa dimatikan saat ruangan ditinggalkan, atau dinyalakan padahal cahaya alami sudah cukup.
Bidang Teknik Elektro menjawab masalah ini dengan sistem kontrol otomatis. Sistem membaca dua kondisi, yaitu tingkat cahaya ruangan (terang atau gelap) dan keberadaan orang, lalu mengambil keputusan menyalakan atau mematikan lampu. Lampu hanya menyala jika ruangan gelap dan ada orang. Pada sistem nyata, kedua kondisi itu dibaca oleh sensor cahaya (LDR) dan sensor gerak (PIR). Pada proyek ini keduanya disimulasikan lewat input pengguna, sehingga logika keputusannya bisa dipelajari dan diuji tanpa perangkat keras.
Program dibuat dengan bahasa Java sebagai aplikasi console. Program memakai menu utama, validasi input, percabangan (if-else), operator logika (&&), dan perulangan (while), yaitu konsep dasar mata kuliah Algoritma Pemrograman. Alur program disusun lebih dulu dalam pseudocode dan flowchart, lalu diterjemahkan ke kode Java agar ketiganya konsisten.

Algoritma
Algoritma berjalan dalam perulangan menu: pengguna memilih memeriksa ruangan atau keluar, dan setelah satu proses selesai program kembali ke menu. Saat memeriksa ruangan, program membaca kondisi cahaya dan keberadaan orang. Setiap input diulang sampai bernilai 1 atau 2. Lampu menyala hanya jika cahaya = 2 (gelap) dan orang = 1 (ada orang).
Variabel
Variabel
Tipe
Keterangan
pilihan
integer
Pilihan menu utama (1 = periksa ruangan, 2 = keluar)
kondisiCahaya
integer
1 = terang, 2 = gelap
adaOrang
integer
1 = ada orang, 2 = tidak ada orang
statusLampu
string
"MENYALA" atau "MATI"

Pseudocode
MULAI
  ULANGI
    OUTPUT "===== SISTEM LAMPU OTOMATIS ====="
    OUTPUT "1. Periksa kondisi ruangan"
    OUTPUT "2. Keluar"
    OUTPUT "Pilih menu:"
    INPUT pilihan

    JIKA pilihan = 1 MAKA
      OUTPUT "Kondisi cahaya:", "1. Terang", "2. Gelap"
      INPUT kondisiCahaya
      SELAMA kondisiCahaya < 1 ATAU kondisiCahaya > 2 LAKUKAN
        OUTPUT "Input kondisi cahaya tidak valid"
        INPUT kondisiCahaya
      AKHIR SELAMA

      OUTPUT "Apakah ada orang di ruangan?", "1. Ada orang", "2. Tidak ada orang"
      INPUT adaOrang
      SELAMA adaOrang < 1 ATAU adaOrang > 2 LAKUKAN
        OUTPUT "Input keberadaan orang tidak valid"
        INPUT adaOrang
      AKHIR SELAMA

      JIKA kondisiCahaya = 2 DAN adaOrang = 1 MAKA
        statusLampu <- "MENYALA"
        OUTPUT "Ruangan gelap dan terdapat orang"
        OUTPUT "Lampu dinyalakan"
      JIKA TIDAK
        statusLampu <- "MATI"
        OUTPUT "Lampu dimatikan untuk menghemat energi"
      AKHIR JIKA
      OUTPUT "Status lampu: ", statusLampu

    JIKA TIDAK, JIKA pilihan = 2 MAKA
      OUTPUT "Program selesai"

    JIKA TIDAK
      OUTPUT "Pilihan menu tidak valid"
    AKHIR JIKA
  SAMPAI pilihan = 2
SELESAI
Tabel keputusan lampu
kondisiCahaya
adaOrang
statusLampu
1 (terang)
1 (ada orang)
MATI
1 (terang)
2 (tidak ada orang)
MATI
2 (gelap)
1 (ada orang)
MENYALA
2 (gelap)
2 (tidak ada orang)
MATI
Flowchart
Flowchart di bawah ini adalah dasar program. Kode Java dan pseudocode di dokumen ini disusun mengikuti alurnya, termasuk teks pesan pada setiap kotak OUTPUT.
<img width="1717" height="2576" alt="image" src="https://github.com/user-attachments/assets/9b073a8d-d756-4e1a-9104-b913cbdbb01e" />
 
Cara membaca alur
1.  MULAI, lalu menu utama tampil dan pengguna memasukkan pilihan.
2.  Pilihan 1: program membaca kondisi cahaya (diulang jika bukan 1 atau 2), lalu keberadaan orang (diulang jika bukan 1 atau 2).
3.  Keputusan "kondisiCahaya = 2 DAN adaOrang = 1?": Ya menghasilkan MENYALA, Tidak menghasilkan MATI. Status lampu ditampilkan, lalu alur kembali ke menu utama.
4.  Pilihan 2: program menampilkan "Program selesai" lalu SELESAI.
5.  Pilihan lain: tampil "Pilihan menu tidak valid", lalu kembali ke menu utama.
Simbol yang dipakai
Simbol
Fungsi pada flowchart
Oval (terminator)
MULAI dan SELESAI
Jajar genjang
INPUT dan OUTPUT
Belah ketupat
Keputusan dan validasi (Ya/Tidak)
Persegi panjang
Proses, yaitu pengisian statusLampu
Panah
Arah alur, termasuk garis kembali untuk perulangan
Studi Kasus
Delapan skenario dijalankan pada program yang sudah dikompilasi. Keempat kombinasi cahaya dan keberadaan orang menghasilkan status lampu yang sama dengan tabel keputusan. Input tidak valid ditolak dan diminta ulang tanpa program berhenti. Urutan input pada kolom Input dimulai dari menu utama.
No.
Skenario
Input (berurutan)
Output yang diharapkan
Output aktual
Status
1
Gelap dan ada orang
1, 2, 1, 2
Lampu menyala
Ruangan gelap dan terdapat orang; Lampu dinyalakan; Status lampu: MENYALA
Berhasil
2
Terang dan ada orang
1, 1, 1, 2
Lampu mati
Lampu dimatikan untuk menghemat energi; Status lampu: MATI
Berhasil
3
Gelap dan tidak ada orang
1, 2, 2, 2
Lampu mati
Lampu dimatikan untuk menghemat energi; Status lampu: MATI
Berhasil
4
Terang dan tidak ada orang
1, 1, 2, 2
Lampu mati
Lampu dimatikan untuk menghemat energi; Status lampu: MATI
Berhasil
5
Pilihan menu tidak valid
5, abc, 2
Pesan kesalahan, kembali ke menu
Pilihan menu tidak valid (dua kali), lalu Program selesai
Berhasil
6
Kondisi cahaya tidak valid
1, 7, 0, 2, 1, 2
Input diulang sampai valid
Input kondisi cahaya tidak valid (dua kali); lanjut ke input orang; Status lampu: MENYALA
Berhasil
7
Keberadaan orang tidak valid
1, 2, 9, x, 1, 2
Input diulang sampai valid
Input keberadaan orang tidak valid (dua kali); Status lampu: MENYALA
Berhasil
8
Dua proses berturut-turut
1, 2, 1, 1, 1, 2, 2
Kembali ke menu setelah tiap proses
Proses pertama MENYALA, proses kedua MATI, menu tampil kembali, lalu keluar
Berhasil
Contoh tampilan untuk skenario 1 (gelap dan ada orang):
===== SISTEM LAMPU OTOMATIS =====
1. Periksa kondisi ruangan
2. Keluar
Pilih menu: 1
Kondisi cahaya:
1. Terang
2. Gelap
Masukkan kondisi cahaya: 2
Apakah ada orang di ruangan?
1. Ada orang
2. Tidak ada orang
Masukkan keberadaan orang: 1
Ruangan gelap dan terdapat orang
Lampu dinyalakan
Status lampu: MENYALA

===== SISTEM LAMPU OTOMATIS =====
1. Periksa kondisi ruangan
2. Keluar
Pilih menu: 2
Program selesai
Kode Program Java
Simpan sebagai LampuOtomatis.java, kompilasi dengan javac LampuOtomatis.java, lalu jalankan dengan java LampuOtomatis. Setiap bagian kode mengikuti simbol pada flowchart: menu utama (do-while), validasi input (while), dan keputusan lampu (if-else dengan operator &&).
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
Penjelasan bagian penting
Bagian kode
Fungsi
Simbol flowchart
do { ... } while (pilihan != MENU_KELUAR)
Mengulang menu sampai pengguna memilih keluar
Garis kembali ke atas menu
bacaAngka()
Membaca input; teks non-angka dianggap tidak valid (-1)
INPUT
while (kondisiCahaya < 1 || kondisiCahaya > 2)
Mengulang input cahaya sampai bernilai 1 atau 2
Belah ketupat validasi + panah balik ke INPUT
while (adaOrang < 1 || adaOrang > 2)
Mengulang input keberadaan orang sampai valid
Belah ketupat validasi + panah balik ke INPUT
if (kondisiCahaya == GELAP && adaOrang == ADA_ORANG)
Menyalakan lampu hanya jika kedua syarat terpenuhi
Belah ketupat "kondisiCahaya = 2 DAN adaOrang = 1"
else pada keputusan lampu
Mematikan lampu untuk menghemat energi
Cabang "Tidak"
