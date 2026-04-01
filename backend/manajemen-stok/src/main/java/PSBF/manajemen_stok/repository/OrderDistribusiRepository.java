package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.OrderDistribusi;
import PSBF.manajemen_stok.model.OrderStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderDistribusiRepository extends JpaRepository<OrderDistribusi, Long> {

    @EntityGraph(attributePaths = {"distributor", "pengguna"})
    List<OrderDistribusi> findAllByOrderByTanggalOrderDescCreatedAtDesc();

    @EntityGraph(attributePaths = {"distributor", "pengguna"})
    Optional<OrderDistribusi> findWithDistributorAndPenggunaById(Long id);

    boolean existsByNomorOrder(String nomorOrder);

    long countByStatus(OrderStatus status);

    List<OrderDistribusi> findAllByDistributorIdOrderByTanggalOrderDescCreatedAtDesc(Long distributorId);
}
