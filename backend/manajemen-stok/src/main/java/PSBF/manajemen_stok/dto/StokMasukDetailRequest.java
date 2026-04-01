package PSBF.manajemen_stok.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class StokMasukDetailRequest {

    @NotNull(message = "Produk wajib dipilih")
    private Long produkId;

    @NotNull(message = "Batch wajib dipilih")
    private Long batchId;

    @NotNull(message = "Jumlah wajib diisi")
    @Min(value = 1, message = "Jumlah minimal 1")
    private Integer jumlah;

    @NotNull(message = "Harga beli wajib diisi")
    @DecimalMin(value = "0.00", inclusive = true, message = "Harga beli tidak boleh negatif")
    private BigDecimal hargaBeli;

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

    public BigDecimal getHargaBeli() {
        return hargaBeli;
    }

    public void setHargaBeli(BigDecimal hargaBeli) {
        this.hargaBeli = hargaBeli;
    }
}
