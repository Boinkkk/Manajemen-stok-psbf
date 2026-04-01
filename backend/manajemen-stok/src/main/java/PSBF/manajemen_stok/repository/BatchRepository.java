package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.Batch;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BatchRepository extends JpaRepository<Batch, Long> {

    @EntityGraph(attributePaths = {"produk", "produk.kategori", "produk.satuan"})
    List<Batch> findAllByOrderByTanggalExpiredAsc();

    @EntityGraph(attributePaths = {"produk", "produk.kategori", "produk.satuan"})
    Optional<Batch> findWithProdukById(Long id);

    @EntityGraph(attributePaths = {"produk", "produk.kategori", "produk.satuan"})
    List<Batch> findAllByProdukIdOrderByTanggalExpiredAsc(Long produkId);

    boolean existsByProdukIdAndNomorBatch(Long produkId, String nomorBatch);

    boolean existsByProdukIdAndNomorBatchAndIdNot(Long produkId, String nomorBatch, Long id);
}
