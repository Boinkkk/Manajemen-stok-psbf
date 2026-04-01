package PSBF.manajemen_stok.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

public class OrderRequest {

    @NotNull(message = "Distributor wajib dipilih")
    private Long distributorId;

    @NotBlank(message = "Nomor order wajib diisi")
    @Size(max = 30, message = "Nomor order maksimal 30 karakter")
    private String nomorOrder;

    @NotNull(message = "Tanggal order wajib diisi")
    private LocalDate tanggalOrder;

    private String catatan;

    @Valid
    @NotEmpty(message = "Detail order wajib diisi")
    private List<OrderDetailRequest> details;

    public Long getDistributorId() {
        return distributorId;
    }

    public void setDistributorId(Long distributorId) {
        this.distributorId = distributorId;
    }

    public String getNomorOrder() {
        return nomorOrder;
    }

    public void setNomorOrder(String nomorOrder) {
        this.nomorOrder = nomorOrder;
    }

    public LocalDate getTanggalOrder() {
        return tanggalOrder;
    }

    public void setTanggalOrder(LocalDate tanggalOrder) {
        this.tanggalOrder = tanggalOrder;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public List<OrderDetailRequest> getDetails() {
        return details;
    }

    public void setDetails(List<OrderDetailRequest> details) {
        this.details = details;
    }
}
