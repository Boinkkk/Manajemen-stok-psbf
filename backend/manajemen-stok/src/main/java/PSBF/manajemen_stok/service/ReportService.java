package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.DashboardSummaryResponse;
import PSBF.manajemen_stok.dto.ExpiringBatchResponse;
import PSBF.manajemen_stok.dto.StockStatusResponse;
import PSBF.manajemen_stok.dto.StokKeluarResponse;
import PSBF.manajemen_stok.model.NotificationStatus;
import PSBF.manajemen_stok.model.OrderStatus;
import PSBF.manajemen_stok.repository.DistributorRepository;
import PSBF.manajemen_stok.repository.NotifikasiRepository;
import PSBF.manajemen_stok.repository.OrderDistribusiRepository;
import PSBF.manajemen_stok.repository.ProdukRepository;
import PSBF.manajemen_stok.repository.StokKeluarRepository;
import PSBF.manajemen_stok.repository.StokMasukRepository;
import PSBF.manajemen_stok.repository.SupplierRepository;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReportService {

    private final ProdukRepository produkRepository;
    private final SupplierRepository supplierRepository;
    private final DistributorRepository distributorRepository;
    private final StokMasukRepository stokMasukRepository;
    private final StokKeluarRepository stokKeluarRepository;
    private final OrderDistribusiRepository orderDistribusiRepository;
    private final NotifikasiRepository notifikasiRepository;
    private final CurrentUserService currentUserService;
    private final MonitoringService monitoringService;
    private final StokKeluarService stokKeluarService;

    public ReportService(
            ProdukRepository produkRepository,
            SupplierRepository supplierRepository,
            DistributorRepository distributorRepository,
            StokMasukRepository stokMasukRepository,
            StokKeluarRepository stokKeluarRepository,
            OrderDistribusiRepository orderDistribusiRepository,
            NotifikasiRepository notifikasiRepository,
            CurrentUserService currentUserService,
            MonitoringService monitoringService,
            StokKeluarService stokKeluarService) {
        this.produkRepository = produkRepository;
        this.supplierRepository = supplierRepository;
        this.distributorRepository = distributorRepository;
        this.stokMasukRepository = stokMasukRepository;
        this.stokKeluarRepository = stokKeluarRepository;
        this.orderDistribusiRepository = orderDistribusiRepository;
        this.notifikasiRepository = notifikasiRepository;
        this.currentUserService = currentUserService;
        this.monitoringService = monitoringService;
        this.stokKeluarService = stokKeluarService;
    }

    @Transactional(readOnly = true)
    public DashboardSummaryResponse getDashboardSummary(int expiringDaysThreshold) {
        long currentUserId = currentUserService.getCurrentUser().getId();
        List<StockStatusResponse> lowStockProducts = monitoringService.getStockStatus(true, false);
        List<ExpiringBatchResponse> expiringBatches = monitoringService.getExpiringBatches(expiringDaysThreshold);

        return new DashboardSummaryResponse(
                produkRepository.count(),
                supplierRepository.count(),
                distributorRepository.count(),
                stokMasukRepository.count(),
                stokKeluarRepository.count(),
                orderDistribusiRepository.countByStatus(OrderStatus.pending),
                notifikasiRepository.countByPenggunaIdAndStatus(currentUserId, NotificationStatus.belum_dibaca),
                lowStockProducts,
                expiringBatches);
    }

    @Transactional(readOnly = true)
    public List<StockStatusResponse> getStockReport(Long kategoriId, Boolean onlyLowOrEmpty, Boolean onlyOutOfStock) {
        List<StockStatusResponse> statuses = monitoringService.getStockStatus(onlyLowOrEmpty, onlyOutOfStock);
        if (kategoriId == null) {
            return statuses;
        }

        return statuses.stream()
                .filter(status -> produkRepository.findWithKategoriAndSatuanById(status.getProdukId())
                        .map(produk -> produk.getKategori().getId().equals(kategoriId))
                        .orElse(false))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StokKeluarResponse> getDistributionReport(
            LocalDate dateFrom,
            LocalDate dateTo,
            Long distributorId) {
        return stokKeluarService.findAll().stream()
                .filter(item -> distributorId == null || item.getDistributorId().equals(distributorId))
                .filter(item -> dateFrom == null || !item.getTanggalKeluar().isBefore(dateFrom))
                .filter(item -> dateTo == null || !item.getTanggalKeluar().isAfter(dateTo))
                .toList();
    }

    @Transactional(readOnly = true)
    public byte[] exportStockReport(String format, Long kategoriId, Boolean onlyLowOrEmpty, Boolean onlyOutOfStock) {
        List<StockStatusResponse> rows = getStockReport(kategoriId, onlyLowOrEmpty, onlyOutOfStock);
        if ("pdf".equalsIgnoreCase(format)) {
            List<String> lines = rows.stream()
                    .map(row -> row.getKodeProduk()
                            + " | " + row.getNamaProduk()
                            + " | stok " + row.getStokTerkini()
                            + " | min " + row.getStokMinimum()
                            + " | " + row.getStatus())
                    .toList();
            return generateSimplePdf("Laporan Stok", lines);
        }

        StringBuilder csv = new StringBuilder();
        csv.append("kode_produk,nama_produk,kategori,stok_terkini,stok_minimum,status\n");
        for (StockStatusResponse row : rows) {
            csv.append(csvValue(row.getKodeProduk())).append(',')
                    .append(csvValue(row.getNamaProduk())).append(',')
                    .append(csvValue(row.getNamaKategori())).append(',')
                    .append(row.getStokTerkini()).append(',')
                    .append(row.getStokMinimum()).append(',')
                    .append(csvValue(row.getStatus())).append('\n');
        }
        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Transactional(readOnly = true)
    public byte[] exportDistributionReport(String format, LocalDate dateFrom, LocalDate dateTo, Long distributorId) {
        List<StokKeluarResponse> rows = getDistributionReport(dateFrom, dateTo, distributorId);
        if ("pdf".equalsIgnoreCase(format)) {
            List<String> lines = rows.stream()
                    .map(row -> row.getNomorTransaksi()
                            + " | " + row.getTanggalKeluar()
                            + " | " + row.getNamaDistributor()
                            + " | total " + formatMoney(sumSubtotal(row)))
                    .toList();
            return generateSimplePdf("Laporan Distribusi", lines);
        }

        StringBuilder csv = new StringBuilder();
        csv.append("nomor_transaksi,tanggal_keluar,distributor,total_nilai,catatan\n");
        for (StokKeluarResponse row : rows) {
            csv.append(csvValue(row.getNomorTransaksi())).append(',')
                    .append(row.getTanggalKeluar()).append(',')
                    .append(csvValue(row.getNamaDistributor())).append(',')
                    .append(sumSubtotal(row)).append(',')
                    .append(csvValue(row.getCatatan())).append('\n');
        }
        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }

    private BigDecimal sumSubtotal(StokKeluarResponse response) {
        return response.getDetails().stream()
                .map(item -> item.getSubtotal() == null ? BigDecimal.ZERO : item.getSubtotal())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private String formatMoney(BigDecimal value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }

    private String csvValue(String value) {
        if (value == null) {
            return "\"\"";
        }
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private byte[] generateSimplePdf(String title, List<String> lines) {
        List<String> contentLines = new ArrayList<>();
        contentLines.add(title);
        contentLines.add("Generated at: " + LocalDateTime.now());
        contentLines.add("");
        contentLines.addAll(lines);

        String contentStream = buildPdfTextStream(contentLines);
        byte[] streamBytes = contentStream.getBytes(StandardCharsets.US_ASCII);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        List<Integer> offsets = new ArrayList<>();

        write(out, "%PDF-1.4\n");

        offsets.add(out.size());
        write(out, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

        offsets.add(out.size());
        write(out, "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");

        offsets.add(out.size());
        write(out, "3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] "
                + "/Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>\nendobj\n");

        offsets.add(out.size());
        write(out, "4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\nendobj\n");

        offsets.add(out.size());
        write(out, "5 0 obj\n<< /Length " + streamBytes.length + " >>\nstream\n");
        out.writeBytes(streamBytes);
        write(out, "\nendstream\nendobj\n");

        int xrefStart = out.size();
        write(out, "xref\n0 6\n");
        write(out, "0000000000 65535 f \n");
        for (int offset : offsets) {
            write(out, String.format(Locale.ROOT, "%010d 00000 n \n", offset));
        }

        write(out, "trailer\n<< /Size 6 /Root 1 0 R >>\n");
        write(out, "startxref\n" + xrefStart + "\n%%EOF");
        return out.toByteArray();
    }

    private String buildPdfTextStream(List<String> lines) {
        StringBuilder builder = new StringBuilder();
        builder.append("BT\n");
        builder.append("/F1 10 Tf\n");
        builder.append("50 790 Td\n");

        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) {
                builder.append("0 -14 Td\n");
            }
            builder.append("(").append(escapePdfText(lines.get(i))).append(") Tj\n");
        }

        builder.append("ET");
        return builder.toString();
    }

    private String escapePdfText(String value) {
        return value
                .replace("\\", "\\\\")
                .replace("(", "\\(")
                .replace(")", "\\)");
    }

    private void write(ByteArrayOutputStream out, String text) {
        out.writeBytes(text.getBytes(StandardCharsets.US_ASCII));
    }
}
