/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_4;

/**
 *
 * @author aan
 */
import java.util.Scanner;

public class sistemAtmEnkapsulasi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        rekeningEnkapsulasi rekening = new rekeningEnkapsulasi(
                "1234567890", 1234, 1000000);

        nasabahEnkapsulasi nasabah = new nasabahEnkapsulasi(
                "Aan", "Blitar", "081234567890", rekening);

        atmEnkapsulasi atm = new atmEnkapsulasi();

        // LOGIN AWAL

        // LOGIN AWAL
        System.out.println("=== LOGIN ATM ===");

        int kesempatan = 0;
        boolean loginBerhasil = false;

        while (kesempatan < 3 && !loginBerhasil) {
            System.out.print("Masukkan PIN ATM: ");
            int pinLogin = input.nextInt();

            if (atm.cekPin(nasabah.getRekening(), pinLogin)) {
                loginBerhasil = true;
                System.out.println("Login berhasil!");
                System.out.println("Selamat datang, " + nasabah.getNama());
            } else {
                kesempatan++;

                System.out.println("PIN salah! Percobaan ke-"
                        + kesempatan + " dari 3.");

                if (kesempatan < 3) {
                    System.out.println("Silakan coba lagi.");
                }
            }
        }

        if (!loginBerhasil) {
            System.out.println("PIN salah 3 kali. Akses ATM diblokir.");
            input.close();
            return;
        }

        int pilihan;

        do {
            System.out.println("\n=== MENU ATM ===");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            if (pilihan >= 1 && pilihan <= 3) {
                double nominal = 0;

                if (pilihan == 2 || pilihan == 3) {
                    System.out.print("Masukkan nominal: Rp");
                    nominal = input.nextDouble();
                }

                // KONFIRMASI PIN SETIAP TRANSAKSI
                System.out.print("Masukkan PIN ATM: ");
                int pin = input.nextInt();

                rekeningEnkapsulasi rek = nasabah.getRekening();

                if (atm.cekPin(rek, pin)) {
                    switch (pilihan) {
                        case 1:
                            atm.cekSaldo(rek);
                            break;
                        case 2:
                            atm.setorTunai(rek, nominal);
                            break;
                        case 3:
                            atm.tarikTunai(rek, nominal);
                            break;
                    }
                } else {
                    System.out.println(
                            "PIN salah! Transaksi dibatalkan.");
                }

            } else if (pilihan != 4) {
                System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 4);

        System.out.println("Terima kasih telah menggunakan ATM.");
        input.close();
    }
}

