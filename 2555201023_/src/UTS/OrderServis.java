/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
import java.util.ArrayList;
import java.util.List;

// Menghubungkan satu perangkat dengan beberapa layanan servis.
public class OrderServis {
    private Perangkat unit;
    private List<LayananServis> daftarLayanan;

    public OrderServis(Perangkat unit) {
        setUnit(unit);
        daftarLayanan = new ArrayList<>();
    }

    public Perangkat getUnit() { return unit; }
    public void setUnit(Perangkat unit) {
        if (unit == null) {
            System.out.println("Perangkat tidak boleh kosong!");
            return;
        }
        this.unit = unit;
    }

    public List<LayananServis> getDaftarLayanan() { return daftarLayanan; }

    public void tambahLayanan(LayananServis layanan) {
        if (layanan == null) {
            System.out.println("Layanan tidak boleh kosong!");
            return;
        }
        daftarLayanan.add(layanan);
    }

    public boolean isOrderSelesai() {
        String status = unit.getStatusOrder();
        return status.equals("Selesai (Siap Diambil)")
                || status.equals("Sudah Diambil Pelanggan");
    }

    public double hitungTotalBayar() {
        double total = unit.getSubtotal();
        for (LayananServis layanan : daftarLayanan) {
            total = total + layanan.getSubtotal();
        }
        return total;
    }

    public void tampilkanRingkasan() {
        String total;
        if (isOrderSelesai()) total = "Rp " + (long) hitungTotalBayar();
        else total = "Belum Selesai";

        System.out.println("[" + unit.getKodeOrder() + "] "
                + unit.getNamaPelanggan() + " | " + unit.getMerkTipe()
                + " | Status: " + unit.getStatusOrder() + " | Total: " + total);
    }

    public void cetakNotaLengkap() {
        System.out.println("===============================================");
        System.out.println("             NOTA SERVIS TECHFIX               ");
        System.out.println("===============================================");
        System.out.println("No. Order : " + unit.getKodeOrder());
        System.out.println("Pelanggan : " + unit.getNamaPelanggan() + " (" + unit.getNoHp() + ")");
        System.out.println("Unit      : " + unit.getMerkTipe() + " [" + unit.getKategoriUnit() + "]");
        System.out.println("Keluhan   : " + unit.getKeluhanAwal());
        System.out.println("Status    : " + unit.getStatusOrder());
        System.out.println("-----------------------------------------------");
        System.out.println("RINCIAN BIAYA:");
        System.out.println("- " + unit.formatBarisNota());

        if (daftarLayanan.isEmpty()) {
            System.out.println("- Belum ada layanan tambahan");
        } else {
            for (LayananServis layanan : daftarLayanan) {
                System.out.println("- " + layanan.formatBarisNota());
            }
        }

        if (isOrderSelesai()) System.out.println("TOTAL: Rp " + (long) hitungTotalBayar());
        else System.out.println("TOTAL: Menunggu servis selesai");
        System.out.println("===============================================");
    }
}

