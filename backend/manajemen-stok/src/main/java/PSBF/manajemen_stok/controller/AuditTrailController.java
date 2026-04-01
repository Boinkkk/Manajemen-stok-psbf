package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.AuditTrailResponse;
import PSBF.manajemen_stok.service.AuditTrailService;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/audit-trail")
public class AuditTrailController {

    private final AuditTrailService auditTrailService;

    public AuditTrailController(AuditTrailService auditTrailService) {
        this.auditTrailService = auditTrailService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','MANAJER')")
    public ResponseEntity<List<AuditTrailResponse>> findAll(
            @RequestParam(required = false) String modul,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @RequestParam(required = false) Long penggunaId) {
        return ResponseEntity.ok(auditTrailService.findAll(modul, dateFrom, dateTo, penggunaId));
    }
}
