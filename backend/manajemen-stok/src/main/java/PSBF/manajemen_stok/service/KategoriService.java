package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.KategoriRequest;
import PSBF.manajemen_stok.dto.KategoriResponse;
import PSBF.manajemen_stok.model.Kategori;
import PSBF.manajemen_stok.repository.KategoriRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class KategoriService {

    private final KategoriRepository kategoriRepository;

    public KategoriService(KategoriRepository kategoriRepository) {
        this.kategoriRepository = kategoriRepository;
    }

    @Transactional(readOnly = true)
    public List<KategoriResponse> findAll() {
        return kategoriRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public KategoriResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public KategoriResponse create(KategoriRequest request) {
        String namaKategori = request.getNamaKategori().trim();
        if (kategoriRepository.existsByNamaKategori(namaKategori)) {
            throw new IllegalStateException("Nama kategori sudah digunakan");
        }

        Kategori kategori = new Kategori();
        kategori.setNamaKategori(namaKategori);
        kategori.setDeskripsi(trimToNull(request.getDeskripsi()));
        return toResponse(kategoriRepository.save(kategori));
    }

    @Transactional
    public KategoriResponse update(Long id, KategoriRequest request) {
        Kategori kategori = getEntity(id);
        String namaKategori = request.getNamaKategori().trim();

        if (kategoriRepository.existsByNamaKategoriAndIdNot(namaKategori, id)) {
            throw new IllegalStateException("Nama kategori sudah digunakan");
        }

        kategori.setNamaKategori(namaKategori);
        kategori.setDeskripsi(trimToNull(request.getDeskripsi()));
        return toResponse(kategoriRepository.save(kategori));
    }

    @Transactional
    public void delete(Long id) {
        kategoriRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public Kategori getEntity(Long id) {
        return kategoriRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Kategori tidak ditemukan"));
    }

    private KategoriResponse toResponse(Kategori kategori) {
        return new KategoriResponse(
                kategori.getId(),
                kategori.getNamaKategori(),
                kategori.getDeskripsi(),
                kategori.getCreatedAt(),
                kategori.getUpdatedAt());
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
