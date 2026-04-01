package PSBF.manajemen_stok.dto;

import java.math.BigDecimal;

public class StokKeluarDetailResponse {

    private final Long id;
    private final Long produkId;
    private final String kodeProduk;
    private final String namaProduk;
    private final Long batchId;
    private final String nomorBatch;
    private final Integer jumlah;
    private final BigDecimal hargaJual;
    private final BigDecimal subtotal;

    public StokKeluarDetailResponse(
            Long id,
            Long produkId,
            String kodeProduk,
            String namaProduk,
            Long batchId,
            String nomorBatch,
            Integer jumlah,
            BigDecimal hargaJual,
            BigDecimal subtotal) {
        this.id = id;
        this.produkId = produkId;
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.batchId = batchId;
        this.nomorBatch = nomorBatch;
        this.jumlah = jumlah;
        this.hargaJual = hargaJual;
        this.subtotal = subtotal;
    }

    public Long getId() { return id; }
    public Long getProdukId() { return produkId; }
    public String getKodeProduk() { return kodeProduk; }
    public String getNamaProduk() { return namaProduk; }
    public Long getBatchId() { return batchId; }
    public String getNomorBatch() { return nomorBatch; }
    public Integer getJumlah() { return jumlah; }
    public BigDecimal getHargaJual() { return hargaJual; }
    public BigDecimal getSubtotal() { return subtotal; }
}
