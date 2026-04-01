package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.StokKeluar;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StokKeluarRepository extends JpaRepository<StokKeluar, Long> {

    @EntityGraph(attributePaths = {"distributor", "pengguna"})
    List<StokKeluar> findAllByOrderByTanggalKeluarDescCreatedAtDesc();

    @EntityGraph(attributePaths = {"distributor", "pengguna"})
    List<StokKeluar> findAllByDistributorIdOrderByTanggalKeluarDescCreatedAtDesc(Long distributorId);

    @EntityGraph(attributePaths = {"distributor", "pengguna"})
    Optional<StokKeluar> findWithDistributorAndPenggunaById(Long id);

    boolean existsByNomorTransaksi(String nomorTransaksi);

    boolean existsByIdOrder(Long idOrder);
}
