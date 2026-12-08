package pertemuan_5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        RekeningTabungan tabungan = new RekeningTabungan(
                "001", "Budi", 1_000_000, 2.5
        );
        RekeningGiro giro = new RekeningGiro(
                "002", "Sari", 2_500_000, 5_000_000
        );

        int pilihan;
        int jenisRekening;
        double jumlah;
        boolean berhasil;

        do {
            System.out.println("\n===== MENU ATM =====");
            System.out.println("1. Setor Tunai");
            System.out.println("2. Tarik Tunai");
            System.out.println("3. Informasi Rekening");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("\nPilih rekening:");
                    System.out.println("1. Tabungan");
                    System.out.println("2. Giro");
                    System.out.print("Pilihan: ");
                    jenisRekening = input.nextInt();

                    System.out.print("Masukkan jumlah setor: Rp");
                    jumlah = input.nextDouble();

                    if (jenisRekening == 1) {
                        berhasil = tabungan.setor(jumlah);
                    } else if (jenisRekening == 2) {
                        berhasil = giro.setor(jumlah);
                    } else {
                        System.out.println("Pilihan rekening tidak valid.");
                        break;
                    }

                    if (berhasil) {
                        System.out.println("Setor tunai berhasil.");
                    } else {
                        System.out.println("Setor gagal. Jumlah harus lebih dari 0.");
                    }
                    break;

                case 2:
                    System.out.println("\nPilih rekening:");
                    System.out.println("1. Tabungan");
                    System.out.println("2. Giro");
                    System.out.print("Pilihan: ");
                    jenisRekening = input.nextInt();

                    System.out.print("Masukkan jumlah tarik: Rp");
                    jumlah = input.nextDouble();

                    if (jenisRekening == 1) {
                        berhasil = tabungan.tarik(jumlah);
                    } else if (jenisRekening == 2) {
                        berhasil = giro.tarik(jumlah);
                    } else {
                        System.out.println("Pilihan rekening tidak valid.");
                        break;
                    }

                    if (berhasil) {
                        System.out.println("Tarik tunai berhasil.");
                    } else if (jumlah <= 0) {
                        System.out.println("Tarik gagal. Jumlah harus lebih dari 0.");
                    } else if (jenisRekening == 2 && jumlah > giro.getLimitTarik()) {
                        System.out.println("Tarik gagal. Jumlah melebihi limit tarik.");
                    } else {
                        System.out.println("Tarik gagal. Saldo tidak mencukupi.");
                    }
                    break;

                case 3:
                    System.out.println("\n===== INFORMASI REKENING =====");
                    System.out.println("Rekening Tabungan");
                    System.out.println("Nomor Rekening : 001");
                    System.out.println("Nama Pemilik   : Budi");
                    System.out.println("Saldo          : Rp" + tabungan.getSaldo());
                    System.out.println("Bunga          : " + tabungan.getBunga() + "%");
                    System.out.println("Jumlah Bunga   : Rp" + tabungan.hitungBunga());

                    System.out.println("\nRekening Giro");
                    System.out.println("Nomor Rekening : 002");
                    System.out.println("Nama Pemilik   : Sari");
                    System.out.println("Saldo          : Rp" + giro.getSaldo());
                    System.out.println("Limit Tarik    : Rp" + giro.getLimitTarik());
                    break;

                case 4:
                    System.out.println("Program selesai. Terima kasih.");
                    break;

                default:
                    System.out.println("Pilihan menu tidak valid.");
                    break;
            }
        } while (pilihan != 4);

        input.close();
    }
}
