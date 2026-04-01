package PSBF.manajemen_stok.dto;

import java.time.LocalDate;

public class ExpiringBatchResponse {

    private final Long batchId;
    private final String nomorBatch;
    private final LocalDate tanggalExpired;
    private final Long produkId;
    private final String kodeProduk;
    private final String namaProduk;
    private final long sisaHari;

    public ExpiringBatchResponse(
            Long batchId,
            String nomorBatch,
            LocalDate tanggalExpired,
            Long produkId,
            String kodeProduk,
            String namaProduk,
            long sisaHari) {
        this.batchId = batchId;
        this.nomorBatch = nomorBatch;
        this.tanggalExpired = tanggalExpired;
        this.produkId = produkId;
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.sisaHari = sisaHari;
    }

    public Long getBatchId() { return batchId; }
    public String getNomorBatch() { return nomorBatch; }
    public LocalDate getTanggalExpired() { return tanggalExpired; }
    public Long getProdukId() { return produkId; }
    public String getKodeProduk() { return kodeProduk; }
    public String getNamaProduk() { return namaProduk; }
    public long getSisaHari() { return sisaHari; }
}
