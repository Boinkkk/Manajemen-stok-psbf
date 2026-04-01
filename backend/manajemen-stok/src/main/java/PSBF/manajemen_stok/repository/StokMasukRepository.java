package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.StokMasuk;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StokMasukRepository extends JpaRepository<StokMasuk, Long> {

    @EntityGraph(attributePaths = {"supplier", "pengguna"})
    List<StokMasuk> findAllByOrderByTanggalMasukDescCreatedAtDesc();

    @EntityGraph(attributePaths = {"supplier", "pengguna"})
    List<StokMasuk> findAllBySupplierIdOrderByTanggalMasukDescCreatedAtDesc(Long supplierId);

    @EntityGraph(attributePaths = {"supplier", "pengguna"})
    Optional<StokMasuk> findWithSupplierAndPenggunaById(Long id);

    boolean existsByNomorTransaksi(String nomorTransaksi);
}
