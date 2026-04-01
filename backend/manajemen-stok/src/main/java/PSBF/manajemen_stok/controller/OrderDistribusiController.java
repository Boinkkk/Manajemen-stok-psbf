package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.OrderDistribusiResponse;
import PSBF.manajemen_stok.dto.OrderProcessRequest;
import PSBF.manajemen_stok.dto.OrderRequest;
import PSBF.manajemen_stok.service.OrderDistribusiService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/distribution-orders")
public class OrderDistribusiController {

    private final OrderDistribusiService orderDistribusiService;

    public OrderDistribusiController(OrderDistribusiService orderDistribusiService) {
        this.orderDistribusiService = orderDistribusiService;
    }

    @GetMapping
    public ResponseEntity<List<OrderDistribusiResponse>> findAll() {
        return ResponseEntity.ok(orderDistribusiService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDistribusiResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(orderDistribusiService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<OrderDistribusiResponse> create(
            @Valid @RequestBody OrderRequest request,
            HttpServletRequest httpServletRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderDistribusiService.create(request, httpServletRequest.getRemoteAddr()));
    }

    @PutMapping("/{id}/process")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG')")
    public ResponseEntity<OrderDistribusiResponse> process(
            @PathVariable Long id,
            @Valid @RequestBody OrderProcessRequest request,
            HttpServletRequest httpServletRequest) {
        return ResponseEntity.ok(orderDistribusiService.process(id, request, httpServletRequest.getRemoteAddr()));
    }
}
