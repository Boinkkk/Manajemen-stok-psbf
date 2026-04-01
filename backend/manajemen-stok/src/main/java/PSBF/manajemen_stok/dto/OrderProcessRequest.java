package PSBF.manajemen_stok.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.List;

public class OrderProcessRequest {

    @NotBlank(message = "Status wajib diisi")
    private String status;

    private LocalDate tanggalDiproses;

    private String catatan;

    @Valid
    private List<OrderApprovalItemRequest> approvals;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getTanggalDiproses() {
        return tanggalDiproses;
    }

    public void setTanggalDiproses(LocalDate tanggalDiproses) {
        this.tanggalDiproses = tanggalDiproses;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public List<OrderApprovalItemRequest> getApprovals() {
        return approvals;
    }

    public void setApprovals(List<OrderApprovalItemRequest> approvals) {
        this.approvals = approvals;
    }
}
