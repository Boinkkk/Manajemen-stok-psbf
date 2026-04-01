package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.StokKeluarRequest;
import PSBF.manajemen_stok.dto.StokKeluarResponse;
import PSBF.manajemen_stok.service.StokKeluarService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/outgoing-stocks")
public class StokKeluarController {

    private final StokKeluarService stokKeluarService;

    public StokKeluarController(StokKeluarService stokKeluarService) {
        this.stokKeluarService = stokKeluarService;
    }

    @GetMapping
    public ResponseEntity<List<StokKeluarResponse>> findAll() {
        return ResponseEntity.ok(stokKeluarService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StokKeluarResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(stokKeluarService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<StokKeluarResponse> create(
            @Valid @RequestBody StokKeluarRequest request,
            HttpServletRequest httpServletRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(stokKeluarService.create(request, httpServletRequest.getRemoteAddr()));
    }

    @PostMapping("/from-order/{orderId}")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<StokKeluarResponse> createFromOrder(
            @PathVariable Long orderId,
            HttpServletRequest httpServletRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(stokKeluarService.createFromApprovedOrder(orderId, httpServletRequest.getRemoteAddr()));
    }
}
