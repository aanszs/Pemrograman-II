/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_2_;

import java.util.Scanner;

public class AtmProsedural {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int pinBenar = 170307;
        int saldo = 5000000;
        int percobaan = 0;
        boolean pinOke = false;

        // ===== Cek PIN (maksimal 3 kali) =====
        while (percobaan < 3) {
            System.out.print("Masukkan PIN: ");
            int pin = input.nextInt();

            if (pin == pinBenar) {
                pinOke = true;
                break;
            } else {
                percobaan++;
                System.out.println("PIN salah!");
            }
        }

        if (pinOke == false) {
            System.out.println("ATM Anda diblokir.");
            return; // program selesai
        }

        // ===== Menu utama =====
        boolean lanjut = true;

        while (lanjut) {
            System.out.println();
            System.out.println("===== MENU ATM =====");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Tarik Tunai");
            System.out.println("3. Setor Tunai");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.println("Saldo Anda: Rp " + saldo);

            } else if (pilihan == 2) {
                System.out.print("Jumlah tarik tunai: Rp ");
                int tarik = input.nextInt();

                if (tarik > saldo) {
                    System.out.println("Saldo tidak cukup!");
                } else {
                    saldo = saldo - tarik;
                    System.out.println("Berhasil. Sisa saldo: Rp " + saldo);
                }

            } else if (pilihan == 3) {
                System.out.print("Jumlah setor tunai: Rp ");
                int setor = input.nextInt();

                saldo = saldo + setor;
                System.out.println("Berhasil. Saldo sekarang: Rp " + saldo);

            } else if (pilihan == 4) {
                lanjut = false;

            } else {
                System.out.println("Pilihan tidak valid!");
            }

            // ===== Transaksi lainnya (hanya untuk menu 1, 2, 3) =====
            if (pilihan >= 1 && pilihan <= 3) {
                System.out.println();
                System.out.println("Transaksi lainnya?");
                System.out.println("1. Ya");
                System.out.println("2. Selesai");
                System.out.print("Pilih: ");
                int lagi = input.nextInt();

                if (lagi == 2) {
                    lanjut = false;
                }
            }
        }

        System.out.println("Terima kasih telah menggunakan ATM.");
    }
}








