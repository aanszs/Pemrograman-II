/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_7;

/**
 *
 * @author aan
 */
public class Kalkulator {
    int tambah(int a, int b){
        return a+b;
    }
    double tambah(double a, double b){
        return a+b;
    }
}

class Run{
    public static void main(String[] args) {
        Kalkulator k = new Kalkulator();
        System.out.println(k.tambah(3, 5));
        System.out.println(k.tambah(2.5, 1.5));
    }
}
