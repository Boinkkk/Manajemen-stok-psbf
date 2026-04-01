package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.SatuanRequest;
import PSBF.manajemen_stok.dto.SatuanResponse;
import PSBF.manajemen_stok.model.Satuan;
import PSBF.manajemen_stok.repository.SatuanRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SatuanService {

    private final SatuanRepository satuanRepository;

    public SatuanService(SatuanRepository satuanRepository) {
        this.satuanRepository = satuanRepository;
    }

    @Transactional(readOnly = true)
    public List<SatuanResponse> findAll() {
        return satuanRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SatuanResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public SatuanResponse create(SatuanRequest request) {
        String namaSatuan = request.getNamaSatuan().trim();
        if (satuanRepository.existsByNamaSatuan(namaSatuan)) {
            throw new IllegalStateException("Nama satuan sudah digunakan");
        }

        Satuan satuan = new Satuan();
        satuan.setNamaSatuan(namaSatuan);
        satuan.setSingkatan(request.getSingkatan().trim());
        return toResponse(satuanRepository.save(satuan));
    }

    @Transactional
    public SatuanResponse update(Long id, SatuanRequest request) {
        Satuan satuan = getEntity(id);
        String namaSatuan = request.getNamaSatuan().trim();

        if (satuanRepository.existsByNamaSatuanAndIdNot(namaSatuan, id)) {
            throw new IllegalStateException("Nama satuan sudah digunakan");
        }

        satuan.setNamaSatuan(namaSatuan);
        satuan.setSingkatan(request.getSingkatan().trim());
        return toResponse(satuanRepository.save(satuan));
    }

    @Transactional
    public void delete(Long id) {
        satuanRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public Satuan getEntity(Long id) {
        return satuanRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Satuan tidak ditemukan"));
    }

    private SatuanResponse toResponse(Satuan satuan) {
        return new SatuanResponse(
                satuan.getId(),
                satuan.getNamaSatuan(),
                satuan.getSingkatan(),
                satuan.getCreatedAt(),
                satuan.getUpdatedAt());
    }
}
