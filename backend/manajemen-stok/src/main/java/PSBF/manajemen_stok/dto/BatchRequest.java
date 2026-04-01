package PSBF.manajemen_stok.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class BatchRequest {

    @NotNull(message = "Produk wajib dipilih")
    private Long produkId;

    @NotBlank(message = "Nomor batch wajib diisi")
    @Size(max = 50, message = "Nomor batch maksimal 50 karakter")
    private String nomorBatch;

    private LocalDate tanggalProduksi;

    @NotNull(message = "Tanggal expired wajib diisi")
    private LocalDate tanggalExpired;

    @Size(max = 255, message = "Keterangan maksimal 255 karakter")
    private String keterangan;

    public Long getProdukId() {
        return produkId;
    }

    public void setProdukId(Long produkId) {
        this.produkId = produkId;
    }

    public String getNomorBatch() {
        return nomorBatch;
    }

    public void setNomorBatch(String nomorBatch) {
        this.nomorBatch = nomorBatch;
    }

    public LocalDate getTanggalProduksi() {
        return tanggalProduksi;
    }

    public void setTanggalProduksi(LocalDate tanggalProduksi) {
        this.tanggalProduksi = tanggalProduksi;
    }

    public LocalDate getTanggalExpired() {
        return tanggalExpired;
    }

    public void setTanggalExpired(LocalDate tanggalExpired) {
        this.tanggalExpired = tanggalExpired;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}
