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

// class Stack
class Stack {
    int max = 5;
    int[] data;
    int top;

    // constructor
    Stack() {
        data = new int[max];
        top = -1;
    }

    // push
    void push(int nilai) {
        if (top == max - 1) {
            System.out.println("Stack penuh!");
        } else {
            top++;
            data[top] = nilai;
            System.out.println("Data berhasil ditambahkan");
        }
    }

    // pop
    void pop() {
        if (top == -1) {
            System.out.println("Stack kosong!");
        } else {
            System.out.println("Data dihapus: " + data[top]);
            top--;
        }
    }

    // display
    void display() {
        if (top == -1) {
            System.out.println("Stack kosong!");
        } else {
            System.out.println("Isi stack:");
            for (int i = top; i >= 0; i--) {
                System.out.println(data[i]);
            }
        }
    }
}

// class utama
public class stackSoal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack stack = new Stack();

        int pilihan, nilai;

        do {
            System.out.println("\n=== MENU STACK ===");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan data: ");
                    nilai = input.nextInt();
                    stack.push(nilai);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.display();
                    break;
                case 4:
                    System.out.println("Program selesai");
                    break;
                default:
                    System.out.println("Pilihan salah!");
            }
        } while (pilihan != 4);

        input.close();
    }
}

