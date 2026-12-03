package pos;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaksi {

    private String nomorTransaksi;
    private LocalDate tanggal;
    private List<DetailTransaksi> detail;
    private boolean lunas;

    private static int nomorUrut = 1;

    public Transaksi() {
        this.tanggal = LocalDate.now();
        this.detail = new ArrayList<>();
        this.lunas = false;
        this.nomorTransaksi = buatNomorTransaksi();
    }

    private String buatNomorTransaksi() {
        String tanggalFormat = tanggal.format(
                DateTimeFormatter.ofPattern("yyyyMMdd")
        );

        return String.format("TRX-%s-%04d",
                tanggalFormat, nomorUrut++);
    }

    public String getNomorTransaksi() {
        return nomorTransaksi;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public List<DetailTransaksi> getDetail() {
        return detail;
    }

    public boolean isLunas() {
        return lunas;
    }

    public void tambahBarang(Barang barang, int jumlah) {
        if (lunas) {
            throw new IllegalStateException(
                    "Transaksi sudah lunas."
            );
        }

        if (jumlah <= 0) {
            throw new IllegalArgumentException(
                    "Jumlah harus lebih dari 0."
            );
        }

        if (barang.getStok() < jumlah) {
            throw new IllegalArgumentException(
                    "Stok barang tidak mencukupi."
            );
        }

        for (DetailTransaksi item : detail) {
            if (item.getBarang().getKode().equals(barang.getKode())) {
                int jumlahBaru = item.getJumlah() + jumlah;

                if (jumlahBaru > barang.getStok()) {
                    throw new IllegalArgumentException(
                            "Jumlah melebihi stok tersedia."
                    );
                }

                item.setJumlah(jumlahBaru);
                return;
            }
        }

        detail.add(new DetailTransaksi(barang, jumlah));
    }

    public void hapusBarang(String kode) {
        if (lunas) {
            throw new IllegalStateException(
                    "Transaksi sudah lunas tidak bisa diubah."
            );
        }

        detail.removeIf(item ->
                item.getBarang().getKode().equals(kode)
        );
    }

    public int getSubtotal() {
        int subtotal = 0;

        for (DetailTransaksi item : detail) {
            subtotal += item.getSubtotal();
        }

        return subtotal;
    }

    public int getDiskon() {
        if (getSubtotal() > 100000) {
            return (int) (getSubtotal() * 0.05);
        }

        return 0;
    }

    public int getTotal() {
        return getSubtotal() - getDiskon();
    }

    public void selesaikanTransaksi() {
        if (lunas) {
            throw new IllegalStateException(
                    "Transaksi sudah pernah diselesaikan."
            );
        }

        if (detail.isEmpty()) {
            throw new IllegalStateException(
                    "Keranjang masih kosong."
            );
        }

        for (DetailTransaksi item : detail) {
            if (item.getBarang().getStok() < item.getJumlah()) {
                throw new IllegalStateException(
                        "Stok berubah dan tidak mencukupi."
                );
            }
        }

        for (DetailTransaksi item : detail) {
            item.getBarang().kurangiStok(item.getJumlah());
        }

        lunas = true;
    }
}