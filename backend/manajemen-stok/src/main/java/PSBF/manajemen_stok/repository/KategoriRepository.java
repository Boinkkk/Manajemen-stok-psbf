package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.Kategori;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KategoriRepository extends JpaRepository<Kategori, Long> {

    boolean existsByNamaKategori(String namaKategori);

    boolean existsByNamaKategoriAndIdNot(String namaKategori, Long id);
}
