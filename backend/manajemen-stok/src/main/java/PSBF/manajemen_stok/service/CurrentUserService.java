package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.model.Pengguna;
import PSBF.manajemen_stok.repository.PenggunaRepository;
import PSBF.manajemen_stok.security.AppUserDetails;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CurrentUserService {

    private final PenggunaRepository penggunaRepository;

    public CurrentUserService(PenggunaRepository penggunaRepository) {
        this.penggunaRepository = penggunaRepository;
    }

    @Transactional(readOnly = true)
    public Pengguna getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication instanceof AnonymousAuthenticationToken) {
            throw new IllegalStateException("Pengguna belum terautentikasi");
        }

        if (!(authentication.getPrincipal() instanceof AppUserDetails userDetails)) {
            throw new IllegalStateException("Informasi pengguna tidak valid");
        }

        return penggunaRepository.findById(userDetails.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("Pengguna tidak ditemukan"));
    }
}
