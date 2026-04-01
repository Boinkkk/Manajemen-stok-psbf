package PSBF.manajemen_stok.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDistribusiResponse {

    private final Long id;
    private final Long distributorId;
    private final String kodeDistributor;
    private final String namaDistributor;
    private final Long penggunaId;
    private final String namaPengguna;
    private final String nomorOrder;
    private final LocalDate tanggalOrder;
    private final LocalDate tanggalDiproses;
    private final String status;
    private final String catatan;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final List<OrderDetailResponse> details;

    public OrderDistribusiResponse(
            Long id,
            Long distributorId,
            String kodeDistributor,
            String namaDistributor,
            Long penggunaId,
            String namaPengguna,
            String nomorOrder,
            LocalDate tanggalOrder,
            LocalDate tanggalDiproses,
            String status,
            String catatan,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            List<OrderDetailResponse> details) {
        this.id = id;
        this.distributorId = distributorId;
        this.kodeDistributor = kodeDistributor;
        this.namaDistributor = namaDistributor;
        this.penggunaId = penggunaId;
        this.namaPengguna = namaPengguna;
        this.nomorOrder = nomorOrder;
        this.tanggalOrder = tanggalOrder;
        this.tanggalDiproses = tanggalDiproses;
        this.status = status;
        this.catatan = catatan;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.details = details;
    }

    public Long getId() { return id; }
    public Long getDistributorId() { return distributorId; }
    public String getKodeDistributor() { return kodeDistributor; }
    public String getNamaDistributor() { return namaDistributor; }
    public Long getPenggunaId() { return penggunaId; }
    public String getNamaPengguna() { return namaPengguna; }
    public String getNomorOrder() { return nomorOrder; }
    public LocalDate getTanggalOrder() { return tanggalOrder; }
    public LocalDate getTanggalDiproses() { return tanggalDiproses; }
    public String getStatus() { return status; }
    public String getCatatan() { return catatan; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public List<OrderDetailResponse> getDetails() { return details; }
}
