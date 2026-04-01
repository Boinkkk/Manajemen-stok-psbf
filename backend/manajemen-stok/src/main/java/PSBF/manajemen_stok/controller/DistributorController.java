package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.DistributorDistributionResponse;
import PSBF.manajemen_stok.dto.DistributorRequest;
import PSBF.manajemen_stok.dto.DistributorResponse;
import PSBF.manajemen_stok.service.DistributorService;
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
@RequestMapping("/api/distributors")
public class DistributorController {

    private final DistributorService distributorService;

    public DistributorController(DistributorService distributorService) {
        this.distributorService = distributorService;
    }

    @GetMapping
    public ResponseEntity<List<DistributorResponse>> findAll() {
        return ResponseEntity.ok(distributorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DistributorResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(distributorService.findById(id));
    }

    @GetMapping("/{id}/distribution-history")
    public ResponseEntity<List<DistributorDistributionResponse>> getDistributionHistory(@PathVariable Long id) {
        return ResponseEntity.ok(distributorService.getDistributionHistory(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<DistributorResponse> create(@Valid @RequestBody DistributorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(distributorService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<DistributorResponse> update(@PathVariable Long id, @Valid @RequestBody DistributorRequest request) {
        return ResponseEntity.ok(distributorService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRATOR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        distributorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
