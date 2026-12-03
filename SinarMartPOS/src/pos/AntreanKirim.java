package pos;

import java.util.ArrayList;
import java.util.List;

public class AntreanKirim {

    private List<Transaksi> antrean;

    public AntreanKirim() {
        antrean = new ArrayList<>();
    }

    public void tambahAntrean(Transaksi transaksi) {
        antrean.add(transaksi);
    }

    public List<Transaksi> getAntrean() {
        return antrean;
    }

    public int getJumlahAntrean() {
        return antrean.size();
    }

    public void hapusAntrean(Transaksi transaksi) {
        antrean.remove(transaksi);
    }
}