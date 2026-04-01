package PSBF.manajemen_stok.dto;

import java.time.LocalDateTime;

public class DistributorResponse {

    private final Long id;
    private final String kodeDistributor;
    private final String namaDistributor;
    private final String alamat;
    private final String telepon;
    private final String email;
    private final String kontakPerson;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public DistributorResponse(
            Long id,
            String kodeDistributor,
            String namaDistributor,
            String alamat,
            String telepon,
            String email,
            String kontakPerson,
            LocalDateTime createdAt,
            LocalDateTime updatedAt) {
        this.id = id;
        this.kodeDistributor = kodeDistributor;
        this.namaDistributor = namaDistributor;
        this.alamat = alamat;
        this.telepon = telepon;
        this.email = email;
        this.kontakPerson = kontakPerson;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public String getKodeDistributor() { return kodeDistributor; }
    public String getNamaDistributor() { return namaDistributor; }
    public String getAlamat() { return alamat; }
    public String getTelepon() { return telepon; }
    public String getEmail() { return email; }
    public String getKontakPerson() { return kontakPerson; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
