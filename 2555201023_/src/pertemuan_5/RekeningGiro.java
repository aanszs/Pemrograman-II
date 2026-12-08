package pertemuan_5;

public class RekeningGiro extends Rekening {
    private double limitTarik;

    public RekeningGiro(String nomorRekening, String namaPemilik,
                        double saldo, double limitTarik) {
        super(nomorRekening, namaPemilik, saldo);
        this.limitTarik = limitTarik;
    }

    @Override
    public boolean tarik(double jumlah) {
        if (jumlah <= 0 || jumlah > limitTarik || jumlah > saldo) {
            return false;
        }
        saldo -= jumlah;
        return true;
    }

    public double getLimitTarik() {
        return limitTarik;
    }
}
