package pos;

public class PembayaranTunai extends Pembayaran {

    private int uangDibayar;

    public PembayaranTunai(int total, int uangDibayar) {
        super(total);
        this.uangDibayar = uangDibayar;
    }

    public int getUangDibayar() {
        return uangDibayar;
    }

    @Override
    public boolean validasi() {
        return uangDibayar >= total;
    }

    @Override
    public int getKembalian() {
        if (uangDibayar >= total) {
            return uangDibayar - total;
        }

        return 0;
    }
}