package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.NotificationStatus;
import PSBF.manajemen_stok.model.NotificationType;
import PSBF.manajemen_stok.model.Notifikasi;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotifikasiRepository extends JpaRepository<Notifikasi, Long> {

    @EntityGraph(attributePaths = {"produk", "pengguna"})
    List<Notifikasi> findAllByPenggunaIdOrderByCreatedAtDesc(Long penggunaId);

    @EntityGraph(attributePaths = {"produk", "pengguna"})
    List<Notifikasi> findAllByOrderByCreatedAtDesc();

    @EntityGraph(attributePaths = {"produk", "pengguna"})
    List<Notifikasi> findAllByStatusOrderByCreatedAtDesc(NotificationStatus status);

    long countByPenggunaIdAndStatus(Long penggunaId, NotificationStatus status);

    boolean existsByPenggunaIdAndProdukIdAndJenisAndStatus(
            Long penggunaId,
            Long produkId,
            NotificationType jenis,
            NotificationStatus status);

    @EntityGraph(attributePaths = {"produk", "pengguna"})
    Optional<Notifikasi> findWithProdukAndPenggunaById(Long id);
}
