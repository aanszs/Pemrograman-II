/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
import java.util.Arrays;

public class SortingMahasiswa {

    // Bubble Sort
    static void bubbleSort(String[] data) {
        int n = data.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (data[j].compareToIgnoreCase(data[j + 1]) > 0) {

                    // Tukar data
                    String temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort
    static void selectionSort(String[] data) {
        int n = data.length;

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (data[j].compareToIgnoreCase(data[minIndex]) < 0) {
                    minIndex = j;
                }
            }

            // Tukar data
            String temp = data[minIndex];
            data[minIndex] = data[i];
            data[i] = temp;
        }
    }

    // Insertion Sort
    static void insertionSort(String[] data) {

        for (int i = 1; i < data.length; i++) {

            String key = data[i];
            int j = i - 1;

            while (j >= 0 && data[j].compareToIgnoreCase(key) > 0) {
                data[j + 1] = data[j];
                j--;
            }

            data[j + 1] = key;
        }
    }

    // Menampilkan array
    static void tampil(String[] data) {
        for (String nama : data) {
            System.out.println(nama);
        }
    }

    public static void main(String[] args) {

        String[] mahasiswa = {
                "Khoirul Anwar",
                "Ahmad Dwi",
                "Tamim Danil",
                "Habib Fakhri",
                "Eka Mukhsin",
                "Nauval Fahrezy"
        };

        // Bubble Sort
        String[] bubble = Arrays.copyOf(mahasiswa, mahasiswa.length);
        bubbleSort(bubble);

        System.out.println("=== Bubble Sort ===");
        tampil(bubble);

        // Selection Sort
        String[] selection = Arrays.copyOf(mahasiswa, mahasiswa.length);
        selectionSort(selection);

        System.out.println("\n=== Selection Sort ===");
        tampil(selection);

        // Insertion Sort
        String[] insertion = Arrays.copyOf(mahasiswa, mahasiswa.length);
        insertionSort(insertion);

        System.out.println("\n=== Insertion Sort ===");
        tampil(insertion);
    }
}