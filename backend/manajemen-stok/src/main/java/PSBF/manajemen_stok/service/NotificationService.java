package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.NotificationResponse;
import PSBF.manajemen_stok.model.NotificationStatus;
import PSBF.manajemen_stok.model.Notifikasi;
import PSBF.manajemen_stok.model.Pengguna;
import PSBF.manajemen_stok.repository.NotifikasiRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationService {

    private final NotifikasiRepository notifikasiRepository;
    private final CurrentUserService currentUserService;
    private final MonitoringService monitoringService;
    private final AuditTrailService auditTrailService;

    public NotificationService(
            NotifikasiRepository notifikasiRepository,
            CurrentUserService currentUserService,
            MonitoringService monitoringService,
            AuditTrailService auditTrailService) {
        this.notifikasiRepository = notifikasiRepository;
        this.currentUserService = currentUserService;
        this.monitoringService = monitoringService;
        this.auditTrailService = auditTrailService;
    }

    @Transactional(readOnly = true)
    public List<NotificationResponse> findMine(boolean refresh, int expiringDaysThreshold) {
        if (refresh) {
            monitoringService.generateNotifications(expiringDaysThreshold);
        }

        Pengguna currentUser = currentUserService.getCurrentUser();
        return notifikasiRepository.findAllByPenggunaIdOrderByCreatedAtDesc(currentUser.getId()).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<NotificationResponse> findAll(boolean refresh, int expiringDaysThreshold) {
        if (refresh) {
            monitoringService.generateNotifications(expiringDaysThreshold);
        }

        return notifikasiRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public NotificationResponse markAsRead(Long id, String ipAddress) {
        Notifikasi notification = notifikasiRepository.findWithProdukAndPenggunaById(id)
                .orElseThrow(() -> new IllegalArgumentException("Notifikasi tidak ditemukan"));

        Pengguna currentUser = currentUserService.getCurrentUser();
        String role = currentUser.getRole().getNamaRole();
        boolean allowed = notification.getPengguna().getId().equals(currentUser.getId())
                || "Administrator".equals(role)
                || "Manajer".equals(role);

        if (!allowed) {
            throw new IllegalStateException("Tidak memiliki akses untuk mengubah notifikasi ini");
        }

        notification.setStatus(NotificationStatus.dibaca);
        Notifikasi saved = notifikasiRepository.save(notification);

        NotificationResponse response = toResponse(saved);
        auditTrailService.record("READ", "NOTIFIKASI", null, response, ipAddress);
        return response;
    }

    private NotificationResponse toResponse(Notifikasi notification) {
        return new NotificationResponse(
                notification.getId(),
                notification.getProduk().getId(),
                notification.getProduk().getKodeProduk(),
                notification.getProduk().getNamaProduk(),
                notification.getJenis().name(),
                notification.getPesan(),
                notification.getStatus().name(),
                notification.getCreatedAt());
    }
}
