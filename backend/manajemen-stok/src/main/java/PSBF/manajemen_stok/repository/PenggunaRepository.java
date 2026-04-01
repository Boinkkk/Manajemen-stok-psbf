package PSBF.manajemen_stok.repository;

import PSBF.manajemen_stok.model.Pengguna;
import PSBF.manajemen_stok.model.UserStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PenggunaRepository extends JpaRepository<Pengguna, Long> {

    Optional<Pengguna> findByUsername(String username);

    Optional<Pengguna> findByUsernameAndStatus(String username, UserStatus status);

    List<Pengguna> findAllByStatus(UserStatus status);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
