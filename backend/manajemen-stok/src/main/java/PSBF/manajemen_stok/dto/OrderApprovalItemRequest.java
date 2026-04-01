package PSBF.manajemen_stok.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class OrderApprovalItemRequest {

    @NotNull(message = "Detail order wajib dipilih")
    private Long detailId;

    @NotNull(message = "Jumlah disetujui wajib diisi")
    @Min(value = 0, message = "Jumlah disetujui tidak boleh negatif")
    private Integer jumlahDisetujui;

    private String catatan;

    public Long getDetailId() {
        return detailId;
    }

    public void setDetailId(Long detailId) {
        this.detailId = detailId;
    }

    public Integer getJumlahDisetujui() {
        return jumlahDisetujui;
    }

    public void setJumlahDisetujui(Integer jumlahDisetujui) {
        this.jumlahDisetujui = jumlahDisetujui;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }
}
