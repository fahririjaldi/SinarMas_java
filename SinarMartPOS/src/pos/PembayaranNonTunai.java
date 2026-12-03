package pos;

public class PembayaranNonTunai extends Pembayaran {

    private String metode;

    public PembayaranNonTunai(int total, String metode) {
        super(total);
        this.metode = metode;
    }

    public String getMetode() {
        return metode;
    }

    @Override
    public boolean validasi() {
        return total > 0;
    }

    @Override
    public int getKembalian() {
        return 0;
    }
}