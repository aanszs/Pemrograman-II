/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pertemuan_6;

/**
 *
 * @author aan
 */
interface TransaksiBank {
    void setor(double jumlah);
    void tarik(double jumlah);
}

class RekeningTabunganAbstrak implements TransaksiBank {

    double saldo;

    // Constructor
    public RekeningTabunganAbstrak() {
        saldo = 0;
    }

    @Override
    public void setor(double jumlah) {
        saldo += jumlah;
    }

    @Override
    public void tarik(double jumlah) {
        saldo -= jumlah;
    }
}

class Ran {

    public static void main(String[] args) {

        RekeningTabunganAbstrak rekening = new RekeningTabunganAbstrak();

        rekening.setor(500000);
        System.out.println("Saldo setelah setor: " + rekening.saldo);

        rekening.tarik(200000);
        System.out.println("Saldo setelah tarik: " + rekening.saldo);
    }
}