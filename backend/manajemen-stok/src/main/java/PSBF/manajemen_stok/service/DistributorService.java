package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.DistributorDistributionResponse;
import PSBF.manajemen_stok.dto.DistributorRequest;
import PSBF.manajemen_stok.dto.DistributorResponse;
import PSBF.manajemen_stok.model.Distributor;
import PSBF.manajemen_stok.repository.DistributorRepository;
import PSBF.manajemen_stok.repository.StokKeluarRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DistributorService {

    private final DistributorRepository distributorRepository;
    private final StokKeluarRepository stokKeluarRepository;

    public DistributorService(
            DistributorRepository distributorRepository,
            StokKeluarRepository stokKeluarRepository) {
        this.distributorRepository = distributorRepository;
        this.stokKeluarRepository = stokKeluarRepository;
    }

    @Transactional(readOnly = true)
    public List<DistributorResponse> findAll() {
        return distributorRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public DistributorResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public DistributorResponse create(DistributorRequest request) {
        String kodeDistributor = request.getKodeDistributor().trim();
        if (distributorRepository.existsByKodeDistributor(kodeDistributor)) {
            throw new IllegalStateException("Kode distributor sudah digunakan");
        }

        Distributor distributor = new Distributor();
        applyRequest(distributor, request);
        return toResponse(distributorRepository.save(distributor));
    }

    @Transactional
    public DistributorResponse update(Long id, DistributorRequest request) {
        Distributor distributor = getEntity(id);
        String kodeDistributor = request.getKodeDistributor().trim();

        if (distributorRepository.existsByKodeDistributorAndIdNot(kodeDistributor, id)) {
            throw new IllegalStateException("Kode distributor sudah digunakan");
        }

        applyRequest(distributor, request);
        return toResponse(distributorRepository.save(distributor));
    }

    @Transactional
    public void delete(Long id) {
        distributorRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public List<DistributorDistributionResponse> getDistributionHistory(Long distributorId) {
        getEntity(distributorId);
        return stokKeluarRepository.findAllByDistributorIdOrderByTanggalKeluarDescCreatedAtDesc(distributorId)
                .stream()
                .map(stokKeluar -> new DistributorDistributionResponse(
                        stokKeluar.getId(),
                        stokKeluar.getNomorTransaksi(),
                        stokKeluar.getTanggalKeluar(),
                        stokKeluar.getCatatan(),
                        stokKeluar.getIdOrder(),
                        stokKeluar.getPengguna().getId(),
                        stokKeluar.getPengguna().getNamaLengkap(),
                        stokKeluar.getCreatedAt()))
                .toList();
    }

    @Transactional(readOnly = true)
    public Distributor getEntity(Long id) {
        return distributorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Distributor tidak ditemukan"));
    }

    private void applyRequest(Distributor distributor, DistributorRequest request) {
        distributor.setKodeDistributor(request.getKodeDistributor().trim());
        distributor.setNamaDistributor(request.getNamaDistributor().trim());
        distributor.setAlamat(trimToNull(request.getAlamat()));
        distributor.setTelepon(trimToNull(request.getTelepon()));
        distributor.setEmail(trimToNull(request.getEmail()));
        distributor.setKontakPerson(trimToNull(request.getKontakPerson()));
    }

    private DistributorResponse toResponse(Distributor distributor) {
        return new DistributorResponse(
                distributor.getId(),
                distributor.getKodeDistributor(),
                distributor.getNamaDistributor(),
                distributor.getAlamat(),
                distributor.getTelepon(),
                distributor.getEmail(),
                distributor.getKontakPerson(),
                distributor.getCreatedAt(),
                distributor.getUpdatedAt());
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
