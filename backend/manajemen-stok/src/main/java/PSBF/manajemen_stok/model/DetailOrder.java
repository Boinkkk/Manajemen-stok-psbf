package PSBF.manajemen_stok.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "detail_order")
public class DetailOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detail_order")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_order", nullable = false)
    private OrderDistribusi order;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_produk", nullable = false)
    private Produk produk;

    @Column(name = "jumlah_diminta", nullable = false)
    private Integer jumlahDiminta;

    @Column(name = "jumlah_disetujui")
    private Integer jumlahDisetujui;

    @Column(name = "harga_satuan", nullable = false, precision = 15, scale = 2)
    private BigDecimal hargaSatuan;

    @Column(name = "subtotal", nullable = false, precision = 15, scale = 2)
    private BigDecimal subtotal;

    @Column(name = "catatan", length = 255)
    private String catatan;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OrderDistribusi getOrder() {
        return order;
    }

    public void setOrder(OrderDistribusi order) {
        this.order = order;
    }

    public Produk getProduk() {
        return produk;
    }

    public void setProduk(Produk produk) {
        this.produk = produk;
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

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }
}
