package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    boolean existsByKodeSupplier(String kodeSupplier);

    boolean existsByKodeSupplierAndIdNot(String kodeSupplier, Long id);
}
