package PSBF.manajemen_stok.dto;

import java.math.BigDecimal;

public class OrderDetailResponse {

    private final Long id;
    private final Long produkId;
    private final String kodeProduk;
    private final String namaProduk;
    private final Integer jumlahDiminta;
    private final Integer jumlahDisetujui;
    private final BigDecimal hargaSatuan;
    private final BigDecimal subtotal;
    private final String catatan;

    public OrderDetailResponse(
            Long id,
            Long produkId,
            String kodeProduk,
            String namaProduk,
            Integer jumlahDiminta,
            Integer jumlahDisetujui,
            BigDecimal hargaSatuan,
            BigDecimal subtotal,
            String catatan) {
        this.id = id;
        this.produkId = produkId;
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.jumlahDiminta = jumlahDiminta;
        this.jumlahDisetujui = jumlahDisetujui;
        this.hargaSatuan = hargaSatuan;
        this.subtotal = subtotal;
        this.catatan = catatan;
    }

    public Long getId() { return id; }
    public Long getProdukId() { return produkId; }
    public String getKodeProduk() { return kodeProduk; }
    public String getNamaProduk() { return namaProduk; }
    public Integer getJumlahDiminta() { return jumlahDiminta; }
    public Integer getJumlahDisetujui() { return jumlahDisetujui; }
    public BigDecimal getHargaSatuan() { return hargaSatuan; }
    public BigDecimal getSubtotal() { return subtotal; }
    public String getCatatan() { return catatan; }
}
