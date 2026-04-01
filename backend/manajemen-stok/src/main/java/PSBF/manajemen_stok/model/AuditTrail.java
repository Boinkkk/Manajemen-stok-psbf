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
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_trail")
public class AuditTrail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_audit")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pengguna", nullable = false)
    private Pengguna pengguna;

    @Column(name = "aksi", nullable = false, length = 50)
    private String aksi;

    @Column(name = "modul", nullable = false, length = 50)
    private String modul;

    @Column(name = "data_lama", columnDefinition = "json")
    private String dataLama;

    @Column(name = "data_baru", columnDefinition = "json")
    private String dataBaru;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "waktu_aksi", nullable = false, insertable = false, updatable = false)
    private LocalDateTime waktuAksi;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Pengguna getPengguna() {
        return pengguna;
    }

    public void setPengguna(Pengguna pengguna) {
        this.pengguna = pengguna;
    }

    public String getAksi() {
        return aksi;
    }

    public void setAksi(String aksi) {
        this.aksi = aksi;
    }

    public String getModul() {
        return modul;
    }

    public void setModul(String modul) {
        this.modul = modul;
    }

    public String getDataLama() {
        return dataLama;
    }

    public void setDataLama(String dataLama) {
        this.dataLama = dataLama;
    }

    public String getDataBaru() {
        return dataBaru;
    }

    public void setDataBaru(String dataBaru) {
        this.dataBaru = dataBaru;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public LocalDateTime getWaktuAksi() {
        return waktuAksi;
    }
}
