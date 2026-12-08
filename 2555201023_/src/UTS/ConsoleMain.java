/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
import UTS.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Menjalankan TECHFIX melalui terminal/console sesuai kebutuhan UTS.
public class ConsoleMain {
    private static Scanner input = new Scanner(System.in);
    private static List<OrderServis> daftarOrder = new ArrayList<>();
    private static int nomorUrut = 1;

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n========== TECHFIX ==========");
            System.out.println("1. Tambah order baru");
            System.out.println("2. Tambah layanan servis");
            System.out.println("3. Lihat daftar order");
            System.out.println("4. Ubah status order");
            System.out.println("5. Cetak nota");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = bacaAngka();

            switch (pilihan) {
                case 1: tambahOrder(); break;
                case 2: tambahLayanan(); break;
                case 3: tampilkanOrder(); break;
                case 4: ubahStatus(); break;
                case 5: cetakNota(); break;
                case 0: System.out.println("Terima kasih telah menggunakan TECHFIX."); break;
                default: System.out.println("Menu tidak tersedia.");
            }
        } while (pilihan != 0);
    }

   private static void tambahOrder() {
        // Pilihan 1: hanya Laptop / PC
        System.out.println("\nJenis Perangkat:");
        System.out.println("1. Laptop");
        System.out.println("2. PC");
        System.out.print("Pilihan (1/2): ");
        int jenis = bacaAngka();
        if (jenis != 1 && jenis != 2) {
            System.out.println("Pilihan perangkat tidak tersedia.");
            return;
        }

        // Pertanyaan lanjutan langsung muncul sesuai pilihan
        boolean isGaming = false;
        boolean isRakitan = false;
        if (jenis == 1) {
            isGaming = bacaYaTidak("Apakah Laptop Gaming? (y/n): ");
        } else {
            boolean isBuiltUp = bacaYaTidak("Apakah PC Build Up? (y/n): ");
            isRakitan = !isBuiltUp; // kalau bukan Build Up, berarti Rakitan
        }

        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();
        System.out.print("Nomor HP (8-15 angka): ");
        String hp = input.nextLine();
        System.out.print("Merk dan tipe: ");
        String merk = input.nextLine();
        System.out.print("Keluhan: ");
        String keluhan = input.nextLine();

        if (nama.isEmpty() || hp.isEmpty() || merk.isEmpty() || keluhan.isEmpty()) {
            System.out.println("Semua data wajib diisi.");
            return;
        }
        if (hp.length() < 8 || hp.length() > 15) {
            System.out.println("Nomor HP harus 8 sampai 15 angka.");
            return;
        }
        for (int i = 0; i < hp.length(); i++) {
            if (!Character.isDigit(hp.charAt(i))) {
                System.out.println("Nomor HP hanya boleh berisi angka.");
                return;
            }
        }

        String kode = String.format("TFX-%03d", nomorUrut);
        Perangkat perangkat;
        if (jenis == 1) {
            perangkat = new Laptop(kode, nama, hp, merk, keluhan, isGaming);
        } else {
            perangkat = new KomputerPC(kode, nama, hp, merk, keluhan, isRakitan);
        }

        OrderServis orderBaru = new OrderServis(perangkat);
        daftarOrder.add(orderBaru);
        nomorUrut++;
        System.out.println("Order berhasil ditambahkan dengan kode " + kode);
    }
    private static void tambahLayanan() {
        OrderServis order = pilihOrder();
        if (order == null) return;
        System.out.print("Nama layanan: ");
        String nama = input.nextLine();
        System.out.print("Biaya layanan: ");
        double biaya = bacaDouble();
        if (nama.isEmpty() || biaya < 0) {
            System.out.println("Nama layanan harus diisi dan biaya tidak boleh negatif.");
            return;
        }
        order.tambahLayanan(new LayananServis(nama, biaya));
        System.out.println("Layanan berhasil ditambahkan.");
    }

    private static void tampilkanOrder() {
        if (daftarOrder.isEmpty()) {
            System.out.println("Belum ada order.");
            return;
        }
        for (int i = 0; i < daftarOrder.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarOrder.get(i).tampilkanRingkasan();
        }
    }

    private static void ubahStatus() {
        OrderServis order = pilihOrder();
        if (order == null) return;
        System.out.println("1. Menunggu Pengecekan");
        System.out.println("2. Sedang Dikerjakan");
        System.out.println("3. Selesai (Siap Diambil)");
        System.out.println("4. Sudah Diambil Pelanggan");
        System.out.print("Pilih status: ");
        int pilih = bacaAngka();
        String status;
        if (pilih == 1) status = "Menunggu Pengecekan";
        else if (pilih == 2) status = "Sedang Dikerjakan";
        else if (pilih == 3) status = "Selesai (Siap Diambil)";
        else if (pilih == 4) status = "Sudah Diambil Pelanggan";
        else {
            System.out.println("Pilihan status tidak tersedia.");
            return;
        }
        order.getUnit().setStatusOrder(status);
        System.out.println("Status berhasil diubah.");
    }

    private static void cetakNota() {
        OrderServis order = pilihOrder();
        if (order != null) order.cetakNotaLengkap();
    }

    private static OrderServis pilihOrder() {
        if (daftarOrder.isEmpty()) {
            System.out.println("Belum ada order.");
            return null;
        }
        tampilkanOrder();
        System.out.print("Masukkan nomor order: ");
        int nomor = bacaAngka();
        if (nomor < 1 || nomor > daftarOrder.size()) {
            System.out.println("Nomor order tidak ditemukan.");
            return null;
        }
        return daftarOrder.get(nomor - 1);
    }

    private static int bacaAngka() {
        String teks = input.nextLine();
        try {
            return Integer.parseInt(teks);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Membaca jawaban y/n, diulang sampai jawaban valid
    private static boolean bacaYaTidak(String pertanyaan) {
        while (true) {
            System.out.print(pertanyaan);
            String jawab = input.nextLine().trim();
            if (jawab.equalsIgnoreCase("y")) return true;
            if (jawab.equalsIgnoreCase("n")) return false;
            System.out.println("Jawab dengan y atau n saja.");
        }
    }

    private static double bacaDouble() {
        String teks = input.nextLine();
        try {
            return Double.parseDouble(teks);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
