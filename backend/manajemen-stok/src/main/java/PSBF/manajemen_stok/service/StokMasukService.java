package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.StokMasukDetailRequest;
import PSBF.manajemen_stok.dto.StokMasukDetailResponse;
import PSBF.manajemen_stok.dto.StokMasukRequest;
import PSBF.manajemen_stok.dto.StokMasukResponse;
import PSBF.manajemen_stok.model.Batch;
import PSBF.manajemen_stok.model.DetailStokMasuk;
import PSBF.manajemen_stok.model.Pengguna;
import PSBF.manajemen_stok.model.Produk;
import PSBF.manajemen_stok.model.StokMasuk;
import PSBF.manajemen_stok.repository.DetailStokMasukRepository;
import PSBF.manajemen_stok.repository.StokMasukRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StokMasukService {

    private final StokMasukRepository stokMasukRepository;
    private final DetailStokMasukRepository detailStokMasukRepository;
    private final SupplierService supplierService;
    private final ProdukService produkService;
    private final BatchService batchService;
    private final CurrentUserService currentUserService;
    private final AuditTrailService auditTrailService;

    public StokMasukService(
            StokMasukRepository stokMasukRepository,
            DetailStokMasukRepository detailStokMasukRepository,
            SupplierService supplierService,
            ProdukService produkService,
            BatchService batchService,
            CurrentUserService currentUserService,
            AuditTrailService auditTrailService) {
        this.stokMasukRepository = stokMasukRepository;
        this.detailStokMasukRepository = detailStokMasukRepository;
        this.supplierService = supplierService;
        this.produkService = produkService;
        this.batchService = batchService;
        this.currentUserService = currentUserService;
        this.auditTrailService = auditTrailService;
    }

    @Transactional(readOnly = true)
    public List<StokMasukResponse> findAll() {
        return stokMasukRepository.findAllByOrderByTanggalMasukDescCreatedAtDesc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public StokMasukResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public StokMasukResponse create(StokMasukRequest request, String ipAddress) {
        String nomorTransaksi = request.getNomorTransaksi().trim();
        if (stokMasukRepository.existsByNomorTransaksi(nomorTransaksi)) {
            throw new IllegalStateException("Nomor transaksi stok masuk sudah digunakan");
        }

        Pengguna pengguna = currentUserService.getCurrentUser();

        StokMasuk stokMasuk = new StokMasuk();
        stokMasuk.setSupplier(supplierService.getEntity(request.getSupplierId()));
        stokMasuk.setPengguna(pengguna);
        stokMasuk.setNomorTransaksi(nomorTransaksi);
        stokMasuk.setTanggalMasuk(request.getTanggalMasuk());
        stokMasuk.setCatatan(trimToNull(request.getCatatan()));

        StokMasuk saved = stokMasukRepository.save(stokMasuk);

        for (StokMasukDetailRequest detailRequest : request.getDetails()) {
            addDetail(saved, detailRequest);
        }

        StokMasukResponse response = toResponse(saved);
        auditTrailService.record("CREATE", "STOK_MASUK", null, response, ipAddress);
        return response;
    }

    @Transactional(readOnly = true)
    public StokMasuk getEntity(Long id) {
        return stokMasukRepository.findWithSupplierAndPenggunaById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transaksi stok masuk tidak ditemukan"));
    }

    private void addDetail(StokMasuk stokMasuk, StokMasukDetailRequest request) {
        if (request.getJumlah() == null || request.getJumlah() <= 0) {
            throw new IllegalArgumentException("Jumlah detail stok masuk wajib lebih besar dari 0");
        }

        if (request.getHargaBeli() == null || request.getHargaBeli().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Harga beli detail stok masuk tidak valid");
        }

        Produk produk = produkService.getEntity(request.getProdukId());
        Batch batch = batchService.getEntity(request.getBatchId());

        if (!batch.getProduk().getId().equals(produk.getId())) {
            throw new IllegalArgumentException("Batch tidak sesuai dengan produk yang dipilih");
        }

        DetailStokMasuk detail = new DetailStokMasuk();
        detail.setStokMasuk(stokMasuk);
        detail.setProduk(produk);
        detail.setBatch(batch);
        detail.setJumlah(request.getJumlah());
        detail.setHargaBeli(request.getHargaBeli());
        detail.setSubtotal(calculateSubtotal(request.getHargaBeli(), request.getJumlah()));

        detailStokMasukRepository.save(detail);
    }

    private StokMasukResponse toResponse(StokMasuk stokMasuk) {
        List<StokMasukDetailResponse> details = detailStokMasukRepository.findAllByStokMasukId(stokMasuk.getId()).stream()
                .map(this::toDetailResponse)
                .toList();

        return new StokMasukResponse(
                stokMasuk.getId(),
                stokMasuk.getSupplier().getId(),
                stokMasuk.getSupplier().getKodeSupplier(),
                stokMasuk.getSupplier().getNamaSupplier(),
                stokMasuk.getPengguna().getId(),
                stokMasuk.getPengguna().getNamaLengkap(),
                stokMasuk.getNomorTransaksi(),
                stokMasuk.getTanggalMasuk(),
                stokMasuk.getCatatan(),
                stokMasuk.getCreatedAt(),
                details);
    }

    private StokMasukDetailResponse toDetailResponse(DetailStokMasuk detail) {
        return new StokMasukDetailResponse(
                detail.getId(),
                detail.getProduk().getId(),
                detail.getProduk().getKodeProduk(),
                detail.getProduk().getNamaProduk(),
                detail.getBatch().getId(),
                detail.getBatch().getNomorBatch(),
                detail.getJumlah(),
                detail.getHargaBeli(),
                detail.getSubtotal());
    }

    private BigDecimal calculateSubtotal(BigDecimal price, int quantity) {
        return price.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
