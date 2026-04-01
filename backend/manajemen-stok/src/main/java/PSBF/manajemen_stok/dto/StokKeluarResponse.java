package PSBF.manajemen_stok.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class StokKeluarResponse {

    private final Long id;
    private final Long distributorId;
    private final String kodeDistributor;
    private final String namaDistributor;
    private final Long penggunaId;
    private final String namaPengguna;
    private final Long idOrder;
    private final String nomorTransaksi;
    private final LocalDate tanggalKeluar;
    private final String catatan;
    private final LocalDateTime createdAt;
    private final List<StokKeluarDetailResponse> details;

    public StokKeluarResponse(
            Long id,
            Long distributorId,
            String kodeDistributor,
            String namaDistributor,
            Long penggunaId,
            String namaPengguna,
            Long idOrder,
            String nomorTransaksi,
            LocalDate tanggalKeluar,
            String catatan,
            LocalDateTime createdAt,
            List<StokKeluarDetailResponse> details) {
        this.id = id;
        this.distributorId = distributorId;
        this.kodeDistributor = kodeDistributor;
        this.namaDistributor = namaDistributor;
        this.penggunaId = penggunaId;
        this.namaPengguna = namaPengguna;
        this.idOrder = idOrder;
        this.nomorTransaksi = nomorTransaksi;
        this.tanggalKeluar = tanggalKeluar;
        this.catatan = catatan;
        this.createdAt = createdAt;
        this.details = details;
    }

    public Long getId() { return id; }
    public Long getDistributorId() { return distributorId; }
    public String getKodeDistributor() { return kodeDistributor; }
    public String getNamaDistributor() { return namaDistributor; }
    public Long getPenggunaId() { return penggunaId; }
    public String getNamaPengguna() { return namaPengguna; }
    public Long getIdOrder() { return idOrder; }
    public String getNomorTransaksi() { return nomorTransaksi; }
    public LocalDate getTanggalKeluar() { return tanggalKeluar; }
    public String getCatatan() { return catatan; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<StokKeluarDetailResponse> getDetails() { return details; }
}
