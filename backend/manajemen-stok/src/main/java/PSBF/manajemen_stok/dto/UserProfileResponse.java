package PSBF.manajemen_stok.dto;

public class UserProfileResponse {

    private final Integer id;
    private final String namaLengkap;
    private final String username;
    private final String email;
    private final String role;
    private final String status;

    public UserProfileResponse(Integer id, String namaLengkap, String username, String email, String role, String status) {
        this.id = id;
        this.namaLengkap = namaLengkap;
        this.username = username;
        this.email = email;
        this.role = role;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getStatus() {
        return status;
    }
}
