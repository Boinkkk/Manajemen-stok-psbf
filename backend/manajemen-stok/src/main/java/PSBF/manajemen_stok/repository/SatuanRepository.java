package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.Satuan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SatuanRepository extends JpaRepository<Satuan, Long> {

    boolean existsByNamaSatuan(String namaSatuan);

    boolean existsByNamaSatuanAndIdNot(String namaSatuan, Long id);
}
