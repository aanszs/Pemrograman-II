/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
public class KomputerPC extends Perangkat {
    private boolean pcRakitan;

    public KomputerPC(String kodeOrder, String namaPelanggan, String noHp,
                      String merkTipe, String keluhanAwal, boolean pcRakitan) {
        super(kodeOrder, namaPelanggan, noHp, merkTipe, keluhanAwal);
        this.pcRakitan = pcRakitan;
    }

    public boolean getPcRakitan() { return pcRakitan; }
    public void setPcRakitan(boolean pcRakitan) { this.pcRakitan = pcRakitan; }

    @Override
    public String getKategoriUnit() {
        if (pcRakitan) return "PC Rakitan";
        return "PC Built-Up";
    }

    @Override
    public double hitungBiayaPenanganan() {
        if (pcRakitan) return 65000;
        return 40000;
    }
}
