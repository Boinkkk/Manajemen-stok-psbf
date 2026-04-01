package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.BatchRequest;
import PSBF.manajemen_stok.dto.BatchResponse;
import PSBF.manajemen_stok.model.Batch;
import PSBF.manajemen_stok.model.Produk;
import PSBF.manajemen_stok.repository.BatchRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BatchService {

    private final BatchRepository batchRepository;
    private final ProdukService produkService;

    public BatchService(BatchRepository batchRepository, ProdukService produkService) {
        this.batchRepository = batchRepository;
        this.produkService = produkService;
    }

    @Transactional(readOnly = true)
    public List<BatchResponse> findAll() {
        return batchRepository.findAllByOrderByTanggalExpiredAsc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public BatchResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public BatchResponse create(BatchRequest request) {
        validateDates(request);

        if (batchRepository.existsByProdukIdAndNomorBatch(request.getProdukId(), request.getNomorBatch().trim())) {
            throw new IllegalStateException("Nomor batch sudah digunakan untuk produk ini");
        }

        Batch batch = new Batch();
        applyRequest(batch, request);
        return toResponse(batchRepository.save(batch));
    }

    @Transactional
    public BatchResponse update(Long id, BatchRequest request) {
        validateDates(request);

        if (batchRepository.existsByProdukIdAndNomorBatchAndIdNot(
                request.getProdukId(),
                request.getNomorBatch().trim(),
                id)) {
            throw new IllegalStateException("Nomor batch sudah digunakan untuk produk ini");
        }

        Batch batch = getEntity(id);
        applyRequest(batch, request);
        return toResponse(batchRepository.save(batch));
    }

    @Transactional
    public void delete(Long id) {
        batchRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public Batch getEntity(Long id) {
        return batchRepository.findWithProdukById(id)
                .orElseThrow(() -> new IllegalArgumentException("Batch tidak ditemukan"));
    }

    private void applyRequest(Batch batch, BatchRequest request) {
        Produk produk = produkService.getEntity(request.getProdukId());
        batch.setProduk(produk);
        batch.setNomorBatch(request.getNomorBatch().trim());
        batch.setTanggalProduksi(request.getTanggalProduksi());
        batch.setTanggalExpired(request.getTanggalExpired());
        batch.setKeterangan(trimToNull(request.getKeterangan()));
    }

    private void validateDates(BatchRequest request) {
        if (request.getTanggalProduksi() != null
                && request.getTanggalExpired() != null
                && request.getTanggalExpired().isBefore(request.getTanggalProduksi())) {
            throw new IllegalArgumentException("Tanggal expired tidak boleh sebelum tanggal produksi");
        }
    }

    private BatchResponse toResponse(Batch batch) {
        return new BatchResponse(
                batch.getId(),
                batch.getProduk().getId(),
                batch.getProduk().getKodeProduk(),
                batch.getProduk().getNamaProduk(),
                batch.getNomorBatch(),
                batch.getTanggalProduksi(),
                batch.getTanggalExpired(),
                batch.getKeterangan(),
                batch.getCreatedAt());
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
