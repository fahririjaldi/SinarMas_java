package pos;

public class Struk {

    private Transaksi transaksi;
    private Pembayaran pembayaran;

    public Struk(Transaksi transaksi, Pembayaran pembayaran) {
        this.transaksi = transaksi;
        this.pembayaran = pembayaran;
    }

    public String buatStruk() {
        StringBuilder sb = new StringBuilder();

        sb.append("       TOKO SINAR MART\n");
        sb.append("================================\n");
        sb.append("No: ").append(transaksi.getNomorTransaksi()).append("\n");
        sb.append("--------------------------------\n");

        for (DetailTransaksi item : transaksi.getDetail()) {
            sb.append(item.getBarang().getNama()).append("\n");
            sb.append(item.getJumlah()).append(" x ")
              .append(item.getBarang().getHarga()).append(" = ")
              .append(item.getSubtotal()).append("\n");
        }

        sb.append("--------------------------------\n");
        sb.append("Subtotal : Rp").append(transaksi.getSubtotal()).append("\n");
        sb.append("Diskon  : Rp").append(transaksi.getDiskon()).append("\n");
        sb.append("Total   : Rp").append(transaksi.getTotal()).append("\n");
        sb.append("================================\n");
        sb.append("Terima kasih telah berbelanja!\n");

        if (pembayaran instanceof PembayaranTunai) {
            PembayaranTunai tunai = (PembayaranTunai) pembayaran;

            sb.append("Tunai    : Rp")
              .append(tunai.getUangDibayar()).append("\n");

            sb.append("Kembali  : Rp")
              .append(tunai.getKembalian()).append("\n");
        } else if (pembayaran instanceof PembayaranNonTunai) {
            PembayaranNonTunai nonTunai =
                    (PembayaranNonTunai) pembayaran;

            sb.append("Metode   : ")
              .append(nonTunai.getMetode()).append("\n");
        }

        return sb.toString();
    }
}