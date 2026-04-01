package PSBF.manajemen_stok.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class StokKeluarDetailRequest {

    @NotNull(message = "Produk wajib dipilih")
    private Long produkId;

    @NotNull(message = "Batch wajib dipilih")
    private Long batchId;

    @NotNull(message = "Jumlah wajib diisi")
    @Min(value = 1, message = "Jumlah minimal 1")
    private Integer jumlah;

    @NotNull(message = "Harga jual wajib diisi")
    @DecimalMin(value = "0.00", inclusive = true, message = "Harga jual tidak boleh negatif")
    private BigDecimal hargaJual;

    public Long getProdukId() {
        return produkId;
    }

    public void setProdukId(Long produkId) {
        this.produkId = produkId;
    }

    public Long getBatchId() {
        return batchId;
    }

    public void setBatchId(Long batchId) {
        this.batchId = batchId;
    }

    public Integer getJumlah() {
        return jumlah;
    }

    public void setJumlah(Integer jumlah) {
        this.jumlah = jumlah;
    }

    public BigDecimal getHargaJual() {
        return hargaJual;
    }

    public void setHargaJual(BigDecimal hargaJual) {
        this.hargaJual = hargaJual;
    }
}
