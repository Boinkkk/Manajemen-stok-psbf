package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.ProdukRequest;
import PSBF.manajemen_stok.dto.ProdukResponse;
import PSBF.manajemen_stok.service.ProdukService;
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
@RequestMapping("/api/products")
public class ProdukController {

    private final ProdukService produkService;

    public ProdukController(ProdukService produkService) {
        this.produkService = produkService;
    }

    @GetMapping
    public ResponseEntity<List<ProdukResponse>> findAll() {
        return ResponseEntity.ok(produkService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdukResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(produkService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<ProdukResponse> create(@Valid @RequestBody ProdukRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(produkService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<ProdukResponse> update(@PathVariable Long id, @Valid @RequestBody ProdukRequest request) {
        return ResponseEntity.ok(produkService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        produkService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
