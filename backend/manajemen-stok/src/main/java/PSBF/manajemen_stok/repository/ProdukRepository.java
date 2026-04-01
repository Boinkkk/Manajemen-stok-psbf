package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.Produk;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdukRepository extends JpaRepository<Produk, Long> {

    @Override
    @EntityGraph(attributePaths = {"kategori", "satuan"})
    List<Produk> findAll();

    @EntityGraph(attributePaths = {"kategori", "satuan"})
    Optional<Produk> findWithKategoriAndSatuanById(Long id);

    boolean existsByKodeProduk(String kodeProduk);

    boolean existsByKodeProdukAndIdNot(String kodeProduk, Long id);

    boolean existsByNamaProduk(String namaProduk);

    boolean existsByNamaProdukAndIdNot(String namaProduk, Long id);

    List<Produk> findAllByKategoriId(Long kategoriId);
}
