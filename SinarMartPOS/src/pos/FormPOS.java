package pos;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FormPOS extends JFrame {

    private List<Barang> daftarBarang;
    private Transaksi transaksi;
    private Shift shift;
    private AntreanKirim antrean;
    private LayananServer server;

    private JComboBox<Barang> comboBarang;
    private JTextField txtJumlah;
    private JTextArea areaKeranjang;
    private JLabel lblSubtotal;
    private JLabel lblDiskon;
    private JLabel lblTotal;
    private JLabel lblStatus;

    public FormPOS() {
        daftarBarang = new ArrayList<>();
        antrean = new AntreanKirim();
        server = new LayananServer();

        isiDataBarang();
        buatTampilan();
        bukaShift();

        setTitle("SinarMartPOS");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void isiDataBarang() {
        daftarBarang.add(new Barang("BR001", "Beras 5 Kg",
                "Sembako", 68000, 10));

        daftarBarang.add(new Barang("BR002", "Minyak 1 Liter",
                "Sembako", 18000, 20));

        daftarBarang.add(new Barang("BR003", "Teh Botol",
                "Minuman", 5000, 30));

        daftarBarang.add(new Barang("BR004", "Mi Instan",
                "Makanan", 3500, 50));

        daftarBarang.add(new Barang("BR005", "Gula 1 Kg",
                "Sembako", 17000, 15));
    }

    private void buatTampilan() {
        setLayout(new BorderLayout(10, 10));

        JPanel panelAtas = new JPanel(new FlowLayout(FlowLayout.LEFT));

        lblStatus = new JLabel("Status: ONLINE");

        JButton btnKoneksi = new JButton("Simulasi Online/Offline");
        JButton btnKirim = new JButton("Kirim Antrean");

        btnKoneksi.addActionListener(e -> ubahKoneksi());
        btnKirim.addActionListener(e -> kirimAntrean());

        panelAtas.add(lblStatus);
        panelAtas.add(btnKoneksi);
        panelAtas.add(btnKirim);

        add(panelAtas, BorderLayout.NORTH);

        JPanel panelInput = new JPanel(new FlowLayout());

        comboBarang = new JComboBox<>();

        for (Barang barang : daftarBarang) {
            comboBarang.addItem(barang);
        }

        txtJumlah = new JTextField("1", 5);

        JButton btnTambah = new JButton("Tambah Barang");
        JButton btnHapus = new JButton("Hapus Item");
        JButton btnBayar = new JButton("Bayar");

        btnTambah.addActionListener(e -> tambahBarang());
        btnHapus.addActionListener(e -> hapusBarang());
        btnBayar.addActionListener(e -> prosesPembayaran());

        panelInput.add(new JLabel("Barang:"));
        panelInput.add(comboBarang);
        panelInput.add(new JLabel("Jumlah:"));
        panelInput.add(txtJumlah);
        panelInput.add(btnTambah);
        panelInput.add(btnHapus);
        panelInput.add(btnBayar);

        areaKeranjang = new JTextArea();
        areaKeranjang.setEditable(false);
        areaKeranjang.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(areaKeranjang);

        JPanel panelBawah = new JPanel(new GridLayout(3, 1));

        lblSubtotal = new JLabel("Subtotal: Rp0");
        lblDiskon = new JLabel("Diskon: Rp0");
        lblTotal = new JLabel("Total: Rp0");

        panelBawah.add(lblSubtotal);
        panelBawah.add(lblDiskon);
        panelBawah.add(lblTotal);

        JPanel panelTengah = new JPanel(new BorderLayout());

        panelTengah.add(panelInput, BorderLayout.NORTH);
        panelTengah.add(scroll, BorderLayout.CENTER);
        panelTengah.add(panelBawah, BorderLayout.SOUTH);

        add(panelTengah, BorderLayout.CENTER);
    }

    private void bukaShift() {
        String nama = JOptionPane.showInputDialog(
                this, "Masukkan nama kasir:");

        if (nama == null || nama.trim().isEmpty()) {
            nama = "Kasir";
        }

        String modal = JOptionPane.showInputDialog(
                this, "Masukkan modal awal:", "200000");

        int modalAwal = 200000;

        try {
            if (modal != null) {
                modalAwal = Integer.parseInt(modal);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Modal tidak valid, menggunakan Rp200.000.");
        }

        shift = new Shift(nama, modalAwal);
        transaksi = new Transaksi();

        refreshKeranjang();
    }

    private void tambahBarang() {
        try {
            Barang barang = (Barang) comboBarang.getSelectedItem();
            int jumlah = Integer.parseInt(txtJumlah.getText());

            if (barang == null) {
                return;
            }

            transaksi.tambahBarang(barang, jumlah);
            refreshKeranjang();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusBarang() {
        String kode = JOptionPane.showInputDialog(
                this, "Masukkan kode barang yang ingin dihapus:");

        if (kode == null || kode.trim().isEmpty()) {
            return;
        }

        try {
            transaksi.hapusBarang(kode.trim());
            refreshKeranjang();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refreshKeranjang() {
        if (transaksi == null) {
            return;
        }

        StringBuilder sb = new StringBuilder();

        sb.append("        SINARMARTPOS\n");
        sb.append("--------------------------------------\n");

        for (DetailTransaksi item : transaksi.getDetail()) {
            sb.append(item.getBarang().getNama())
              .append(" | ")
              .append(item.getJumlah())
              .append(" x Rp")
              .append(item.getBarang().getHarga())
              .append(" | Rp")
              .append(item.getSubtotal())
              .append("\n");
        }

        areaKeranjang.setText(sb.toString());

        lblSubtotal.setText("Subtotal: Rp" + transaksi.getSubtotal());
        lblDiskon.setText("Diskon: Rp" + transaksi.getDiskon());
        lblTotal.setText("Total: Rp" + transaksi.getTotal());
    }

    private void prosesPembayaran() {
        if (transaksi.getDetail().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Keranjang masih kosong.");
            return;
        }

        String[] pilihan = {"Tunai", "QRIS", "Transfer"};

        String metode = (String) JOptionPane.showInputDialog(
                this,
                "Pilih metode pembayaran:",
                "Pembayaran",
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihan,
                pilihan[0]);

        if (metode == null) {
            return;
        }

        Pembayaran pembayaran;

        if (metode.equals("Tunai")) {
            String input = JOptionPane.showInputDialog(
                    this,
                    "Total: Rp" + transaksi.getTotal()
                    + "\nMasukkan uang pelanggan:");

            if (input == null) {
                return;
            }

            try {
                int uang = Integer.parseInt(input);

                pembayaran = new PembayaranTunai(
                        transaksi.getTotal(), uang);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Nominal harus berupa angka.");
                return;
            }

        } else {
            pembayaran = new PembayaranNonTunai(
                    transaksi.getTotal(), metode);
        }

        if (!pembayaran.validasi()) {
            JOptionPane.showMessageDialog(this,
                    "Pembayaran kurang atau tidak valid.");
            return;
        }

        try {
            transaksi.selesaikanTransaksi();

            Struk struk = new Struk(transaksi, pembayaran);
            String isiStruk = struk.buatStruk();

            JOptionPane.showMessageDialog(this,
                    isiStruk,
                    "Struk Pembayaran",
                    JOptionPane.INFORMATION_MESSAGE);

            simpanStruk(isiStruk);

            if (server.isOnline()) {
                boolean berhasil = server.kirimTransaksi(transaksi);

                if (!berhasil) {
                    antrean.tambahAntrean(transaksi);
                }
            } else {
                antrean.tambahAntrean(transaksi);
            }

            JOptionPane.showMessageDialog(this,
                    "Transaksi berhasil!\n"
                    + "Antrean menunggu: "
                    + antrean.getJumlahAntrean());

            transaksi = new Transaksi();
            refreshKeranjang();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Kesalahan Transaksi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void simpanStruk(String isi) {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Simpan struk ke file TXT?",
                "Simpan Struk",
                JOptionPane.YES_NO_OPTION);

        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(
                transaksi.getNomorTransaksi() + ".txt"));

        if (chooser.showSaveDialog(this)
                == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            try (FileWriter writer = new FileWriter(file)) {
                writer.write(isi);

                JOptionPane.showMessageDialog(this,
                        "Struk berhasil disimpan.");

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Gagal menyimpan struk.");
            }
        }
    }

    private void ubahKoneksi() {
        server.setOnline(!server.isOnline());

        if (server.isOnline()) {
            lblStatus.setText("Status: ONLINE");
        } else {
            lblStatus.setText("Status: OFFLINE");
        }
    }

    private void kirimAntrean() {
        if (!server.isOnline()) {
            JOptionPane.showMessageDialog(this,
                    "Server sedang offline.");
            return;
        }

        int terkirim = 0;

        List<Transaksi> salinan = new ArrayList<>(
                antrean.getAntrean());

        for (Transaksi t : salinan) {
            if (server.kirimTransaksi(t)) {
                antrean.hapusAntrean(t);
                terkirim++;
            }
        }

        JOptionPane.showMessageDialog(this,
                "Transaksi berhasil dikirim: " + terkirim
                + "\nSisa antrean: "
                + antrean.getJumlahAntrean());
    }
}