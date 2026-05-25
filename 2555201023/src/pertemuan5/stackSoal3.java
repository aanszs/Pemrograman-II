/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author aan
 */
import java.util.Scanner;
import java.util.Stack;

public class stackSoal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<String> halaman = new Stack<>();

        int pilihan;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Kunjungi Halaman");
            System.out.println("2. Undo (Kembali)");
            System.out.println("3. Tampilkan Halaman Saat Ini");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine(); // buang newline

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama halaman: ");
                    String page = input.nextLine();
                    halaman.push(page);
                    System.out.println("Berhasil mengunjungi: " + page);
                    break;

                case 2:
                    if (!halaman.isEmpty()) {
                        halaman.pop();
                        if (!halaman.isEmpty()) {
                            System.out.println("Kembali ke: " + halaman.peek());
                        } else {
                            System.out.println("Tidak ada halaman sebelumnya");
                        }
                    } else {
                        System.out.println("Tidak ada halaman sebelumnya");
                    }
                    break;

                case 3:
                    if (!halaman.isEmpty()) {
                        System.out.println("Halaman saat ini: " + halaman.peek());
                    } else {
                        System.out.println("Belum ada halaman");
                    }
                    break;

                case 0:
                    System.out.println("Program selesai");
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilihan != 0);
    }
}