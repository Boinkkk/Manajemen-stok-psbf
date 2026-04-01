package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.Distributor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistributorRepository extends JpaRepository<Distributor, Long> {

    boolean existsByKodeDistributor(String kodeDistributor);

    boolean existsByKodeDistributorAndIdNot(String kodeDistributor, Long id);
}
