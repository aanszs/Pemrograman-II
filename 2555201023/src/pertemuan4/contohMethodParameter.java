/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan4;

/**
 *
 * @author aan
 */
public class contohMethodParameter {
    public static void main(String[] args) {
       contohMethodParameter segitiga = new contohMethodParameter();
       segitiga.hitungLuasSegitiga(12, 5);
       contohMethodParameter lingkaran = new contohMethodParameter();
       lingkaran.luasLingkaran(8);
    }
    
    
    void hitungLuasSegitiga(int alas, int tinggi){
    int a = alas;
    int t = tinggi;
    double L = 0.5 * a * t;
        System.out.println("Luas segitiga :" + L);
    }
    
    double luasLingkaran( double jari2){
        double phi = 3.14;
        double r = jari2;
        double L = phi * r * r;
        
        System.out.println("luas lingkaran : " + L);
       
        return L;
    }
   
}
