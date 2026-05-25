/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
public class SortingHarga {
    public static void main(String[] args) {

        // Data produk dan harga
        String[] produk = {
            "Laptop", "Mouse", "Keyboard", "Printer", "Monitor",
            "Flashdisk", "Speaker", "Headset", "Webcam", "Router"
        };

        int[] harga = {
            7500000, 150000, 300000, 1200000, 2000000,
            80000, 450000, 350000, 250000, 500000
        };

        // Tampil data sebelum sorting
        System.out.println("==============================================");
        System.out.println("      DATA PRODUK SEBELUM SORTING");
        System.out.println("==============================================");
        System.out.printf("%-5s %-15s %-15s\n", "No", "Produk", "Harga");
        System.out.println("----------------------------------------------");

        for (int i = 0; i < produk.length; i++) {
            System.out.printf("%-5d %-15s Rp%,d\n",
                    (i + 1), produk[i], harga[i]);
        }

        // Bubble Sort
        for (int i = 0; i < harga.length - 1; i++) {
            for (int j = 0; j < harga.length - i - 1; j++) {

                if (harga[j] > harga[j + 1]) {

                    // Tukar harga
                    int tempHarga = harga[j];
                    harga[j] = harga[j + 1];
                    harga[j + 1] = tempHarga;

                    // Tukar produk
                    String tempProduk = produk[j];
                    produk[j] = produk[j + 1];
                    produk[j + 1] = tempProduk;
                }
            }
        }

        // Tampil data setelah sorting
        System.out.println("\n==============================================");
        System.out.println(" DATA PRODUK SETELAH SORTING ");
        System.out.println("==============================================");
        System.out.printf("%-5s %-15s %-15s\n", "No", "Produk", "Harga");
        System.out.println("----------------------------------------------");

        for (int i = 0; i < produk.length; i++) {
            System.out.printf("%-5d %-15s Rp%,d\n",
                    (i + 1), produk[i], harga[i]);
        }
    }
}