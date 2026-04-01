package PSBF.manajemen_stok.dto;

import java.time.LocalDateTime;

public class SupplierResponse {

    private final Long id;
    private final String kodeSupplier;
    private final String namaSupplier;
    private final String alamat;
    private final String telepon;
    private final String email;
    private final String kontakPerson;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public SupplierResponse(
            Long id,
            String kodeSupplier,
            String namaSupplier,
            String alamat,
            String telepon,
            String email,
            String kontakPerson,
            LocalDateTime createdAt,
            LocalDateTime updatedAt) {
        this.id = id;
        this.kodeSupplier = kodeSupplier;
        this.namaSupplier = namaSupplier;
        this.alamat = alamat;
        this.telepon = telepon;
        this.email = email;
        this.kontakPerson = kontakPerson;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getKodeSupplier() {
        return kodeSupplier;
    }

    public String getNamaSupplier() {
        return namaSupplier;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public String getEmail() {
        return email;
    }

    public String getKontakPerson() {
        return kontakPerson;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
