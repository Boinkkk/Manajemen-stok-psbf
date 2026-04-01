package PSBF.manajemen_stok.security;

import PSBF.manajemen_stok.model.Pengguna;
import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class AppUserDetails implements UserDetails {

    private final Pengguna pengguna;

    public AppUserDetails(Pengguna pengguna) {
        this.pengguna = pengguna;
    }

    public Long getUserId() {
        return pengguna.getId();
    }

    public String getNamaLengkap() {
        return pengguna.getNamaLengkap();
    }

    public String getEmail() {
        return pengguna.getEmail();
    }

    public String getRoleName() {
        return pengguna.getRole().getNamaRole();
    }

    public String getStatus() {
        return pengguna.getStatus().name();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + pengguna.getRole().getNamaRole().toUpperCase().replace(" ", "_")));
    }

    @Override
    public String getPassword() {
        return pengguna.getPassword();
    }

    @Override
    public String getUsername() {
        return pengguna.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return "aktif".equalsIgnoreCase(pengguna.getStatus().name());
    }
}
