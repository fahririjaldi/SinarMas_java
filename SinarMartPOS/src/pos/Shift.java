package pos;

import java.time.LocalDateTime;

public class Shift {

    private String namaKasir;
    private int modalAwal;
    private LocalDateTime waktuMulai;
    private boolean aktif;

    public Shift(String namaKasir, int modalAwal) {
        this.namaKasir = namaKasir;
        this.modalAwal = modalAwal;
        this.waktuMulai = LocalDateTime.now();
        this.aktif = true;
    }

    public String getNamaKasir() {
        return namaKasir;
    }

    public int getModalAwal() {
        return modalAwal;
    }

    public LocalDateTime getWaktuMulai() {
        return waktuMulai;
    }

    public boolean isAktif() {
        return aktif;
    }

    public void tutupShift() {
        if (!aktif) {
            throw new IllegalStateException(
                    "Shift sudah ditutup."
            );
        }

        aktif = false;
    }
}