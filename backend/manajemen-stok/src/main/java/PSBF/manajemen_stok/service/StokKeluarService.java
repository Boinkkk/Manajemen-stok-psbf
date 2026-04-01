package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.StokKeluarDetailRequest;
import PSBF.manajemen_stok.dto.StokKeluarDetailResponse;
import PSBF.manajemen_stok.dto.StokKeluarRequest;
import PSBF.manajemen_stok.dto.StokKeluarResponse;
import PSBF.manajemen_stok.model.Batch;
import PSBF.manajemen_stok.model.DetailOrder;
import PSBF.manajemen_stok.model.DetailStokKeluar;
import PSBF.manajemen_stok.model.OrderDistribusi;
import PSBF.manajemen_stok.model.OrderStatus;
import PSBF.manajemen_stok.model.Pengguna;
import PSBF.manajemen_stok.model.Produk;
import PSBF.manajemen_stok.model.StokKeluar;
import PSBF.manajemen_stok.repository.BatchRepository;
import PSBF.manajemen_stok.repository.DetailStokKeluarRepository;
import PSBF.manajemen_stok.repository.DetailStokMasukRepository;
import PSBF.manajemen_stok.repository.StokKeluarRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StokKeluarService {

    private final StokKeluarRepository stokKeluarRepository;
    private final DetailStokKeluarRepository detailStokKeluarRepository;
    private final DetailStokMasukRepository detailStokMasukRepository;
    private final BatchRepository batchRepository;
    private final DistributorService distributorService;
    private final ProdukService produkService;
    private final BatchService batchService;
    private final OrderDistribusiService orderDistribusiService;
    private final CurrentUserService currentUserService;
    private final AuditTrailService auditTrailService;

    public StokKeluarService(
            StokKeluarRepository stokKeluarRepository,
            DetailStokKeluarRepository detailStokKeluarRepository,
            DetailStokMasukRepository detailStokMasukRepository,
            BatchRepository batchRepository,
            DistributorService distributorService,
            ProdukService produkService,
            BatchService batchService,
            OrderDistribusiService orderDistribusiService,
            CurrentUserService currentUserService,
            AuditTrailService auditTrailService) {
        this.stokKeluarRepository = stokKeluarRepository;
        this.detailStokKeluarRepository = detailStokKeluarRepository;
        this.detailStokMasukRepository = detailStokMasukRepository;
        this.batchRepository = batchRepository;
        this.distributorService = distributorService;
        this.produkService = produkService;
        this.batchService = batchService;
        this.orderDistribusiService = orderDistribusiService;
        this.currentUserService = currentUserService;
        this.auditTrailService = auditTrailService;
    }

    @Transactional(readOnly = true)
    public List<StokKeluarResponse> findAll() {
        return stokKeluarRepository.findAllByOrderByTanggalKeluarDescCreatedAtDesc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public StokKeluarResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public StokKeluarResponse create(StokKeluarRequest request, String ipAddress) {
        String nomorTransaksi = request.getNomorTransaksi().trim();
        if (stokKeluarRepository.existsByNomorTransaksi(nomorTransaksi)) {
            throw new IllegalStateException("Nomor transaksi stok keluar sudah digunakan");
        }

        Pengguna pengguna = currentUserService.getCurrentUser();

        if (request.getIdOrder() != null) {
            OrderDistribusi order = orderDistribusiService.getEntity(request.getIdOrder());
            if (order.getStatus() != OrderStatus.disetujui && order.getStatus() != OrderStatus.selesai) {
                throw new IllegalStateException("Order harus berstatus disetujui sebelum dikonversi");
            }
            if (!order.getDistributor().getId().equals(request.getDistributorId())) {
                throw new IllegalArgumentException("Distributor transaksi tidak sesuai dengan distributor order");
            }
            if (stokKeluarRepository.existsByIdOrder(request.getIdOrder())) {
                throw new IllegalStateException("Order tersebut sudah memiliki transaksi stok keluar");
            }
        }

        StokKeluar stokKeluar = new StokKeluar();
        stokKeluar.setPengguna(pengguna);
        stokKeluar.setDistributor(distributorService.getEntity(request.getDistributorId()));
        stokKeluar.setIdOrder(request.getIdOrder());
        stokKeluar.setNomorTransaksi(nomorTransaksi);
        stokKeluar.setTanggalKeluar(request.getTanggalKeluar());
        stokKeluar.setCatatan(trimToNull(request.getCatatan()));

        StokKeluar saved = stokKeluarRepository.save(stokKeluar);
        addManualDetails(saved, request.getDetails());

        if (request.getIdOrder() != null) {
            orderDistribusiService.markAsCompleted(request.getIdOrder(), ipAddress);
        }

        StokKeluarResponse response = toResponse(saved);
        auditTrailService.record("CREATE", "STOK_KELUAR", null, response, ipAddress);
        return response;
    }

    @Transactional
    public StokKeluarResponse createFromApprovedOrder(Long orderId, String ipAddress) {
        if (stokKeluarRepository.existsByIdOrder(orderId)) {
            throw new IllegalStateException("Order sudah pernah dikonversi menjadi stok keluar");
        }

        OrderDistribusi order = orderDistribusiService.getEntity(orderId);
        if (order.getStatus() != OrderStatus.disetujui) {
            throw new IllegalStateException("Hanya order berstatus disetujui yang dapat dikonversi");
        }

        List<DetailOrder> orderDetails = orderDistribusiService.getDetailEntities(orderId);
        List<GeneratedDetail> generatedDetails = buildDetailsFromOrder(orderDetails);

        if (generatedDetails.isEmpty()) {
            throw new IllegalStateException("Order tidak memiliki jumlah disetujui untuk diproses");
        }

        Pengguna pengguna = currentUserService.getCurrentUser();

        StokKeluar stokKeluar = new StokKeluar();
        stokKeluar.setPengguna(pengguna);
        stokKeluar.setDistributor(order.getDistributor());
        stokKeluar.setIdOrder(order.getId());
        stokKeluar.setNomorTransaksi(generateAutoTransactionNumber());
        stokKeluar.setTanggalKeluar(LocalDate.now());
        stokKeluar.setCatatan("Konversi otomatis dari order " + order.getNomorOrder());

        StokKeluar saved = stokKeluarRepository.save(stokKeluar);
        saveGeneratedDetails(saved, generatedDetails);

        orderDistribusiService.markAsCompleted(orderId, ipAddress);

        StokKeluarResponse response = toResponse(saved);
        auditTrailService.record("CONVERT", "STOK_KELUAR", null, response, ipAddress);
        return response;
    }

    @Transactional(readOnly = true)
    public StokKeluar getEntity(Long id) {
        return stokKeluarRepository.findWithDistributorAndPenggunaById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transaksi stok keluar tidak ditemukan"));
    }

    private void addManualDetails(StokKeluar stokKeluar, List<StokKeluarDetailRequest> details) {
        Map<Long, Integer> requestedByBatch = new HashMap<>();
        Map<Long, Integer> requestedByProduct = new HashMap<>();

        for (StokKeluarDetailRequest request : details) {
            validateDetailRequest(request);

            Produk produk = produkService.getEntity(request.getProdukId());
            Batch batch = batchService.getEntity(request.getBatchId());
            if (!batch.getProduk().getId().equals(produk.getId())) {
                throw new IllegalArgumentException("Batch tidak sesuai dengan produk pada detail stok keluar");
            }

            int availableBatch = calculateAvailableBatch(batch.getId()) - requestedByBatch.getOrDefault(batch.getId(), 0);
            if (request.getJumlah() > availableBatch) {
                throw new IllegalStateException("Stok batch " + batch.getNomorBatch() + " tidak mencukupi");
            }

            requestedByBatch.merge(batch.getId(), request.getJumlah(), Integer::sum);
            requestedByProduct.merge(produk.getId(), request.getJumlah(), Integer::sum);

            DetailStokKeluar detail = new DetailStokKeluar();
            detail.setStokKeluar(stokKeluar);
            detail.setProduk(produk);
            detail.setBatch(batch);
            detail.setJumlah(request.getJumlah());
            detail.setHargaJual(request.getHargaJual());
            detail.setSubtotal(calculateSubtotal(request.getHargaJual(), request.getJumlah()));
            detailStokKeluarRepository.save(detail);
        }

        for (Map.Entry<Long, Integer> entry : requestedByProduct.entrySet()) {
            Produk produk = produkService.getEntity(entry.getKey());
            if (entry.getValue() > produk.getStokTerkini()) {
                throw new IllegalStateException("Stok produk " + produk.getNamaProduk() + " tidak mencukupi");
            }
        }
    }

    private List<GeneratedDetail> buildDetailsFromOrder(List<DetailOrder> orderDetails) {
        List<GeneratedDetail> results = new ArrayList<>();
        Map<Long, Integer> reservedByBatch = new HashMap<>();

        for (DetailOrder orderDetail : orderDetails) {
            int approved = orderDetail.getJumlahDisetujui() == null ? 0 : orderDetail.getJumlahDisetujui();
            if (approved <= 0) {
                continue;
            }

            Produk produk = orderDetail.getProduk();
            if (approved > produk.getStokTerkini()) {
                throw new IllegalStateException("Stok produk " + produk.getNamaProduk() + " tidak mencukupi");
            }

            int remaining = approved;
            List<Batch> batches = batchRepository.findAllByProdukIdOrderByTanggalExpiredAsc(produk.getId());
            if (batches.isEmpty()) {
                throw new IllegalStateException("Produk " + produk.getNamaProduk() + " belum memiliki batch");
            }

            for (Batch batch : batches) {
                int available = calculateAvailableBatch(batch.getId()) - reservedByBatch.getOrDefault(batch.getId(), 0);
                if (available <= 0) {
                    continue;
                }

                int allocated = Math.min(remaining, available);
                if (allocated > 0) {
                    results.add(new GeneratedDetail(produk, batch, allocated, orderDetail.getHargaSatuan()));
                    reservedByBatch.merge(batch.getId(), allocated, Integer::sum);
                    remaining -= allocated;
                }

                if (remaining == 0) {
                    break;
                }
            }

            if (remaining > 0) {
                throw new IllegalStateException("Stok batch produk " + produk.getNamaProduk() + " tidak mencukupi");
            }
        }

        return results;
    }

    private void saveGeneratedDetails(StokKeluar stokKeluar, List<GeneratedDetail> details) {
        for (GeneratedDetail item : details) {
            DetailStokKeluar detail = new DetailStokKeluar();
            detail.setStokKeluar(stokKeluar);
            detail.setProduk(item.produk());
            detail.setBatch(item.batch());
            detail.setJumlah(item.jumlah());
            detail.setHargaJual(item.harga());
            detail.setSubtotal(calculateSubtotal(item.harga(), item.jumlah()));
            detailStokKeluarRepository.save(detail);
        }
    }

    private void validateDetailRequest(StokKeluarDetailRequest request) {
        if (request.getJumlah() == null || request.getJumlah() <= 0) {
            throw new IllegalArgumentException("Jumlah detail stok keluar wajib lebih besar dari 0");
        }
        if (request.getHargaJual() == null || request.getHargaJual().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Harga jual detail stok keluar tidak valid");
        }
    }

    private int calculateAvailableBatch(Long batchId) {
        int masuk = detailStokMasukRepository.sumJumlahByBatchId(batchId);
        int keluar = detailStokKeluarRepository.sumJumlahByBatchId(batchId);
        return Math.max(masuk - keluar, 0);
    }

    private StokKeluarResponse toResponse(StokKeluar stokKeluar) {
        List<StokKeluarDetailResponse> details = detailStokKeluarRepository.findAllByStokKeluarId(stokKeluar.getId()).stream()
                .map(this::toDetailResponse)
                .toList();

        return new StokKeluarResponse(
                stokKeluar.getId(),
                stokKeluar.getDistributor().getId(),
                stokKeluar.getDistributor().getKodeDistributor(),
                stokKeluar.getDistributor().getNamaDistributor(),
                stokKeluar.getPengguna().getId(),
                stokKeluar.getPengguna().getNamaLengkap(),
                stokKeluar.getIdOrder(),
                stokKeluar.getNomorTransaksi(),
                stokKeluar.getTanggalKeluar(),
                stokKeluar.getCatatan(),
                stokKeluar.getCreatedAt(),
                details);
    }

    private StokKeluarDetailResponse toDetailResponse(DetailStokKeluar detail) {
        return new StokKeluarDetailResponse(
                detail.getId(),
                detail.getProduk().getId(),
                detail.getProduk().getKodeProduk(),
                detail.getProduk().getNamaProduk(),
                detail.getBatch().getId(),
                detail.getBatch().getNomorBatch(),
                detail.getJumlah(),
                detail.getHargaJual(),
                detail.getSubtotal());
    }

    private String generateAutoTransactionNumber() {
        String prefix = "OUT-" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE) + "-";
        int sequence = 1;
        String candidate = prefix + String.format("%03d", sequence);

        while (stokKeluarRepository.existsByNomorTransaksi(candidate)) {
            sequence++;
            candidate = prefix + String.format("%03d", sequence);
        }

        return candidate;
    }

    private BigDecimal calculateSubtotal(BigDecimal price, int quantity) {
        return price.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }

    private record GeneratedDetail(Produk produk, Batch batch, int jumlah, BigDecimal harga) {
    }
}
