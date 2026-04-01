package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.SatuanRequest;
import PSBF.manajemen_stok.dto.SatuanResponse;
import PSBF.manajemen_stok.service.SatuanService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/units")
public class SatuanController {

    private final SatuanService satuanService;

    public SatuanController(SatuanService satuanService) {
        this.satuanService = satuanService;
    }

    @GetMapping
    public ResponseEntity<List<SatuanResponse>> findAll() {
        return ResponseEntity.ok(satuanService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SatuanResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(satuanService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<SatuanResponse> create(@Valid @RequestBody SatuanRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(satuanService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<SatuanResponse> update(@PathVariable Long id, @Valid @RequestBody SatuanRequest request) {
        return ResponseEntity.ok(satuanService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        satuanService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
