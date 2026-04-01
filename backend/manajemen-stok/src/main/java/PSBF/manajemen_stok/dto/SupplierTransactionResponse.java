package PSBF.manajemen_stok.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class SupplierTransactionResponse {

    private final Long id;
    private final String nomorTransaksi;
    private final LocalDate tanggalMasuk;
    private final String catatan;
    private final Long penggunaId;
    private final String namaPengguna;
    private final LocalDateTime createdAt;

    public SupplierTransactionResponse(
            Long id,
            String nomorTransaksi,
            LocalDate tanggalMasuk,
            String catatan,
            Long penggunaId,
            String namaPengguna,
            LocalDateTime createdAt) {
        this.id = id;
        this.nomorTransaksi = nomorTransaksi;
        this.tanggalMasuk = tanggalMasuk;
        this.catatan = catatan;
        this.penggunaId = penggunaId;
        this.namaPengguna = namaPengguna;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getNomorTransaksi() {
        return nomorTransaksi;
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    public String getCatatan() {
        return catatan;
    }

    public Long getPenggunaId() {
        return penggunaId;
    }

    public String getNamaPengguna() {
        return namaPengguna;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
