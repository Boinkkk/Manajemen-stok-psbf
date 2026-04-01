package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.KategoriRequest;
import PSBF.manajemen_stok.dto.KategoriResponse;
import PSBF.manajemen_stok.service.KategoriService;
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
@RequestMapping("/api/categories")
public class KategoriController {

    private final KategoriService kategoriService;

    public KategoriController(KategoriService kategoriService) {
        this.kategoriService = kategoriService;
    }

    @GetMapping
    public ResponseEntity<List<KategoriResponse>> findAll() {
        return ResponseEntity.ok(kategoriService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KategoriResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(kategoriService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<KategoriResponse> create(@Valid @RequestBody KategoriRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(kategoriService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<KategoriResponse> update(@PathVariable Long id, @Valid @RequestBody KategoriRequest request) {
        return ResponseEntity.ok(kategoriService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        kategoriService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
