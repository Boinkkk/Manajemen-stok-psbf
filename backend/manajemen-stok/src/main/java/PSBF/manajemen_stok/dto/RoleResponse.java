package PSBF.manajemen_stok.dto;

public class RoleResponse {

    private final Long id;
    private final String namaRole;
    private final String deskripsi;

    public RoleResponse(Long id, String namaRole, String deskripsi) {
        this.id = id;
        this.namaRole = namaRole;
        this.deskripsi = deskripsi;
    }

    public Long getId() {
        return id;
    }

    public String getNamaRole() {
        return namaRole;
    }

    public String getDeskripsi() {
        return deskripsi;
    }
}
