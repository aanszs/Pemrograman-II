/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan3;

/**
 *
 * @author aan
 */
import java.util.Scanner;
public class PercabanganIfElse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = input.nextInt();

        System.out.println("Nama kamu: " + nama);
        System.out.println("Umur kamu: " + umur);
        

        if (umur <= 10) {
            System.out.println("anak kecik");
        } else if ((umur >= 10) && (umur <=15)) {
            System.out.println("remaja");
        } else if ((umur >= 15) && (umur <=20)) {
            System.out.println("remajaaaa");
        } else if (umur >= 20) {
            System.out.println("Dewasa");
        } else {
            System.out.println("Mokat");
        }
    }
}
