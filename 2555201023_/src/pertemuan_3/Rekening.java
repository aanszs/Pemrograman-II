/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_3;

/**
 *
 * @author aan
 */
public class Rekening {

    String noRekening;
    String namaPemilik;

    private int pin = 170307;
    private double saldo = 500000;

    // Mengecek PIN
    public boolean cekPin(int pinInput) {
        return pinInput == pin;
    }

    // Mengecek saldo
    public double cekSaldo() {
        return saldo;
    }

    // Setor tunai
    public boolean setorTunai(double jumlah) {
        if (jumlah <= 0) {
            return false;
        }

        saldo += jumlah;
        return true;
    }

    // Tarik tunai
    public boolean tarikTunai(double jumlah) {
        if (jumlah <= 0 || jumlah > saldo) {
            return false;
        }

        saldo -= jumlah;
        return true;
    }
}
