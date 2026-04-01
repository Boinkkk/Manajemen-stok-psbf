package PSBF.manajemen_stok.dto;

import java.time.LocalDateTime;

public class AuditTrailResponse {

    private final Long id;
    private final Long penggunaId;
    private final String namaPengguna;
    private final String aksi;
    private final String modul;
    private final String dataLama;
    private final String dataBaru;
    private final String ipAddress;
    private final LocalDateTime waktuAksi;

    public AuditTrailResponse(
            Long id,
            Long penggunaId,
            String namaPengguna,
            String aksi,
            String modul,
            String dataLama,
            String dataBaru,
            String ipAddress,
            LocalDateTime waktuAksi) {
        this.id = id;
        this.penggunaId = penggunaId;
        this.namaPengguna = namaPengguna;
        this.aksi = aksi;
        this.modul = modul;
        this.dataLama = dataLama;
        this.dataBaru = dataBaru;
        this.ipAddress = ipAddress;
        this.waktuAksi = waktuAksi;
    }

    public Long getId() { return id; }
    public Long getPenggunaId() { return penggunaId; }
    public String getNamaPengguna() { return namaPengguna; }
    public String getAksi() { return aksi; }
    public String getModul() { return modul; }
    public String getDataLama() { return dataLama; }
    public String getDataBaru() { return dataBaru; }
    public String getIpAddress() { return ipAddress; }
    public LocalDateTime getWaktuAksi() { return waktuAksi; }
}
