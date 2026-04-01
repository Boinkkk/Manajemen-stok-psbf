package PSBF.manajemen_stok.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class BatchResponse {

    private final Long id;
    private final Long produkId;
    private final String kodeProduk;
    private final String namaProduk;
    private final String nomorBatch;
    private final LocalDate tanggalProduksi;
    private final LocalDate tanggalExpired;
    private final String keterangan;
    private final LocalDateTime createdAt;

    public BatchResponse(
            Long id,
            Long produkId,
            String kodeProduk,
            String namaProduk,
            String nomorBatch,
            LocalDate tanggalProduksi,
            LocalDate tanggalExpired,
            String keterangan,
            LocalDateTime createdAt) {
        this.id = id;
        this.produkId = produkId;
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.nomorBatch = nomorBatch;
        this.tanggalProduksi = tanggalProduksi;
        this.tanggalExpired = tanggalExpired;
        this.keterangan = keterangan;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Long getProdukId() { return produkId; }
    public String getKodeProduk() { return kodeProduk; }
    public String getNamaProduk() { return namaProduk; }
    public String getNomorBatch() { return nomorBatch; }
    public LocalDate getTanggalProduksi() { return tanggalProduksi; }
    public LocalDate getTanggalExpired() { return tanggalExpired; }
    public String getKeterangan() { return keterangan; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
