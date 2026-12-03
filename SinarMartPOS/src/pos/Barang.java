package pos;

public class Barang {

    // Attribute
    private String kode;
    private String nama;
    private String kategori;
    private int harga;
    private int stok;

    // Constructor
    public Barang(String kode, String nama, String kategori, int harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter
    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Setter
    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    // Menghitung subtotal
    public int hitungSubtotal(int jumlah) {
        return harga * jumlah;
    }

    // Mengurangi stok
    public void kurangiStok(int jumlah) {
        if (jumlah <= stok) {
            stok -= jumlah;
        } else {
            System.out.println("Stok tidak mencukupi!");
        }
    }

    // Menambah stok
    public void tambahStok(int jumlah) {
        stok += jumlah;
    }

    // Override toString agar barang tampil di ComboBox
    @Override
    public String toString() {
        return nama + " - Rp" + harga + " (Stok: " + stok + ")";
    }
}