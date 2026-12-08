/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_3;

/**
 *
 * @author aan
 */
import java.util.Scanner;

// CLASS 4: PROGRAM UTAMA
public class sistemAtm {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Membuat objek nasabah
        Nasabah nasabah = new Nasabah();
        nasabah.namaNasabah = "Aan";
        nasabah.alamat = "Blitar";
        nasabah.noIdentitas = "123456";

        // Membuat objek rekening
        Rekening rekening = new Rekening();
        rekening.noRekening = "001234";
        rekening.namaPemilik = nasabah.namaNasabah;

        // Membuat objek ATM
        Atm atm = new Atm();

        int percobaan = 0;
        boolean pinOke = false;

        // Pengecekan PIN maksimal 3 kali
        while (percobaan < 3) {
            System.out.print("Masukkan PIN: ");
            int pinInput = input.nextInt();

            if (atm.cekPin(rekening, pinInput)) {
                pinOke = true;
                break;
            } else {
                percobaan++;
                System.out.println("PIN salah!");
            }
        }

        // Jika PIN salah 3 kali
        if (!pinOke) {
            System.out.println("ATM Anda diblokir.");
            input.close();
            return;
        }

        // Informasi nasabah
        System.out.println("\n===== INFORMASI NASABAH =====");
        System.out.println("Nama           : "
                + nasabah.namaNasabah);
        System.out.println("Alamat         : "
                + nasabah.alamat);
        System.out.println("No. Identitas  : "
                + nasabah.noIdentitas);
        System.out.println("No. Rekening   : "
                + rekening.noRekening);
        System.out.println("Nama Pemilik   : "
                + rekening.namaPemilik);

        boolean lanjut = true;

        while (lanjut) {
            System.out.println("\n===== MENU ATM =====");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Tarik Tunai");
            System.out.println("3. Setor Tunai");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = input.nextInt();

            if (pilihan == 4) {
                lanjut = false;
                System.out.println("Terima kasih telah menggunakan ATM.");
                break;
            }

            if (pilihan < 1 || pilihan > 4) {
                System.out.println("Pilihan tidak valid!");
                continue;
            }

            double jumlah = 0;

            // Input jumlah uang terlebih dahulu
            if (pilihan == 2) {
                System.out.print("Jumlah tarik tunai: Rp ");
                jumlah = input.nextDouble();
            } else if (pilihan == 3) {
                System.out.print("Jumlah setor tunai: Rp ");
                jumlah = input.nextDouble();
            }

            // PIN dimasukkan setelah jumlah uang
            System.out.print("Masukkan PIN untuk transaksi: ");
            int pinTransaksi = input.nextInt();

            if (!atm.cekPin(rekening, pinTransaksi)) {
                System.out.println("PIN salah! Transaksi dibatalkan.");
                continue;
            }

            // Proses transaksi setelah PIN benar
            switch (pilihan) {
                case 1:
                    atm.cekSaldo(rekening);
                    break;

                case 2:
                    atm.tarikTunai(rekening, jumlah);
                    break;

                case 3:
                    atm.setorTunai(rekening, jumlah);
                    break;
            }
        }

        input.close();
    }
}
