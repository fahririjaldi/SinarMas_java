package pos;

import java.util.HashSet;
import java.util.Set;

public class LayananServer {

    private boolean online;
    private Set<String> transaksiDiterima;

    public LayananServer() {
        online = true;
        transaksiDiterima = new HashSet<>();
    }

    public boolean isOnline() {
        return online;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }

    public boolean kirimTransaksi(Transaksi transaksi) {
        if (!online) {
            return false;
        }

        String id = transaksi.getNomorTransaksi();

        if (transaksiDiterima.contains(id)) {
            System.out.println("Transaksi sudah diterima server.");
            return true;
        }

        transaksiDiterima.add(id);

        System.out.println("Transaksi berhasil dikirim: " + id);

        return true;
    }

    public int getJumlahTransaksiDiterima() {
        return transaksiDiterima.size();
    }
}