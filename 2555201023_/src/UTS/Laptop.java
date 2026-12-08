/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
public class Laptop extends Perangkat {
    private boolean laptopGaming;

    public Laptop(String kodeOrder, String namaPelanggan, String noHp,
                  String merkTipe, String keluhanAwal, boolean laptopGaming) {
        super(kodeOrder, namaPelanggan, noHp, merkTipe, keluhanAwal);
        this.laptopGaming = laptopGaming;
    }

    public boolean getLaptopGaming() { return laptopGaming; }
    public void setLaptopGaming(boolean laptopGaming) { this.laptopGaming = laptopGaming; }

    @Override
    public String getKategoriUnit() {
        if (laptopGaming) return "Laptop Gaming";
        return "Laptop Standar";
    }

    @Override
    public double hitungBiayaPenanganan() {
        if (laptopGaming) return 75000;
        return 50000;
    }
}
