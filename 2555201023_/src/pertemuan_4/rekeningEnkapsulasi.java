/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_4;

/**
 *
 * @author aan
 */
public class rekeningEnkapsulasi {
   private String nomorRekening;
    private int pin;
    private double saldo;

    public rekeningEnkapsulasi(String nomorRekening, int pin,
                    double saldo) {
        this.nomorRekening = nomorRekening;
        this.pin = pin;
        this.saldo = saldo;
    }

    // Nomor rekening: read only
    public String getNomorRekening() {
        return nomorRekening;
    }

    // PIN: write only
    public void setPin(int pin) {
        this.pin = pin;
    }

    // Validasi PIN tanpa menampilkan nilai PIN
    public boolean cekPin(int pin) {
        return this.pin == pin;
    }

    // Saldo: read only melalui getter
    public double getSaldo() {
        return saldo;
    }

    // Mengubah saldo melalui transaksi setor
    public boolean setorTunai(double nominal) {
        if (nominal <= 0) {
            return false;
        }

        saldo += nominal;
        return true;
    }

    // Mengubah saldo melalui transaksi tarik
    public boolean tarikTunai(double nominal) {
        if (nominal <= 0 || nominal > saldo) {
            return false;
        }

        saldo -= nominal;
        return true;
    } 
}