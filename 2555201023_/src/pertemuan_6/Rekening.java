/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_6;

/**
 *
 * @author aan
 */
abstract class Rekening {
    protected String nama;
    protected double saldo;

    public Rekening (String nama, double saldo){
        this.nama = nama;
        this.saldo = saldo;
    }

    public double getSaldo(){
        return  saldo;
    }
    abstract double hitungBiayaAdmin();
}
