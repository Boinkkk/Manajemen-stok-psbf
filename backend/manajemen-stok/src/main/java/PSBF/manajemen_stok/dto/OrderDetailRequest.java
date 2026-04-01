package PSBF.manajemen_stok.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class OrderDetailRequest {

    @NotNull(message = "Produk wajib dipilih")
    private Long produkId;

    @NotNull(message = "Jumlah diminta wajib diisi")
    @Min(value = 1, message = "Jumlah diminta minimal 1")
    private Integer jumlahDiminta;

    @Min(value = 0, message = "Jumlah disetujui tidak boleh negatif")
    private Integer jumlahDisetujui;

    @NotNull(message = "Harga satuan wajib diisi")
    @DecimalMin(value = "0.00", inclusive = true, message = "Harga satuan tidak boleh negatif")
    private BigDecimal hargaSatuan;

    private String catatan;

    public Long getProdukId() {
        return produkId;
    }

    public void setProdukId(Long produkId) {
        this.produkId = produkId;
    }

    public Integer getJumlahDiminta() {
        return jumlahDiminta;
    }

    public void setJumlahDiminta(Integer jumlahDiminta) {
        this.jumlahDiminta = jumlahDiminta;
    }

    public Integer getJumlahDisetujui() {
        return jumlahDisetujui;
    }

    public void setJumlahDisetujui(Integer jumlahDisetujui) {
        this.jumlahDisetujui = jumlahDisetujui;
    }

    public BigDecimal getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(BigDecimal hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }
}
