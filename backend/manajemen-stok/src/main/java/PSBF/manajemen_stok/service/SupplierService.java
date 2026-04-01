package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.SupplierRequest;
import PSBF.manajemen_stok.dto.SupplierResponse;
import PSBF.manajemen_stok.dto.SupplierTransactionResponse;
import PSBF.manajemen_stok.model.Supplier;
import PSBF.manajemen_stok.repository.StokMasukRepository;
import PSBF.manajemen_stok.repository.SupplierRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;
    private final StokMasukRepository stokMasukRepository;

    public SupplierService(
            SupplierRepository supplierRepository,
            StokMasukRepository stokMasukRepository) {
        this.supplierRepository = supplierRepository;
        this.stokMasukRepository = stokMasukRepository;
    }

    @Transactional(readOnly = true)
    public List<SupplierResponse> findAll() {
        return supplierRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SupplierResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public SupplierResponse create(SupplierRequest request) {
        String kodeSupplier = request.getKodeSupplier().trim();
        if (supplierRepository.existsByKodeSupplier(kodeSupplier)) {
            throw new IllegalStateException("Kode supplier sudah digunakan");
        }

        Supplier supplier = new Supplier();
        applyRequest(supplier, request);
        return toResponse(supplierRepository.save(supplier));
    }

    @Transactional
    public SupplierResponse update(Long id, SupplierRequest request) {
        Supplier supplier = getEntity(id);
        String kodeSupplier = request.getKodeSupplier().trim();

        if (supplierRepository.existsByKodeSupplierAndIdNot(kodeSupplier, id)) {
            throw new IllegalStateException("Kode supplier sudah digunakan");
        }

        applyRequest(supplier, request);
        return toResponse(supplierRepository.save(supplier));
    }

    @Transactional
    public void delete(Long id) {
        supplierRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public List<SupplierTransactionResponse> getIncomingStockHistory(Long supplierId) {
        getEntity(supplierId);
        return stokMasukRepository.findAllBySupplierIdOrderByTanggalMasukDescCreatedAtDesc(supplierId)
                .stream()
                .map(stokMasuk -> new SupplierTransactionResponse(
                        stokMasuk.getId(),
                        stokMasuk.getNomorTransaksi(),
                        stokMasuk.getTanggalMasuk(),
                        stokMasuk.getCatatan(),
                        stokMasuk.getPengguna().getId(),
                        stokMasuk.getPengguna().getNamaLengkap(),
                        stokMasuk.getCreatedAt()))
                .toList();
    }

    @Transactional(readOnly = true)
    public Supplier getEntity(Long id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Supplier tidak ditemukan"));
    }

    private void applyRequest(Supplier supplier, SupplierRequest request) {
        supplier.setKodeSupplier(request.getKodeSupplier().trim());
        supplier.setNamaSupplier(request.getNamaSupplier().trim());
        supplier.setAlamat(trimToNull(request.getAlamat()));
        supplier.setTelepon(trimToNull(request.getTelepon()));
        supplier.setEmail(trimToNull(request.getEmail()));
        supplier.setKontakPerson(trimToNull(request.getKontakPerson()));
    }

    private SupplierResponse toResponse(Supplier supplier) {
        return new SupplierResponse(
                supplier.getId(),
                supplier.getKodeSupplier(),
                supplier.getNamaSupplier(),
                supplier.getAlamat(),
                supplier.getTelepon(),
                supplier.getEmail(),
                supplier.getKontakPerson(),
                supplier.getCreatedAt(),
                supplier.getUpdatedAt());
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
