/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan6;

/**
 *
 * @author aan
 */
import java.util.Scanner;

public class queueSoal3 {
    static final int MAX = 5;
    static String[] queue = new String[MAX];
    static int front = -1, rear = -1;

    // enqueue (tambah dokumen)
    static void tambahDokumen(String namaFile) {
        if (rear == MAX - 1) {
            System.out.println("Antrian penuh!");
        } else {
            if (front == -1) {
                front = 0;
            }
            rear++;
            queue[rear] = namaFile;
            System.out.println("Tambah: " + namaFile);
        }
    }

    // dequeue (cetak dokumen)
    static void cetakDokumen() {
        if (front == -1 || front > rear) {
            System.out.println("Tidak ada dokumen dalam antrian");
        } else {
            System.out.println("Cetak -> " + queue[front]);
            front++;
        }
    }

    // peek (lihat dokumen berikutnya)
    static void lihatDokumen() {
        if (front == -1 || front > rear) {
            System.out.println("Tidak ada dokumen dalam antrian");
        } else {
            System.out.println("Dokumen berikutnya: " + queue[front]);
        }
    }

    // display (opsional, tampilkan semua)
    static void tampilkanAntrian() {
        if (front == -1 || front > rear) {
            System.out.println("Tidak ada dokumen dalam antrian");
        } else {
            System.out.print("Antrian: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU PRINT QUEUE ===");
            System.out.println("1. Tambah Dokumen");
            System.out.println("2. Cetak Dokumen");
            System.out.println("3. Lihat Dokumen Berikutnya");
            System.out.println("4. Tampilkan Semua Antrian");
            System.out.println("5. Exit");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine(); // buang newline

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama file: ");
                    String file = input.nextLine();
                    tambahDokumen(file);
                    break;
                case 2:
                    cetakDokumen();
                    break;
                case 3:
                    lihatDokumen();
                    break;
                case 4:
                    tampilkanAntrian();
                    break;
                case 5:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 5);

        input.close();
    }
}
