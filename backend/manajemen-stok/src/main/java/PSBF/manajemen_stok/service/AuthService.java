package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.LoginRequest;
import PSBF.manajemen_stok.dto.LoginResponse;
import PSBF.manajemen_stok.dto.RegisterRequest;
import PSBF.manajemen_stok.dto.RoleResponse;
import PSBF.manajemen_stok.dto.UserProfileResponse;
import PSBF.manajemen_stok.model.Pengguna;
import PSBF.manajemen_stok.model.Role;
import PSBF.manajemen_stok.model.UserStatus;
import PSBF.manajemen_stok.repository.PenggunaRepository;
import PSBF.manajemen_stok.repository.RoleRepository;
import PSBF.manajemen_stok.security.AppUserDetails;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final PenggunaRepository penggunaRepository;
    private final RoleRepository roleRepository;

    public AuthService(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            PasswordEncoder passwordEncoder,
            PenggunaRepository penggunaRepository,
            RoleRepository roleRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.penggunaRepository = penggunaRepository;
        this.roleRepository = roleRepository;
    }

    public LoginResponse login(LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

            AppUserDetails userDetails = (AppUserDetails) authentication.getPrincipal();
            String token = jwtService.generateToken(userDetails);

            UserProfileResponse userProfile = new UserProfileResponse(
                    userDetails.getUserId(),
                    userDetails.getNamaLengkap(),
                    userDetails.getUsername(),
                    userDetails.getEmail(),
                    userDetails.getRoleName(),
                    userDetails.getStatus());

            return new LoginResponse(token, "Bearer", jwtService.getExpirationMs() / 1000, userProfile);
        } catch (BadCredentialsException ex) {
            throw new BadCredentialsException("Username atau password tidak valid");
        } catch (DisabledException ex) {
            throw new DisabledException("Akun pengguna nonaktif");
        }
    }

    @Transactional
    public LoginResponse register(RegisterRequest request) {
        String username = request.getUsername().trim();
        String email = request.getEmail().trim().toLowerCase(Locale.ROOT);
        String roleName = request.getRoleName().trim();

        if (penggunaRepository.existsByUsername(username)) {
            throw new IllegalStateException("Username sudah digunakan");
        }

        if (penggunaRepository.existsByEmail(email)) {
            throw new IllegalStateException("Email sudah digunakan");
        }

        Role role = roleRepository.findByNamaRole(roleName)
                .orElseThrow(() -> new IllegalArgumentException("Role tidak ditemukan"));

        Pengguna pengguna = new Pengguna();
        pengguna.setNamaLengkap(request.getNamaLengkap().trim());
        pengguna.setUsername(username);
        pengguna.setEmail(email);
        pengguna.setPassword(passwordEncoder.encode(request.getPassword()));
        pengguna.setRole(role);
        pengguna.setStatus(UserStatus.aktif);

        penggunaRepository.save(pengguna);

        AppUserDetails userDetails = new AppUserDetails(pengguna);
        String token = jwtService.generateToken(userDetails);

        return new LoginResponse(
                token,
                "Bearer",
                jwtService.getExpirationMs() / 1000,
                new UserProfileResponse(
                        pengguna.getId(),
                        pengguna.getNamaLengkap(),
                        pengguna.getUsername(),
                        pengguna.getEmail(),
                        pengguna.getRole().getNamaRole(),
                        pengguna.getStatus().name()));
    }

    @Transactional(readOnly = true)
    public List<RoleResponse> getAvailableRoles() {
        return roleRepository.findAll().stream()
                .sorted(Comparator.comparing(Role::getNamaRole))
                .map(role -> new RoleResponse(role.getId(), role.getNamaRole(), role.getDeskripsi()))
                .toList();
    }
}
