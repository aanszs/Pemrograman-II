/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_4;

/**
 *
 * @author aan
 */
public class nasabahEnkapsulasi {
    private String nama;
    private String alamat;
    private String noHp;
    private rekeningEnkapsulasi rekening;

    public nasabahEnkapsulasi(String nama, String alamat,
                   String noHp, rekeningEnkapsulasi rekening) {
        this.nama = nama;
        this.alamat = alamat;
        this.noHp = noHp;
        this.rekening = rekening;
    }

    // Nama: read only
    public String getNama() {
        return nama;
    }

    // Alamat: read and write
    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    // Nomor HP: read and write
    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    // Rekening: read only melalui getter
    public rekeningEnkapsulasi getRekening() {
        return rekening;
    }
}

