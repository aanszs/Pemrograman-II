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
public class PercabanganSwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan hari ke-: ");
        int hari= input.nextInt();

        switch (hari) {
            case 1 -> System.out.println("Senin");
            case 2 -> System.out.println("Selasa");
            case 3 -> System.out.println("Rabu");
            case 4 -> System.out.println("Kamis");
            case 5 -> System.out.println("Jumat");
            case 6 -> System.out.println("Sabtu");
            case 7 -> System.out.println("Minggu");
            default -> System.out.println("Hari tidak valid");
        }
    }
}
