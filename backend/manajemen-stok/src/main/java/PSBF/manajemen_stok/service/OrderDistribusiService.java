package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.OrderApprovalItemRequest;
import PSBF.manajemen_stok.dto.OrderDetailRequest;
import PSBF.manajemen_stok.dto.OrderDetailResponse;
import PSBF.manajemen_stok.dto.OrderDistribusiResponse;
import PSBF.manajemen_stok.dto.OrderProcessRequest;
import PSBF.manajemen_stok.dto.OrderRequest;
import PSBF.manajemen_stok.model.DetailOrder;
import PSBF.manajemen_stok.model.OrderDistribusi;
import PSBF.manajemen_stok.model.OrderStatus;
import PSBF.manajemen_stok.model.Pengguna;
import PSBF.manajemen_stok.model.Produk;
import PSBF.manajemen_stok.repository.DetailOrderRepository;
import PSBF.manajemen_stok.repository.OrderDistribusiRepository;
import PSBF.manajemen_stok.repository.StokKeluarRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderDistribusiService {

    private final OrderDistribusiRepository orderDistribusiRepository;
    private final DetailOrderRepository detailOrderRepository;
    private final StokKeluarRepository stokKeluarRepository;
    private final DistributorService distributorService;
    private final ProdukService produkService;
    private final CurrentUserService currentUserService;
    private final AuditTrailService auditTrailService;

    public OrderDistribusiService(
            OrderDistribusiRepository orderDistribusiRepository,
            DetailOrderRepository detailOrderRepository,
            StokKeluarRepository stokKeluarRepository,
            DistributorService distributorService,
            ProdukService produkService,
            CurrentUserService currentUserService,
            AuditTrailService auditTrailService) {
        this.orderDistribusiRepository = orderDistribusiRepository;
        this.detailOrderRepository = detailOrderRepository;
        this.stokKeluarRepository = stokKeluarRepository;
        this.distributorService = distributorService;
        this.produkService = produkService;
        this.currentUserService = currentUserService;
        this.auditTrailService = auditTrailService;
    }

    @Transactional(readOnly = true)
    public List<OrderDistribusiResponse> findAll() {
        return orderDistribusiRepository.findAllByOrderByTanggalOrderDescCreatedAtDesc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderDistribusiResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public OrderDistribusiResponse create(OrderRequest request, String ipAddress) {
        String nomorOrder = request.getNomorOrder().trim();
        if (orderDistribusiRepository.existsByNomorOrder(nomorOrder)) {
            throw new IllegalStateException("Nomor order sudah digunakan");
        }

        validateRequestedStock(request.getDetails());

        Pengguna pengguna = currentUserService.getCurrentUser();

        OrderDistribusi order = new OrderDistribusi();
        order.setDistributor(distributorService.getEntity(request.getDistributorId()));
        order.setPengguna(pengguna);
        order.setNomorOrder(nomorOrder);
        order.setTanggalOrder(request.getTanggalOrder());
        order.setTanggalDiproses(null);
        order.setStatus(OrderStatus.pending);
        order.setCatatan(trimToNull(request.getCatatan()));

        OrderDistribusi savedOrder = orderDistribusiRepository.save(order);

        for (OrderDetailRequest detailRequest : request.getDetails()) {
            addDetail(savedOrder, detailRequest);
        }

        OrderDistribusiResponse response = toResponse(savedOrder);
        auditTrailService.record("CREATE", "ORDER_DISTRIBUSI", null, response, ipAddress);
        return response;
    }

    @Transactional
    public OrderDistribusiResponse process(Long id, OrderProcessRequest request, String ipAddress) {
        OrderDistribusi order = getEntity(id);
        OrderStatus status = parseStatus(request.getStatus());

        List<DetailOrder> details = detailOrderRepository.findAllByOrderId(order.getId());
        if (details.isEmpty()) {
            throw new IllegalStateException("Detail order tidak ditemukan");
        }

        if (status == OrderStatus.pending) {
            throw new IllegalArgumentException("Status pending tidak dapat diproses ulang");
        }

        if (status == OrderStatus.disetujui) {
            applyApprovals(details, request.getApprovals());
            detailOrderRepository.saveAll(details);
        } else if (status == OrderStatus.ditolak) {
            for (DetailOrder detail : details) {
                detail.setJumlahDisetujui(0);
                detail.setCatatan(trimToNull(request.getCatatan()));
            }
            detailOrderRepository.saveAll(details);
        } else if (status == OrderStatus.selesai && !stokKeluarRepository.existsByIdOrder(order.getId())) {
            throw new IllegalStateException("Order belum memiliki transaksi stok keluar");
        }

        order.setStatus(status);
        order.setTanggalDiproses(request.getTanggalDiproses() == null
                ? LocalDate.now()
                : request.getTanggalDiproses());

        if (trimToNull(request.getCatatan()) != null) {
            order.setCatatan(trimToNull(request.getCatatan()));
        }

        OrderDistribusi saved = orderDistribusiRepository.save(order);
        OrderDistribusiResponse response = toResponse(saved);
        auditTrailService.record("PROCESS", "ORDER_DISTRIBUSI", null, response, ipAddress);
        return response;
    }

    @Transactional
    public void markAsCompleted(Long id, String ipAddress) {
        OrderDistribusi order = getEntity(id);
        if (order.getStatus() != OrderStatus.disetujui && order.getStatus() != OrderStatus.selesai) {
            throw new IllegalStateException("Order harus berstatus disetujui sebelum diselesaikan");
        }

        order.setStatus(OrderStatus.selesai);
        if (order.getTanggalDiproses() == null) {
            order.setTanggalDiproses(LocalDate.now());
        }
        orderDistribusiRepository.save(order);
        auditTrailService.record("COMPLETE", "ORDER_DISTRIBUSI", null, toResponse(order), ipAddress);
    }

    @Transactional(readOnly = true)
    public OrderDistribusi getEntity(Long id) {
        return orderDistribusiRepository.findWithDistributorAndPenggunaById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order distribusi tidak ditemukan"));
    }

    @Transactional(readOnly = true)
    public List<DetailOrder> getDetailEntities(Long orderId) {
        getEntity(orderId);
        return detailOrderRepository.findAllByOrderId(orderId);
    }

    private void validateRequestedStock(List<OrderDetailRequest> details) {
        Map<Long, Integer> requestedPerProduct = new HashMap<>();
        for (OrderDetailRequest detail : details) {
            if (detail.getJumlahDiminta() == null || detail.getJumlahDiminta() <= 0) {
                throw new IllegalArgumentException("Jumlah diminta wajib lebih besar dari 0");
            }
            requestedPerProduct.merge(detail.getProdukId(), detail.getJumlahDiminta(), Integer::sum);
        }

        for (Map.Entry<Long, Integer> entry : requestedPerProduct.entrySet()) {
            Produk produk = produkService.getEntity(entry.getKey());
            if (entry.getValue() > produk.getStokTerkini()) {
                throw new IllegalStateException(
                        "Stok produk " + produk.getNamaProduk() + " tidak mencukupi untuk order");
            }
        }
    }

    private void addDetail(OrderDistribusi order, OrderDetailRequest request) {
        if (request.getHargaSatuan() == null || request.getHargaSatuan().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Harga satuan detail order tidak valid");
        }

        Produk produk = produkService.getEntity(request.getProdukId());
        DetailOrder detailOrder = new DetailOrder();
        detailOrder.setOrder(order);
        detailOrder.setProduk(produk);
        detailOrder.setJumlahDiminta(request.getJumlahDiminta());

        Integer approved = Optional.ofNullable(request.getJumlahDisetujui()).orElse(0);
        if (approved < 0 || approved > request.getJumlahDiminta()) {
            throw new IllegalArgumentException("Jumlah disetujui tidak valid");
        }

        detailOrder.setJumlahDisetujui(approved);
        detailOrder.setHargaSatuan(request.getHargaSatuan());
        detailOrder.setSubtotal(calculateSubtotal(request.getHargaSatuan(), request.getJumlahDiminta()));
        detailOrder.setCatatan(trimToNull(request.getCatatan()));

        detailOrderRepository.save(detailOrder);
    }

    private void applyApprovals(List<DetailOrder> details, List<OrderApprovalItemRequest> approvals) {
        Map<Long, OrderApprovalItemRequest> approvalById = approvals == null
                ? Map.of()
                : approvals.stream().collect(Collectors.toMap(
                        OrderApprovalItemRequest::getDetailId,
                        item -> item,
                        (left, right) -> right));

        Map<Long, Integer> approvedPerProduct = new HashMap<>();
        for (DetailOrder detail : details) {
            OrderApprovalItemRequest approval = approvalById.get(detail.getId());
            int approved = approval == null || approval.getJumlahDisetujui() == null
                    ? detail.getJumlahDiminta()
                    : approval.getJumlahDisetujui();

            if (approved < 0 || approved > detail.getJumlahDiminta()) {
                throw new IllegalArgumentException("Jumlah disetujui tidak boleh melebihi jumlah diminta");
            }

            approvedPerProduct.merge(detail.getProduk().getId(), approved, Integer::sum);
        }

        for (Map.Entry<Long, Integer> entry : approvedPerProduct.entrySet()) {
            Produk produk = produkService.getEntity(entry.getKey());
            if (entry.getValue() > produk.getStokTerkini()) {
                throw new IllegalStateException(
                        "Stok produk " + produk.getNamaProduk() + " tidak mencukupi untuk persetujuan order");
            }
        }

        for (DetailOrder detail : details) {
            OrderApprovalItemRequest approval = approvalById.get(detail.getId());
            int approved = approval == null || approval.getJumlahDisetujui() == null
                    ? detail.getJumlahDiminta()
                    : approval.getJumlahDisetujui();

            detail.setJumlahDisetujui(approved);
            if (approval != null) {
                detail.setCatatan(trimToNull(approval.getCatatan()));
            }
            detail.setSubtotal(calculateSubtotal(detail.getHargaSatuan(), detail.getJumlahDiminta()));
        }
    }

    private OrderDistribusiResponse toResponse(OrderDistribusi order) {
        List<OrderDetailResponse> details = detailOrderRepository.findAllByOrderId(order.getId()).stream()
                .map(this::toDetailResponse)
                .toList();

        return new OrderDistribusiResponse(
                order.getId(),
                order.getDistributor().getId(),
                order.getDistributor().getKodeDistributor(),
                order.getDistributor().getNamaDistributor(),
                order.getPengguna().getId(),
                order.getPengguna().getNamaLengkap(),
                order.getNomorOrder(),
                order.getTanggalOrder(),
                order.getTanggalDiproses(),
                order.getStatus().name(),
                order.getCatatan(),
                order.getCreatedAt(),
                order.getUpdatedAt(),
                details);
    }

    private OrderDetailResponse toDetailResponse(DetailOrder detail) {
        return new OrderDetailResponse(
                detail.getId(),
                detail.getProduk().getId(),
                detail.getProduk().getKodeProduk(),
                detail.getProduk().getNamaProduk(),
                detail.getJumlahDiminta(),
                detail.getJumlahDisetujui(),
                detail.getHargaSatuan(),
                detail.getSubtotal(),
                detail.getCatatan());
    }

    private OrderStatus parseStatus(String rawStatus) {
        try {
            return OrderStatus.valueOf(rawStatus.trim().toLowerCase(Locale.ROOT));
        } catch (Exception ex) {
            throw new IllegalArgumentException("Status order tidak valid");
        }
    }

    private BigDecimal calculateSubtotal(BigDecimal price, int quantity) {
        return price.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
