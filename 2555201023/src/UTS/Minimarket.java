/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
public class Minimarket {
    public static void main(String[] args) {

        // Nama produk
        String[] produk = {"Mie Instan", "Minuman", "Snack", "Sabun"};

        // Data penjualan [4 produk][7 hari]
        int[][] jual = {
            {12, 15, 10, 18, 20, 14, 16},  // Mie Instan
            { 8, 10, 12,  9, 11, 13,  7},  // Minuman
            {20, 18, 22, 25, 19, 21, 24},  // Snack
            { 5,  7,  6,  8,  5,  9,  6}   // Sabun
        };

        // a. Tampilkan tabel data penjualan
        System.out.println("===== DATA PENJUALAN MINIMARKET (7 HARI) =====");
        System.out.printf("%-12s", "Produk");
        for (int h = 1; h <= 7; h++) {
            System.out.printf("  H%d", h);
        }
        System.out.println("  Total");
        System.out.println("----------------------------------------------");

        // b. Hitung total tiap produk
        int maxTotal = 0;
        int indexMax = 0;

        for (int i = 0; i < 4; i++) {
            int total = 0;
            for (int j = 0; j < 7; j++) {
                total += jual[i][j];
            }

            // c. Cari produk dengan penjualan tertinggi
            if (total > maxTotal) {
                maxTotal = total;
                indexMax = i;
            }

            // Cetak baris produk
            System.out.printf("%-12s", produk[i]);
            for (int j = 0; j < 7; j++) {
                System.out.printf("%4d", jual[i][j]);
            }
            System.out.printf("%7d%n", total);
        }

        System.out.println("----------------------------------------------");
        System.out.println("Produk terlaris : " + produk[indexMax]);
        System.out.println("Total penjualan : " + maxTotal + " unit");
    }
}
