package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.DetailStokKeluar;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DetailStokKeluarRepository extends JpaRepository<DetailStokKeluar, Long> {

    @EntityGraph(attributePaths = {"produk", "batch", "batch.produk"})
    List<DetailStokKeluar> findAllByStokKeluarId(Long stokKeluarId);

    @Query("select coalesce(sum(d.jumlah), 0) from DetailStokKeluar d where d.batch.id = :batchId")
    int sumJumlahByBatchId(@Param("batchId") Long batchId);
}
