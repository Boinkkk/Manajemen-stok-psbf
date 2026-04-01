package PSBF.manajemen_stok.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SupplierRequest {

    @NotBlank(message = "Kode supplier wajib diisi")
    @Size(max = 20, message = "Kode supplier maksimal 20 karakter")
    private String kodeSupplier;

    @NotBlank(message = "Nama supplier wajib diisi")
    @Size(max = 150, message = "Nama supplier maksimal 150 karakter")
    private String namaSupplier;

    private String alamat;

    @Size(max = 20, message = "Telepon maksimal 20 karakter")
    private String telepon;

    @Size(max = 100, message = "Email maksimal 100 karakter")
    private String email;

    @Size(max = 100, message = "Kontak person maksimal 100 karakter")
    private String kontakPerson;

    public String getKodeSupplier() {
        return kodeSupplier;
    }

    public void setKodeSupplier(String kodeSupplier) {
        this.kodeSupplier = kodeSupplier;
    }

    public String getNamaSupplier() {
        return namaSupplier;
    }

    public void setNamaSupplier(String namaSupplier) {
        this.namaSupplier = namaSupplier;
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
