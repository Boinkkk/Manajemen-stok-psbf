package PSBF.manajemen_stok.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class ProdukRequest {

    @NotNull(message = "Kategori wajib dipilih")
    private Long kategoriId;

    @NotNull(message = "Satuan wajib dipilih")
    private Long satuanId;

    @NotBlank(message = "Kode produk wajib diisi")
    @Size(max = 30, message = "Kode produk maksimal 30 karakter")
    private String kodeProduk;

    @NotBlank(message = "Nama produk wajib diisi")
    @Size(max = 150, message = "Nama produk maksimal 150 karakter")
    private String namaProduk;

    @NotNull(message = "Harga satuan wajib diisi")
    @DecimalMin(value = "0.00", inclusive = true, message = "Harga satuan tidak boleh negatif")
    private BigDecimal hargaSatuan;

    @NotNull(message = "Stok terkini wajib diisi")
    @DecimalMin(value = "0", inclusive = true, message = "Stok terkini tidak boleh negatif")
    private Integer stokTerkini;

    @NotNull(message = "Stok minimum wajib diisi")
    @DecimalMin(value = "0", inclusive = true, message = "Stok minimum tidak boleh negatif")
    private Integer stokMinimum;

    private String deskripsi;

    public Long getKategoriId() {
        return kategoriId;
    }

    public void setKategoriId(Long kategoriId) {
        this.kategoriId = kategoriId;
    }

    public Long getSatuanId() {
        return satuanId;
    }

    public void setSatuanId(Long satuanId) {
        this.satuanId = satuanId;
    }

    public String getKodeProduk() {
        return kodeProduk;
    }

    public void setKodeProduk(String kodeProduk) {
        this.kodeProduk = kodeProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public BigDecimal getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(BigDecimal hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }

    public Integer getStokTerkini() {
        return stokTerkini;
    }

    public void setStokTerkini(Integer stokTerkini) {
        this.stokTerkini = stokTerkini;
    }

    public Integer getStokMinimum() {
        return stokMinimum;
    }

    public void setStokMinimum(Integer stokMinimum) {
        this.stokMinimum = stokMinimum;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }
}
