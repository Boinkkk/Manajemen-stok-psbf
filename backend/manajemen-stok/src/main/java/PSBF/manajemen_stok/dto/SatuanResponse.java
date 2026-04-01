package PSBF.manajemen_stok.dto;

import java.time.LocalDateTime;

public class SatuanResponse {

    private final Long id;
    private final String namaSatuan;
    private final String singkatan;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public SatuanResponse(Long id, String namaSatuan, String singkatan, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.namaSatuan = namaSatuan;
        this.singkatan = singkatan;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getNamaSatuan() {
        return namaSatuan;
    }

    public String getSingkatan() {
        return singkatan;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
