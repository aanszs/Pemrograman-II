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

public class queueSoal1 {
    static final int MAX = 5;
    static int[] queue = new int[MAX];
    static int front = -1;
    static int rear = -1;

    // enqueue (tambah data)
    static void enqueue(int data) {
        if (rear == MAX - 1) {
            System.out.println("Queue penuh!");
        } else {
            if (front == -1) {
                front = 0;
            }
            rear++;
            queue[rear] = data;
            System.out.println("Data berhasil ditambahkan.");
        }
    }

    // dequeue (hapus data)
    static void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue kosong!");
        } else {
            System.out.println("Data dihapus: " + queue[front]);
            front++;
        }
    }

    // display (tampilkan isi queue)
    static void display() {
        if (front == -1 || front > rear) {
            System.out.println("Queue kosong!");
        } else {
            System.out.print("Isi queue: ");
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
            System.out.println("\n=== MENU QUEUE ===");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan data: ");
                    int data = input.nextInt();
                    enqueue(data);
                    break;
                case 2:
                    dequeue();
                    break;
                case 3:
                    display();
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
