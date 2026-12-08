package pertemuan_5;

public class RekeningTabungan extends Rekening {
    private double bunga;

    public RekeningTabungan(String nomorRekening, String namaPemilik,
                            double saldo, double bunga) {
        super(nomorRekening, namaPemilik, saldo);
        this.bunga = bunga;
    }

    public double hitungBunga() {
        return getSaldo() * (bunga / 100);
    }

    public void setBunga(double bunga) {
        this.bunga = bunga;
    }

    public double getBunga() {
        return bunga;
    }
}
