package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.DetailOrder;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetailOrderRepository extends JpaRepository<DetailOrder, Long> {

    @EntityGraph(attributePaths = {"produk", "produk.kategori", "produk.satuan"})
    List<DetailOrder> findAllByOrderId(Long orderId);
}
