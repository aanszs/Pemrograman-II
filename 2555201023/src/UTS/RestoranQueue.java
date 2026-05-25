/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class RestoranQueue {
    public static void main(String[] args) {

        Queue<String> antrean = new LinkedList<>();
        Scanner input = new Scanner(System.in);

        int pilihan;

        do {
            System.out.println("\n==============================");
            System.out.println(" PROGRAM ANTREAN RESTORAN ");
            System.out.println("==============================");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Tampilkan Antrean");
            System.out.println("3. Proses Pesanan Pertama");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    System.out.print("Masukkan nama pelanggan : ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan nama makanan : ");
                    String makanan = input.nextLine();

                    // Menyimpan nama dan makanan dalam antrean
                    antrean.add(nama + " memesan " + makanan);

                    System.out.println("Pesanan berhasil ditambahkan!");
                    break;

                case 2:
                    System.out.println("\nDaftar Antrean Pesanan:");

                    if (antrean.isEmpty()) {
                        System.out.println("Antrean kosong.");
                    } else {
                        for (String pesanan : antrean) {
                            System.out.println("- " + pesanan);
                        }
                    }
                    break;

                case 3:
                    if (antrean.isEmpty()) {
                        System.out.println("Tidak ada antrean.");
                    } else {
                        String diproses = antrean.poll();

                        System.out.println("Pesanan sedang diproses:");
                        System.out.println(diproses);
                    }

                    System.out.println("\nAntrean Setelah Pelayanan:");
                    if (antrean.isEmpty()) {
                        System.out.println("Antrean kosong.");
                    } else {
                        for (String pesanan : antrean) {
                            System.out.println("- " + pesanan);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 4);

        input.close();
    }
}