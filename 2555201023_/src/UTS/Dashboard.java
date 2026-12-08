/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

// Jika file berada di dalam package tertentu, sesuaikan baris di bawah ini:
// package view;

import UTS.*;
import java.awt.BorderLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// Tampilan aplikasi TECHFIX menggunakan Java Swing.
public class Dashboard extends JFrame {
    private List<OrderServis> daftarOrder = new ArrayList<>();
    private int nomorUrut = 1;
    private DefaultTableModel modelTabel;
    private JTable tabel;

    public Dashboard() {
        setTitle("TECHFIX - Servis Laptop & PC");
        setSize(850, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel judul = new JLabel("TECHFIX - Manajemen Order Servis", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(judul, BorderLayout.NORTH);

        modelTabel = new DefaultTableModel(
                new String[]{"Kode", "Pelanggan", "No. HP", "Perangkat", "Kategori", "Status", "Total"}, 0);
        tabel = new JTable(modelTabel);
        tabel.setRowHeight(26);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        JPanel panelTombol = new JPanel();
        JButton btnOrder = new JButton("+ Order Baru");
        JButton btnLayanan = new JButton("+ Layanan");
        JButton btnStatus = new JButton("Ubah Status");
        JButton btnNota = new JButton("Lihat Nota");

        btnOrder.addActionListener(e -> tambahOrder());
        btnLayanan.addActionListener(e -> tambahLayanan());
        btnStatus.addActionListener(e -> ubahStatus());
        btnNota.addActionListener(e -> lihatNota());

        panelTombol.add(btnOrder);
        panelTombol.add(btnLayanan);
        panelTombol.add(btnStatus);
        panelTombol.add(btnNota);
        add(panelTombol, BorderLayout.SOUTH);
    }

    private void refreshTabel() {
        modelTabel.setRowCount(0);
        for (OrderServis order : daftarOrder) {
            Perangkat p = order.getUnit();
            String total = "Belum selesai";
            if (order.isOrderSelesai()) total = "Rp " + (long) order.hitungTotalBayar();
            modelTabel.addRow(new Object[]{p.getKodeOrder(), p.getNamaPelanggan(), p.getNoHp(),
                p.getMerkTipe(), p.getKategoriUnit(), p.getStatusOrder(), total});
        }
    }

    private OrderServis pilihBaris() {
        int baris = tabel.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih salah satu order pada tabel terlebih dahulu!");
            return null;
        }
        return daftarOrder.get(baris);
    }

   private void tambahOrder() {
        // Langkah 1: pilihan hanya Laptop / PC
        String[] jenisPilihan = {"Laptop", "PC"};
        int jenis = JOptionPane.showOptionDialog(this, "Pilih jenis perangkat:", "Order Baru",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null,
                jenisPilihan, jenisPilihan[0]);
        if (jenis == JOptionPane.CLOSED_OPTION) return;
        boolean isLaptop = (jenis == 0);

        // Langkah 2: pertanyaan lanjutan sesuai pilihan
        String pertanyaan = isLaptop ? "Apakah Laptop Gaming?" : "Apakah PC Build Up?";
        int jawab = JOptionPane.showConfirmDialog(this, pertanyaan, "Order Baru",
                JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.CLOSED_OPTION) return;
        boolean ya = (jawab == JOptionPane.YES_OPTION);

        // Langkah 3: form data pelanggan
        JTextField nama = new JTextField();
        JTextField hp = new JTextField();
        JTextField merk = new JTextField();
        JTextField keluhan = new JTextField();

        Object[] form = {
            "Nama pelanggan:", nama,
            "No. HP (8-15 angka):", hp,
            "Merk dan tipe:", merk,
            "Keluhan:", keluhan
        };

        int hasil = JOptionPane.showConfirmDialog(this, form, "Order Baru", JOptionPane.OK_CANCEL_OPTION);
        if (hasil != JOptionPane.OK_OPTION) return;

        if (nama.getText().isEmpty() || hp.getText().isEmpty()
                || merk.getText().isEmpty() || keluhan.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data pelanggan, merk, dan keluhan wajib diisi!");
            return;
        }
        if (hp.getText().length() < 8 || hp.getText().length() > 15) {
            JOptionPane.showMessageDialog(this, "Nomor HP harus 8 sampai 15 angka!");
            return;
        }
        for (int i = 0; i < hp.getText().length(); i++) {
            if (!Character.isDigit(hp.getText().charAt(i))) {
                JOptionPane.showMessageDialog(this, "Nomor HP hanya boleh berisi angka!");
                return;
            }
        }

        String kode = String.format("TFX-%03d", nomorUrut);
        Perangkat perangkat;
        if (isLaptop) {
            // ya = Laptop Gaming
            perangkat = new Laptop(kode, nama.getText(), hp.getText(), merk.getText(),
                    keluhan.getText(), ya);
        } else {
            // ya = PC Build Up, jadi Rakitan = kebalikannya
            perangkat = new KomputerPC(kode, nama.getText(), hp.getText(), merk.getText(),
                    keluhan.getText(), !ya);
        }

        OrderServis orderBaru = new OrderServis(perangkat);
        daftarOrder.add(orderBaru);
        nomorUrut++;
        refreshTabel();
    }

    private void tambahLayanan() {
        OrderServis order = pilihBaris();
        if (order == null) return;

        JTextField nama = new JTextField();
        JTextField biaya = new JTextField();
        Object[] form = {"Nama layanan:", nama, "Biaya (Rp):", biaya};
        int hasil = JOptionPane.showConfirmDialog(this, form, "Tambah Layanan", JOptionPane.OK_CANCEL_OPTION);
        if (hasil != JOptionPane.OK_OPTION) return;

        if (nama.getText().isEmpty() || biaya.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama layanan dan biaya harus diisi!");
            return;
        }
        try {
            double jumlah = Double.parseDouble(biaya.getText());
            if (jumlah < 0) {
                JOptionPane.showMessageDialog(this, "Biaya tidak boleh negatif!");
                return;
            }
            order.tambahLayanan(new LayananServis(nama.getText(), jumlah));
            refreshTabel();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Biaya harus berupa angka!");
        }
    }

    private void ubahStatus() {
        OrderServis order = pilihBaris();
        if (order == null) return;
        String[] pilihan = {"Menunggu Pengecekan", "Sedang Dikerjakan",
            "Selesai (Siap Diambil)", "Sudah Diambil Pelanggan"};
        String status = (String) JOptionPane.showInputDialog(this, "Pilih status:", "Ubah Status",
                JOptionPane.PLAIN_MESSAGE, null, pilihan, order.getUnit().getStatusOrder());
        if (status != null) {
            order.getUnit().setStatusOrder(status);
            refreshTabel();
        }
    }

    private void lihatNota() {
        OrderServis order = pilihBaris();
        if (order == null) return;
        Perangkat p = order.getUnit();
        String teks = "NOTA SERVIS TECHFIX\n"
                + "Kode       : " + p.getKodeOrder() + "\n"
                + "Pelanggan  : " + p.getNamaPelanggan() + " (" + p.getNoHp() + ")\n"
                + "Perangkat : " + p.getMerkTipe() + " [" + p.getKategoriUnit() + "]\n"
                + "Keluhan   : " + p.getKeluhanAwal() + "\n"
                + "Status    : " + p.getStatusOrder() + "\n\nRINCIAN BIAYA:\n"
                + "- " + p.formatBarisNota() + "\n";
        for (LayananServis layanan : order.getDaftarLayanan()) {
            teks += "- " + layanan.formatBarisNota() + "\n";
        }
        if (order.isOrderSelesai()) teks += "\nTOTAL: Rp " + (long) order.hitungTotalBayar();
        else teks += "\nTOTAL: Menunggu servis selesai";
        JTextArea area = new JTextArea(teks, 15, 40);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Nota Servis", JOptionPane.INFORMATION_MESSAGE);
    }
}