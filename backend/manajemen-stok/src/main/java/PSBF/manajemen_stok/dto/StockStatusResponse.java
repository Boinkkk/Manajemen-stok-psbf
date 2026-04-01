package PSBF.manajemen_stok.dto;

public class StockStatusResponse {

    private final Long produkId;
    private final String kodeProduk;
    private final String namaProduk;
    private final String namaKategori;
    private final Integer stokTerkini;
    private final Integer stokMinimum;
    private final String status;

    public StockStatusResponse(
            Long produkId,
            String kodeProduk,
            String namaProduk,
            String namaKategori,
            Integer stokTerkini,
            Integer stokMinimum,
            String status) {
        this.produkId = produkId;
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.namaKategori = namaKategori;
        this.stokTerkini = stokTerkini;
        this.stokMinimum = stokMinimum;
        this.status = status;
    }

    public Long getProdukId() { return produkId; }
    public String getKodeProduk() { return kodeProduk; }
    public String getNamaProduk() { return namaProduk; }
    public String getNamaKategori() { return namaKategori; }
    public Integer getStokTerkini() { return stokTerkini; }
    public Integer getStokMinimum() { return stokMinimum; }
    public String getStatus() { return status; }
}
