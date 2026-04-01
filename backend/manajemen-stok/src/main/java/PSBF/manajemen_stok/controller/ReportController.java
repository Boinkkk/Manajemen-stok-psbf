package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.DashboardSummaryResponse;
import PSBF.manajemen_stok.dto.StockStatusResponse;
import PSBF.manajemen_stok.dto.StokKeluarResponse;
import PSBF.manajemen_stok.service.ReportService;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','MANAJER')")
    public ResponseEntity<DashboardSummaryResponse> getDashboard(
            @RequestParam(defaultValue = "30") int expiringDays) {
        return ResponseEntity.ok(reportService.getDashboardSummary(expiringDays));
    }

    @GetMapping("/stocks")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','MANAJER')")
    public ResponseEntity<List<StockStatusResponse>> getStockReport(
            @RequestParam(required = false) Long kategoriId,
            @RequestParam(defaultValue = "false") boolean lowOnly,
            @RequestParam(defaultValue = "false") boolean outOnly) {
        return ResponseEntity.ok(reportService.getStockReport(kategoriId, lowOnly, outOnly));
    }

    @GetMapping("/distributions")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','MANAJER')")
    public ResponseEntity<List<StokKeluarResponse>> getDistributionReport(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @RequestParam(required = false) Long distributorId) {
        return ResponseEntity.ok(reportService.getDistributionReport(dateFrom, dateTo, distributorId));
    }

    @GetMapping("/stocks/export")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','MANAJER')")
    public ResponseEntity<byte[]> exportStockReport(
            @RequestParam(defaultValue = "excel") String format,
            @RequestParam(required = false) Long kategoriId,
            @RequestParam(defaultValue = "false") boolean lowOnly,
            @RequestParam(defaultValue = "false") boolean outOnly) {
        byte[] body = reportService.exportStockReport(format, kategoriId, lowOnly, outOnly);
        String ext = "pdf".equalsIgnoreCase(format) ? "pdf" : "csv";
        MediaType mediaType = "pdf".equalsIgnoreCase(format) ? MediaType.APPLICATION_PDF : MediaType.TEXT_PLAIN;

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=laporan-stok." + ext)
                .contentType(mediaType)
                .body(body);
    }

    @GetMapping("/distributions/export")
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','MANAJER')")
    public ResponseEntity<byte[]> exportDistributionReport(
            @RequestParam(defaultValue = "excel") String format,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @RequestParam(required = false) Long distributorId) {
        byte[] body = reportService.exportDistributionReport(format, dateFrom, dateTo, distributorId);
        String ext = "pdf".equalsIgnoreCase(format) ? "pdf" : "csv";
        MediaType mediaType = "pdf".equalsIgnoreCase(format) ? MediaType.APPLICATION_PDF : MediaType.TEXT_PLAIN;

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=laporan-distribusi." + ext)
                .contentType(mediaType)
                .body(body);
    }
}
