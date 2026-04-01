package PSBF.manajemen_stok.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

public class StokMasukRequest {

    @NotNull(message = "Supplier wajib dipilih")
    private Long supplierId;

    @NotBlank(message = "Nomor transaksi wajib diisi")
    @Size(max = 30, message = "Nomor transaksi maksimal 30 karakter")
    private String nomorTransaksi;

    @NotNull(message = "Tanggal masuk wajib diisi")
    private LocalDate tanggalMasuk;

    private String catatan;

    @Valid
    @NotEmpty(message = "Detail stok masuk wajib diisi")
    private List<StokMasukDetailRequest> details;

    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public String getNomorTransaksi() {
        return nomorTransaksi;
    }

    public void setNomorTransaksi(String nomorTransaksi) {
        this.nomorTransaksi = nomorTransaksi;
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public List<StokMasukDetailRequest> getDetails() {
        return details;
    }

    public void setDetails(List<StokMasukDetailRequest> details) {
        this.details = details;
    }
}
