package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.DetailStokMasuk;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DetailStokMasukRepository extends JpaRepository<DetailStokMasuk, Long> {

    @EntityGraph(attributePaths = {"produk", "batch", "batch.produk"})
    List<DetailStokMasuk> findAllByStokMasukId(Long stokMasukId);

    @Query("select coalesce(sum(d.jumlah), 0) from DetailStokMasuk d where d.batch.id = :batchId")
    int sumJumlahByBatchId(@Param("batchId") Long batchId);
}
