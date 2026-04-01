package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.Role;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByNamaRole(String namaRole);
}
