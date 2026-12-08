/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
public class LayananServis {
     private String namaLayanan;
    private double biaya;

    public LayananServis(String namaLayanan, double biaya) {
        setNamaLayanan(namaLayanan);
        setBiaya(biaya);
    }

    public String getNamaLayanan() { return namaLayanan; }
    public void setNamaLayanan(String namaLayanan) {
        if (namaLayanan == null || namaLayanan.isEmpty()) {
            System.out.println("Nama layanan tidak boleh kosong!");
            return;
        }
        this.namaLayanan = namaLayanan;
    }

    public double getBiaya() { return biaya; }
    public void setBiaya(double biaya) {
        if (biaya < 0) {
            System.out.println("Biaya tidak boleh negatif!");
            return;
        }
        this.biaya = biaya;
    }

    public double getSubtotal() { return biaya; }

    public String formatBarisNota() {
        return namaLayanan + " : Rp " + (long) biaya;
    }
}
