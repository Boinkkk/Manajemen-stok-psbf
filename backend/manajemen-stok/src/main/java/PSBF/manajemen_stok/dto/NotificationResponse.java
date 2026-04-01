package PSBF.manajemen_stok.dto;

import java.time.LocalDateTime;

public class NotificationResponse {

    private final Long id;
    private final Long produkId;
    private final String kodeProduk;
    private final String namaProduk;
    private final String jenis;
    private final String pesan;
    private final String status;
    private final LocalDateTime createdAt;

    public NotificationResponse(
            Long id,
            Long produkId,
            String kodeProduk,
            String namaProduk,
            String jenis,
            String pesan,
            String status,
            LocalDateTime createdAt) {
        this.id = id;
        this.produkId = produkId;
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.jenis = jenis;
        this.pesan = pesan;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Long getProdukId() { return produkId; }
    public String getKodeProduk() { return kodeProduk; }
    public String getNamaProduk() { return namaProduk; }
    public String getJenis() { return jenis; }
    public String getPesan() { return pesan; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
