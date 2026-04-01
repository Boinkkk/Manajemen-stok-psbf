package PSBF.manajemen_stok.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DistributorDistributionResponse {

    private final Long id;
    private final String nomorTransaksi;
    private final LocalDate tanggalKeluar;
    private final String catatan;
    private final Long idOrder;
    private final Long penggunaId;
    private final String namaPengguna;
    private final LocalDateTime createdAt;

    public DistributorDistributionResponse(
            Long id,
            String nomorTransaksi,
            LocalDate tanggalKeluar,
            String catatan,
            Long idOrder,
            Long penggunaId,
            String namaPengguna,
            LocalDateTime createdAt) {
        this.id = id;
        this.nomorTransaksi = nomorTransaksi;
        this.tanggalKeluar = tanggalKeluar;
        this.catatan = catatan;
        this.idOrder = idOrder;
        this.penggunaId = penggunaId;
        this.namaPengguna = namaPengguna;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getNomorTransaksi() { return nomorTransaksi; }
    public LocalDate getTanggalKeluar() { return tanggalKeluar; }
    public String getCatatan() { return catatan; }
    public Long getIdOrder() { return idOrder; }
    public Long getPenggunaId() { return penggunaId; }
    public String getNamaPengguna() { return namaPengguna; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
