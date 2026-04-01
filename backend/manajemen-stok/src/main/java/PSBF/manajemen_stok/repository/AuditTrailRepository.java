package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.AuditTrail;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditTrailRepository extends JpaRepository<AuditTrail, Long> {

    @EntityGraph(attributePaths = {"pengguna"})
    List<AuditTrail> findAllByOrderByWaktuAksiDesc();
}
