/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_4;

/**
 *
 * @author aan
 */
public class atmEnkapsulasi {

    public boolean cekPin(rekeningEnkapsulasi rekening, int pin) {
        return rekening.cekPin(pin);
    }

    public void cekSaldo(rekeningEnkapsulasi rekening) {
        System.out.println(
            "Saldo Anda: Rp" + rekening.getSaldo()
        );
    }

    public void setorTunai(rekeningEnkapsulasi rekening, double nominal) {
        if (nominal <= 0) {
            System.out.println("Nominal tidak valid.");
        } else {
            rekening.setorTunai(nominal);
            System.out.println("Setor tunai berhasil.");
        }
    }

    public void tarikTunai(rekeningEnkapsulasi rekening, double nominal) {
        if (nominal <= 0) {
            System.out.println("Nominal tidak valid.");
        } else if (nominal > rekening.getSaldo()) {
            System.out.println("Saldo tidak mencukupi.");
        } else {
            rekening.tarikTunai(nominal);
            System.out.println("Tarik tunai berhasil.");
        }
    }
}