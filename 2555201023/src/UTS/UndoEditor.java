/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
import java.util.Stack;

public class UndoEditor {
    public static void main(String[] args) {

        // Membuat Stack untuk menyimpan aksi
        Stack<String> undo = new Stack<>();

        System.out.println("=== SIMULASI FITUR UNDO ===\n");

        // PUSH = Menyimpan aksi pengguna
        System.out.println("Menyimpan aksi pengguna (Push):");

        undo.push("Mengetik teks");
        System.out.println("Push : Mengetik teks");

        undo.push("Menghapus teks");
        System.out.println("Push : Menghapus teks");

        undo.push("Mengganti warna");
        System.out.println("Push : Mengganti warna");

        undo.push("Menambahkan objek");
        System.out.println("Push : Menambahkan objek");

        undo.push("Memperbesar gambar");
        System.out.println("Push : Memperbesar gambar");

        // Menampilkan isi stack
        System.out.println("\nIsi Stack:");
        System.out.println(undo);

        // POP = Undo aksi terakhir
        System.out.println("\nProses Undo (Pop):");

        String aksi1 = undo.pop();
        System.out.println("Undo : " + aksi1);

        String aksi2 = undo.pop();
        System.out.println("Undo : " + aksi2);

        // Menampilkan isi stack setelah undo
        System.out.println("\nIsi Stack Setelah Undo:");
        System.out.println(undo);
    }
}
