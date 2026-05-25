/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan3;

/**
 *
 * @author aan
 */
public class LarikDuaDimensi {
    public static void main(String[] args) {

        // Deklarasi dan inisialisasi array 2D
        int[][] matriks = {
            {1, 2, 3},
            {4, 5, 6}
        };

        // Menampilkan isi array
        for (int[] matrik : matriks) {
            for (int j = 0; j < matrik.length; j++) {
                System.out.print(matrik[j] + " ");
            }
            System.out.println();
        }
    }
}