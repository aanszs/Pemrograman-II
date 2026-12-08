/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author aan
 */
public abstract class Perangkat implements CetakNota {
    private String kodeOrder;
    private String namaPelanggan;
    private String noHp;
    private String merkTipe;
    private String keluhanAwal;
    private String statusOrder;

    public Perangkat(String kodeOrder, String namaPelanggan, String noHp,
                     String merkTipe, String keluhanAwal) {
        setKodeOrder(kodeOrder);
        setNamaPelanggan(namaPelanggan);
        setNoHp(noHp);
        setMerkTipe(merkTipe);
        setKeluhanAwal(keluhanAwal);
        statusOrder = "Menunggu Pengecekan";
    }

    public String getKodeOrder() { return kodeOrder; }
    public void setKodeOrder(String kodeOrder) {
        if (kodeOrder == null || kodeOrder.isEmpty()) {
            System.out.println("Kode order tidak boleh kosong!");
            return;
        }
        this.kodeOrder = kodeOrder;
    }

    public String getNamaPelanggan() { return namaPelanggan; }
    public void setNamaPelanggan(String namaPelanggan) {
        if (namaPelanggan == null || namaPelanggan.isEmpty()) {
            System.out.println("Nama pelanggan tidak boleh kosong!");
            return;
        }
        this.namaPelanggan = namaPelanggan;
    }

    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) {
        if (noHp == null || noHp.isEmpty()) {
            System.out.println("Nomor HP tidak boleh kosong!");
            return;
        }
        if (noHp.length() < 8 || noHp.length() > 15) {
            System.out.println("Nomor HP harus 8 sampai 15 angka!");
            return;
        }
        for (int i = 0; i < noHp.length(); i++) {
            if (!Character.isDigit(noHp.charAt(i))) {
                System.out.println("Nomor HP hanya boleh berisi angka!");
                return;
            }
        }
        this.noHp = noHp;
    }

    public String getMerkTipe() { return merkTipe; }
    public void setMerkTipe(String merkTipe) {
        if (merkTipe == null || merkTipe.isEmpty()) {
            System.out.println("Merk dan tipe tidak boleh kosong!");
            return;
        }
        this.merkTipe = merkTipe;
    }

    public String getKeluhanAwal() { return keluhanAwal; }
    public void setKeluhanAwal(String keluhanAwal) {
        if (keluhanAwal == null || keluhanAwal.isEmpty()) {
            System.out.println("Keluhan wajib diisi!");
            return;
        }
        this.keluhanAwal = keluhanAwal;
    }

    public String getStatusOrder() { return statusOrder; }
    public void setStatusOrder(String statusOrder) {
        if (statusOrder == null || statusOrder.isEmpty()) {
            System.out.println("Status tidak boleh kosong!");
            return;
        }
        this.statusOrder = statusOrder;
    }

    public abstract String getKategoriUnit();
    public abstract double hitungBiayaPenanganan();

    @Override
    public double getSubtotal() {
        return hitungBiayaPenanganan();
    }

    @Override
    public String formatBarisNota() {
        return "Biaya Penanganan (" + getKategoriUnit() + ") : Rp " + (long) getSubtotal();
    }
}
