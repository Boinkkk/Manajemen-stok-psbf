package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.StokMasukRequest;
import PSBF.manajemen_stok.dto.StokMasukResponse;
import PSBF.manajemen_stok.service.StokMasukService;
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
@RequestMapping("/api/incoming-stocks")
public class StokMasukController {

    private final StokMasukService stokMasukService;

    public StokMasukController(StokMasukService stokMasukService) {
        this.stokMasukService = stokMasukService;
    }

    @GetMapping
    public ResponseEntity<List<StokMasukResponse>> findAll() {
        return ResponseEntity.ok(stokMasukService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StokMasukResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(stokMasukService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<StokMasukResponse> create(
            @Valid @RequestBody StokMasukRequest request,
            HttpServletRequest httpServletRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(stokMasukService.create(request, httpServletRequest.getRemoteAddr()));
    }
}
