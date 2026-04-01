package PSBF.manajemen_stok.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

public class StokKeluarRequest {

    @NotNull(message = "Distributor wajib dipilih")
    private Long distributorId;

    private Long idOrder;

    @NotBlank(message = "Nomor transaksi wajib diisi")
    @Size(max = 30, message = "Nomor transaksi maksimal 30 karakter")
    private String nomorTransaksi;

    @NotNull(message = "Tanggal keluar wajib diisi")
    private LocalDate tanggalKeluar;

    private String catatan;

    @Valid
    @NotEmpty(message = "Detail stok keluar wajib diisi")
    private List<StokKeluarDetailRequest> details;

    public Long getDistributorId() {
        return distributorId;
    }

    public void setDistributorId(Long distributorId) {
        this.distributorId = distributorId;
    }

    public Long getIdOrder() {
        return idOrder;
    }

    public void setIdOrder(Long idOrder) {
        this.idOrder = idOrder;
    }

    public String getNomorTransaksi() {
        return nomorTransaksi;
    }

    public void setNomorTransaksi(String nomorTransaksi) {
        this.nomorTransaksi = nomorTransaksi;
    }

    public LocalDate getTanggalKeluar() {
        return tanggalKeluar;
    }

    public void setTanggalKeluar(LocalDate tanggalKeluar) {
        this.tanggalKeluar = tanggalKeluar;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public List<StokKeluarDetailRequest> getDetails() {
        return details;
    }

    public void setDetails(List<StokKeluarDetailRequest> details) {
        this.details = details;
    }
}
