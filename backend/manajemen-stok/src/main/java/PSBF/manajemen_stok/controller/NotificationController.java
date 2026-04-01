package PSBF.manajemen_stok.controller;

import PSBF.manajemen_stok.dto.NotificationResponse;
import PSBF.manajemen_stok.service.NotificationService;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/mine")
    public ResponseEntity<List<NotificationResponse>> getMyNotifications(
            @RequestParam(defaultValue = "false") boolean refresh,
            @RequestParam(defaultValue = "30") int days) {
        return ResponseEntity.ok(notificationService.findMine(refresh, days));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRATOR','MANAJER')")
    public ResponseEntity<List<NotificationResponse>> getAllNotifications(
            @RequestParam(defaultValue = "false") boolean refresh,
            @RequestParam(defaultValue = "30") int days) {
        return ResponseEntity.ok(notificationService.findAll(refresh, days));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markRead(
            @PathVariable Long id,
            HttpServletRequest httpServletRequest) {
        return ResponseEntity.ok(notificationService.markAsRead(id, httpServletRequest.getRemoteAddr()));
    }
}
