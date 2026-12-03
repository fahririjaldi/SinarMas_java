package pos;

public abstract class Pembayaran {

    protected int total;

    public Pembayaran(int total) {
        this.total = total;
    }

    public int getTotal() {
        return total;
    }

    public abstract boolean validasi();

    public abstract int getKembalian();
}