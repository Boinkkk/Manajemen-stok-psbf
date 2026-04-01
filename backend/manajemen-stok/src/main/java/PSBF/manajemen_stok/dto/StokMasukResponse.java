package PSBF.manajemen_stok.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class StokMasukResponse {

    private final Long id;
    private final Long supplierId;
    private final String kodeSupplier;
    private final String namaSupplier;
    private final Long penggunaId;
    private final String namaPengguna;
    private final String nomorTransaksi;
    private final LocalDate tanggalMasuk;
    private final String catatan;
    private final LocalDateTime createdAt;
    private final List<StokMasukDetailResponse> details;

    public StokMasukResponse(
            Long id,
            Long supplierId,
            String kodeSupplier,
            String namaSupplier,
            Long penggunaId,
            String namaPengguna,
            String nomorTransaksi,
            LocalDate tanggalMasuk,
            String catatan,
            LocalDateTime createdAt,
            List<StokMasukDetailResponse> details) {
        this.id = id;
        this.supplierId = supplierId;
        this.kodeSupplier = kodeSupplier;
        this.namaSupplier = namaSupplier;
        this.penggunaId = penggunaId;
        this.namaPengguna = namaPengguna;
        this.nomorTransaksi = nomorTransaksi;
        this.tanggalMasuk = tanggalMasuk;
        this.catatan = catatan;
        this.createdAt = createdAt;
        this.details = details;
    }

    public Long getId() { return id; }
    public Long getSupplierId() { return supplierId; }
    public String getKodeSupplier() { return kodeSupplier; }
    public String getNamaSupplier() { return namaSupplier; }
    public Long getPenggunaId() { return penggunaId; }
    public String getNamaPengguna() { return namaPengguna; }
    public String getNomorTransaksi() { return nomorTransaksi; }
    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public String getCatatan() { return catatan; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<StokMasukDetailResponse> getDetails() { return details; }
}
