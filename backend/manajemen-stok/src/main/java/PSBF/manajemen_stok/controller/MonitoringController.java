package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.ExpiringBatchResponse;
import PSBF.manajemen_stok.dto.StockStatusResponse;
import PSBF.manajemen_stok.service.MonitoringService;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/monitoring")
public class MonitoringController {

    private final MonitoringService monitoringService;

    public MonitoringController(MonitoringService monitoringService) {
        this.monitoringService = monitoringService;
    }

    @GetMapping("/stock-status")
    public ResponseEntity<List<StockStatusResponse>> getStockStatus(
            @RequestParam(defaultValue = "false") boolean lowOnly,
            @RequestParam(defaultValue = "false") boolean outOnly) {
        return ResponseEntity.ok(monitoringService.getStockStatus(lowOnly, outOnly));
    }

    @GetMapping("/expiring-batches")
    public ResponseEntity<List<ExpiringBatchResponse>> getExpiringBatches(
            @RequestParam(defaultValue = "30") int days) {
        return ResponseEntity.ok(monitoringService.getExpiringBatches(days));
    }

    @PostMapping("/notifications/generate")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','STAF_GUDANG','MANAJER')")
    public ResponseEntity<Map<String, Integer>> generateNotifications(
            @RequestParam(defaultValue = "30") int days) {
        int generated = monitoringService.generateNotifications(days);
        return ResponseEntity.ok(Map.of("generated", generated));
    }
}
