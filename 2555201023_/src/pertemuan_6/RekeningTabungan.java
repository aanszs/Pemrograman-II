/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_6;

/**
 *
 * @author aan
 */
class RekeningTabungan extends Rekening{
    public RekeningTabungan(String nama, double saldo){
        super (nama, saldo);
    }
    
    @Override 
    double hitungBiayaAdmin(){
        return 5000;
    }
}
class Main{
public static void main(String[] args) {
        Rekening rek = new RekeningTabungan("Aan", 1000000);

        System.out.println("Nama        : " + rek.nama);
        System.out.println("Saldo       : Rp" + rek.getSaldo());
        System.out.println("Biaya Admin : Rp" + rek.hitungBiayaAdmin());
        System.out.println("Saldo Akhir : Rp" + (rek.getSaldo() - rek.hitungBiayaAdmin()));
    }
}
