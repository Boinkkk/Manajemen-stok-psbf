package PSBF.manajemen_stok.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SatuanRequest {

    @NotBlank(message = "Nama satuan wajib diisi")
    @Size(max = 50, message = "Nama satuan maksimal 50 karakter")
    private String namaSatuan;

    @NotBlank(message = "Singkatan wajib diisi")
    @Size(max = 10, message = "Singkatan maksimal 10 karakter")
    private String singkatan;

    public String getNamaSatuan() {
        return namaSatuan;
    }

    public void setNamaSatuan(String namaSatuan) {
        this.namaSatuan = namaSatuan;
    }

    public String getSingkatan() {
        return singkatan;
    }

    public void setSingkatan(String singkatan) {
        this.singkatan = singkatan;
    }
}
