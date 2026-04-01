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
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "batch")
public class Batch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_batch")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_produk", nullable = false)
    private Produk produk;

    @Column(name = "nomor_batch", nullable = false, length = 50)
    private String nomorBatch;

    @Column(name = "tanggal_produksi")
    private LocalDate tanggalProduksi;

    @Column(name = "tanggal_expired", nullable = false)
    private LocalDate tanggalExpired;

    @Column(name = "keterangan", length = 255)
    private String keterangan;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Produk getProduk() {
        return produk;
    }

    public void setProduk(Produk produk) {
        this.produk = produk;
    }

    public String getNomorBatch() {
        return nomorBatch;
    }

    public void setNomorBatch(String nomorBatch) {
        this.nomorBatch = nomorBatch;
    }

    public LocalDate getTanggalProduksi() {
        return tanggalProduksi;
    }

    public void setTanggalProduksi(LocalDate tanggalProduksi) {
        this.tanggalProduksi = tanggalProduksi;
    }

    public LocalDate getTanggalExpired() {
        return tanggalExpired;
    }

    public void setTanggalExpired(LocalDate tanggalExpired) {
        this.tanggalExpired = tanggalExpired;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
