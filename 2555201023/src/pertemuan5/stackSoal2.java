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

// Class Stack untuk karakter
class StackChar {
    int max = 100;
    char[] data;
    int top;

    // constructor
    StackChar() {
        data = new char[max];
        top = -1;
    }

    // push
    void push(char c) {
        if (top == max - 1) {
            System.out.println("Stack penuh!");
        } else {
            top++;
            data[top] = c;
        }
    }

    // pop
    char pop() {
        if (top == -1) {
            return '\0'; // kosong
        } else {
            char c = data[top];
            top--;
            return c;
        }
    }

    // cek kosong
    boolean isEmpty() {
        return top == -1;
    }
}

// Class utama
public class stackSoal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StackChar stack = new StackChar();

        System.out.print("Masukkan kata: ");
        String kata = input.nextLine();

        // push semua karakter ke stack
        for (int i = 0; i < kata.length(); i++) {
            stack.push(kata.charAt(i));
        }

        // pop untuk membalik kata
        String hasil = "";
        while (!stack.isEmpty()) {
            hasil += stack.pop();
        }

        System.out.println("Kata dibalik: " + hasil);

        input.close();
    }
}