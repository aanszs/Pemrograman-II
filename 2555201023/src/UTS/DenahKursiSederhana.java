/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
public class DenahKursiSederhana {
    public static void main(String[] args) {

        int[][] kursi = {
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0}
        };

        // Tampilkan denah sebelum diisi
        System.out.println("=== DENAH SEBELUM DIISI ===");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(kursi[i][j] + " ");
            }
            System.out.println();
        }

        // Isi beberapa kursi
        kursi[0][0] = 1;
        kursi[1][2] = 1;
        kursi[2][4] = 1;
        kursi[3][1] = 1;
        kursi[4][3] = 1;

        // Tampilkan denah sesudah diisi
        System.out.println("\n=== DENAH SESUDAH DIISI ===");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(kursi[i][j] + " ");
            }
            System.out.println();
        }

        // Hitung kursi kosong dan terisi
        int kosong = 0, terisi = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (kursi[i][j] == 0) kosong++;
                else terisi++;
            }
        }

        System.out.println("\nKursi terisi : " + terisi);
        System.out.println("Kursi kosong : " + kosong);
    }
}
