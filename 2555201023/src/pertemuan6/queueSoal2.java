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

public class queueSoal2 {
    static final int MAX = 5;
    static int[] queue = new int[MAX];
    static int front = -1, rear = -1;
    static int nomorAntrian = 0;

    // enqueue (ambil nomor antrian)
    static void ambilNomor() {
        if (rear == MAX - 1) {
            System.out.println("Antrian penuh!");
        } else {
            nomorAntrian++;
            if (front == -1) {
                front = 0;
            }
            rear++;
            queue[rear] = nomorAntrian;
            System.out.println("Ambil nomor: " + nomorAntrian);
        }
    }

    // dequeue (panggil antrian)
    static void panggilAntrian() {
        if (front == -1 || front > rear) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Panggil -> nomor " + queue[front]);
            front++;
        }
    }

    // display (tampilkan antrian)
    static void tampilkanAntrian() {
        if (front == -1 || front > rear) {
            System.out.println("Antrian kosong");
        } else {
            System.out.print("Antrian menunggu: ");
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
            System.out.println("\n=== MENU ANTRIAN LOKET ===");
            System.out.println("1. Ambil Nomor");
            System.out.println("2. Panggil Antrian");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Exit");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    ambilNomor();
                    break;
                case 2:
                    panggilAntrian();
                    break;
                case 3:
                    tampilkanAntrian();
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