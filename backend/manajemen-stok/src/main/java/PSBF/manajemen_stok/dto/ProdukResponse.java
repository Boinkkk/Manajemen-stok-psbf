package PSBF.manajemen_stok.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProdukResponse {

    private final Long id;
    private final Long kategoriId;
    private final String namaKategori;
    private final Long satuanId;
    private final String namaSatuan;
    private final String singkatanSatuan;
    private final String kodeProduk;
    private final String namaProduk;
    private final BigDecimal hargaSatuan;
    private final Integer stokTerkini;
    private final Integer stokMinimum;
    private final String deskripsi;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ProdukResponse(
            Long id,
            Long kategoriId,
            String namaKategori,
            Long satuanId,
            String namaSatuan,
            String singkatanSatuan,
            String kodeProduk,
            String namaProduk,
            BigDecimal hargaSatuan,
            Integer stokTerkini,
            Integer stokMinimum,
            String deskripsi,
            LocalDateTime createdAt,
            LocalDateTime updatedAt) {
        this.id = id;
        this.kategoriId = kategoriId;
        this.namaKategori = namaKategori;
        this.satuanId = satuanId;
        this.namaSatuan = namaSatuan;
        this.singkatanSatuan = singkatanSatuan;
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.hargaSatuan = hargaSatuan;
        this.stokTerkini = stokTerkini;
        this.stokMinimum = stokMinimum;
        this.deskripsi = deskripsi;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public Long getKategoriId() { return kategoriId; }
    public String getNamaKategori() { return namaKategori; }
    public Long getSatuanId() { return satuanId; }
    public String getNamaSatuan() { return namaSatuan; }
    public String getSingkatanSatuan() { return singkatanSatuan; }
    public String getKodeProduk() { return kodeProduk; }
    public String getNamaProduk() { return namaProduk; }
    public BigDecimal getHargaSatuan() { return hargaSatuan; }
    public Integer getStokTerkini() { return stokTerkini; }
    public Integer getStokMinimum() { return stokMinimum; }
    public String getDeskripsi() { return deskripsi; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
