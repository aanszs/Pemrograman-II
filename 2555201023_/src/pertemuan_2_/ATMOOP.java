/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_2_;

/**
 *
 * @author aan
 */
import java.util.Scanner;

// ===== Class Rekening: menyimpan data dan aksi milik rekening =====
class Rekening {
    private int pin;
    private int saldo;

    // Constructor: dipanggil saat objek dibuat
    public Rekening(int pin, int saldo) {
        this.pin = pin;
        this.saldo = saldo;
    }

    public boolean cekPin(int pinInput) {
        return pinInput == pin;
    }

    public int getSaldo() {
        return saldo;
    }

    public boolean tarik(int jumlah) {
        if (jumlah > saldo) {
            return false; // saldo tidak cukup
        }
        saldo = saldo - jumlah;
        return true;
    }

    public void setor(int jumlah) {
        saldo = saldo + jumlah;
    }
}

// ===== Class utama: menu dan alur program =====
public class ATMOOP {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Membuat objek rekening dengan PIN 1234 dan saldo 5.000.000
        Rekening rekening = new Rekening(170307, 5000000);

        int percobaan = 0;
        boolean pinOke = false;

        // ===== Cek PIN (maksimal 3 kali) =====
        while (percobaan < 3) {
            System.out.print("Masukkan PIN: ");
            int pin = input.nextInt();

            if (rekening.cekPin(pin)) {
                pinOke = true;
                break;
            } else {
                percobaan++;
                System.out.println("PIN salah!");
            }
        }

        if (pinOke == false) {
            System.out.println("ATM Anda diblokir.");
            return;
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
                System.out.println("Saldo Anda: Rp " + rekening.getSaldo());

            } else if (pilihan == 2) {
                System.out.print("Jumlah tarik tunai: Rp ");
                int tarik = input.nextInt();

                if (rekening.tarik(tarik)) {
                    System.out.println("Berhasil. Sisa saldo: Rp " + rekening.getSaldo());
                } else {
                    System.out.println("Saldo tidak cukup!");
                }

            } else if (pilihan == 3) {
                System.out.print("Jumlah setor tunai: Rp ");
                int setor = input.nextInt();

                rekening.setor(setor);
                System.out.println("Berhasil. Saldo sekarang: Rp " + rekening.getSaldo());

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
