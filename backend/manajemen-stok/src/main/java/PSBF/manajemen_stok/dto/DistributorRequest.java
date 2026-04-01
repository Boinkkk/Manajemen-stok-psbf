package PSBF.manajemen_stok.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DistributorRequest {

    @NotBlank(message = "Kode distributor wajib diisi")
    @Size(max = 20, message = "Kode distributor maksimal 20 karakter")
    private String kodeDistributor;

    @NotBlank(message = "Nama distributor wajib diisi")
    @Size(max = 150, message = "Nama distributor maksimal 150 karakter")
    private String namaDistributor;

    private String alamat;

    @Size(max = 20, message = "Telepon maksimal 20 karakter")
    private String telepon;

    @Size(max = 100, message = "Email maksimal 100 karakter")
    private String email;

    @Size(max = 100, message = "Kontak person maksimal 100 karakter")
    private String kontakPerson;

    public String getKodeDistributor() {
        return kodeDistributor;
    }

    public void setKodeDistributor(String kodeDistributor) {
        this.kodeDistributor = kodeDistributor;
    }

    public String getNamaDistributor() {
        return namaDistributor;
    }

    public void setNamaDistributor(String namaDistributor) {
        this.namaDistributor = namaDistributor;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getKontakPerson() {
        return kontakPerson;
    }

    public void setKontakPerson(String kontakPerson) {
        this.kontakPerson = kontakPerson;
    }
}
