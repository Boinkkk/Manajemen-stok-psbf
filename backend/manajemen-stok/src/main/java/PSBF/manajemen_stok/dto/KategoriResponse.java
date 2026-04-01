package PSBF.manajemen_stok.dto;

import java.time.LocalDateTime;

public class KategoriResponse {

    private final Long id;
    private final String namaKategori;
    private final String deskripsi;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public KategoriResponse(Long id, String namaKategori, String deskripsi, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.namaKategori = namaKategori;
        this.deskripsi = deskripsi;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
