package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.AuditTrailResponse;
import PSBF.manajemen_stok.model.AuditTrail;
import PSBF.manajemen_stok.model.Pengguna;
import PSBF.manajemen_stok.repository.AuditTrailRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditTrailService {

    private final AuditTrailRepository auditTrailRepository;
    private final CurrentUserService currentUserService;

    public AuditTrailService(
            AuditTrailRepository auditTrailRepository,
            CurrentUserService currentUserService) {
        this.auditTrailRepository = auditTrailRepository;
        this.currentUserService = currentUserService;
    }

    @Transactional
    public void record(String aksi, String modul, Object dataLama, Object dataBaru, String ipAddress) {
        Pengguna pengguna = currentUserService.getCurrentUser();

        AuditTrail auditTrail = new AuditTrail();
        auditTrail.setPengguna(pengguna);
        auditTrail.setAksi(normalizeText(aksi));
        auditTrail.setModul(normalizeText(modul));
        auditTrail.setDataLama(toJson(dataLama));
        auditTrail.setDataBaru(toJson(dataBaru));
        auditTrail.setIpAddress(trimToNull(ipAddress));

        auditTrailRepository.save(auditTrail);
    }

    @Transactional(readOnly = true)
    public List<AuditTrailResponse> findAll(String modul, LocalDate dateFrom, LocalDate dateTo, Long penggunaId) {
        LocalDateTime start = dateFrom == null ? null : dateFrom.atStartOfDay();
        LocalDateTime end = dateTo == null ? null : dateTo.atTime(LocalTime.MAX);
        String normalizedModule = trimToNull(modul);

        return auditTrailRepository.findAllByOrderByWaktuAksiDesc().stream()
                .filter(audit -> normalizedModule == null
                        || audit.getModul().toLowerCase(Locale.ROOT).contains(normalizedModule.toLowerCase(Locale.ROOT)))
                .filter(audit -> penggunaId == null || audit.getPengguna().getId().equals(penggunaId))
                .filter(audit -> start == null || !audit.getWaktuAksi().isBefore(start))
                .filter(audit -> end == null || !audit.getWaktuAksi().isAfter(end))
                .map(this::toResponse)
                .toList();
    }

    private AuditTrailResponse toResponse(AuditTrail auditTrail) {
        return new AuditTrailResponse(
                auditTrail.getId(),
                auditTrail.getPengguna().getId(),
                auditTrail.getPengguna().getNamaLengkap(),
                auditTrail.getAksi(),
                auditTrail.getModul(),
                auditTrail.getDataLama(),
                auditTrail.getDataBaru(),
                auditTrail.getIpAddress(),
                auditTrail.getWaktuAksi());
    }

    private String toJson(Object value) {
        if (value == null) {
            return null;
        }
        return String.valueOf(value);
    }

    private String normalizeText(String value) {
        String normalized = trimToNull(value);
        if (normalized == null) {
            throw new IllegalArgumentException("Aksi dan modul audit wajib diisi");
        }
        return normalized;
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
