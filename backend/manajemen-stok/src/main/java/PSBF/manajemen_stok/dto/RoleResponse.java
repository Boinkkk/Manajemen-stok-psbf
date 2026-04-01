package PSBF.manajemen_stok.dto;

public class RoleResponse {

    private final Integer id;
    private final String namaRole;
    private final String deskripsi;

    public RoleResponse(Integer id, String namaRole, String deskripsi) {
        this.id = id;
        this.namaRole = namaRole;
        this.deskripsi = deskripsi;
    }

    public Integer getId() {
        return id;
    }

    public String getNamaRole() {
        return namaRole;
    }

    public String getDeskripsi() {
        return deskripsi;
    }
}
