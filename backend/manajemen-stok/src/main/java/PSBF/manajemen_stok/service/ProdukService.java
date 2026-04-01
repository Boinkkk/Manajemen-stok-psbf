package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.ProdukRequest;
import PSBF.manajemen_stok.dto.ProdukResponse;
import PSBF.manajemen_stok.model.Produk;
import PSBF.manajemen_stok.repository.ProdukRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdukService {

    private final ProdukRepository produkRepository;
    private final KategoriService kategoriService;
    private final SatuanService satuanService;

    public ProdukService(
            ProdukRepository produkRepository,
            KategoriService kategoriService,
            SatuanService satuanService) {
        this.produkRepository = produkRepository;
        this.kategoriService = kategoriService;
        this.satuanService = satuanService;
    }

    @Transactional(readOnly = true)
    public List<ProdukResponse> findAll() {
        return produkRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProdukResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public ProdukResponse create(ProdukRequest request) {
        validateUniquenessForCreate(request);

        Produk produk = new Produk();
        applyRequest(produk, request);
        return toResponse(produkRepository.save(produk));
    }

    @Transactional
    public ProdukResponse update(Long id, ProdukRequest request) {
        Produk produk = getEntity(id);
        validateUniquenessForUpdate(id, request);

        applyRequest(produk, request);
        return toResponse(produkRepository.save(produk));
    }

    @Transactional
    public void delete(Long id) {
        produkRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public Produk getEntity(Long id) {
        return produkRepository.findWithKategoriAndSatuanById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produk tidak ditemukan"));
    }

    private void validateUniquenessForCreate(ProdukRequest request) {
        String kodeProduk = request.getKodeProduk().trim();
        String namaProduk = request.getNamaProduk().trim();

        if (produkRepository.existsByKodeProduk(kodeProduk)) {
            throw new IllegalStateException("Kode produk sudah digunakan");
        }

        if (produkRepository.existsByNamaProduk(namaProduk)) {
            throw new IllegalStateException("Nama produk sudah digunakan");
        }
    }

    private void validateUniquenessForUpdate(Long id, ProdukRequest request) {
        String kodeProduk = request.getKodeProduk().trim();
        String namaProduk = request.getNamaProduk().trim();

        if (produkRepository.existsByKodeProdukAndIdNot(kodeProduk, id)) {
            throw new IllegalStateException("Kode produk sudah digunakan");
        }

        if (produkRepository.existsByNamaProdukAndIdNot(namaProduk, id)) {
            throw new IllegalStateException("Nama produk sudah digunakan");
        }
    }

    private void applyRequest(Produk produk, ProdukRequest request) {
        produk.setKategori(kategoriService.getEntity(request.getKategoriId()));
        produk.setSatuan(satuanService.getEntity(request.getSatuanId()));
        produk.setKodeProduk(request.getKodeProduk().trim());
        produk.setNamaProduk(request.getNamaProduk().trim());
        produk.setHargaSatuan(request.getHargaSatuan());
        produk.setStokTerkini(request.getStokTerkini());
        produk.setStokMinimum(request.getStokMinimum());
        produk.setDeskripsi(trimToNull(request.getDeskripsi()));
    }

    private ProdukResponse toResponse(Produk produk) {
        return new ProdukResponse(
                produk.getId(),
                produk.getKategori().getId(),
                produk.getKategori().getNamaKategori(),
                produk.getSatuan().getId(),
                produk.getSatuan().getNamaSatuan(),
                produk.getSatuan().getSingkatan(),
                produk.getKodeProduk(),
                produk.getNamaProduk(),
                produk.getHargaSatuan(),
                produk.getStokTerkini(),
                produk.getStokMinimum(),
                produk.getDeskripsi(),
                produk.getCreatedAt(),
                produk.getUpdatedAt());
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
