/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_3;

/**
 *
 * @author aan
 */
public class Atm {

    // Mengecek PIN
    boolean cekPin(Rekening rekening, int pinInput) {
        return rekening.cekPin(pinInput);
    }

    // Mengecek saldo
    void cekSaldo(Rekening rekening) {
        System.out.println(
                "Saldo Anda: Rp " + rekening.cekSaldo()
        );
    }

    // Setor tunai
    void setorTunai(Rekening rekening, double jumlah) {
        if (rekening.setorTunai(jumlah)) {
            System.out.println("Setor tunai berhasil.");
            cekSaldo(rekening);
        } else {
            System.out.println(
                    "Setor tunai gagal! Jumlah harus lebih dari 0."
            );
        }
    }

    // Tarik tunai
    void tarikTunai(Rekening rekening, double jumlah) {
        if (jumlah <= 0) {
            System.out.println(
                    "Tarik tunai gagal! Jumlah harus lebih dari 0."
            );
        } else if (rekening.tarikTunai(jumlah)) {
            System.out.println("Tarik tunai berhasil.");
            cekSaldo(rekening);
        } else {
            System.out.println("Saldo tidak cukup.");
        }
    }
}