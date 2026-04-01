package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.ExpiringBatchResponse;
import PSBF.manajemen_stok.dto.StockStatusResponse;
import PSBF.manajemen_stok.model.Batch;
import PSBF.manajemen_stok.model.NotificationStatus;
import PSBF.manajemen_stok.model.NotificationType;
import PSBF.manajemen_stok.model.Notifikasi;
import PSBF.manajemen_stok.model.Pengguna;
import PSBF.manajemen_stok.model.Produk;
import PSBF.manajemen_stok.model.UserStatus;
import PSBF.manajemen_stok.repository.BatchRepository;
import PSBF.manajemen_stok.repository.NotifikasiRepository;
import PSBF.manajemen_stok.repository.PenggunaRepository;
import PSBF.manajemen_stok.repository.ProdukRepository;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MonitoringService {

    private final ProdukRepository produkRepository;
    private final BatchRepository batchRepository;
    private final PenggunaRepository penggunaRepository;
    private final NotifikasiRepository notifikasiRepository;

    public MonitoringService(
            ProdukRepository produkRepository,
            BatchRepository batchRepository,
            PenggunaRepository penggunaRepository,
            NotifikasiRepository notifikasiRepository) {
        this.produkRepository = produkRepository;
        this.batchRepository = batchRepository;
        this.penggunaRepository = penggunaRepository;
        this.notifikasiRepository = notifikasiRepository;
    }

    @Transactional(readOnly = true)
    public List<StockStatusResponse> getStockStatus(Boolean onlyLowOrEmpty, Boolean onlyOutOfStock) {
        return produkRepository.findAll().stream()
                .map(this::toStockStatusResponse)
                .filter(item -> onlyLowOrEmpty == null || !onlyLowOrEmpty || !"aman".equals(item.getStatus()))
                .filter(item -> onlyOutOfStock == null || !onlyOutOfStock || "stok_habis".equals(item.getStatus()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ExpiringBatchResponse> getExpiringBatches(int daysThreshold) {
        LocalDate today = LocalDate.now();
        LocalDate maxDate = today.plusDays(Math.max(daysThreshold, 0));

        return batchRepository.findAllByOrderByTanggalExpiredAsc().stream()
                .filter(batch -> !batch.getTanggalExpired().isAfter(maxDate))
                .map(batch -> toExpiringBatchResponse(batch, today))
                .toList();
    }

    @Transactional
    public int generateNotifications(int expiringDaysThreshold) {
        List<Notifikasi> toCreate = new ArrayList<>();
        List<Pengguna> activeUsers = penggunaRepository.findAllByStatus(UserStatus.aktif);
        List<Produk> products = produkRepository.findAll();
        List<ExpiringBatchResponse> expiringBatches = getExpiringBatches(expiringDaysThreshold);

        for (Pengguna user : activeUsers) {
            for (Produk produk : products) {
                if (produk.getStokTerkini() == null) {
                    continue;
                }

                if (produk.getStokTerkini() <= 0) {
                    appendNotificationIfNeeded(
                            toCreate,
                            user,
                            produk,
                            NotificationType.stok_habis,
                            "Stok produk \"" + produk.getNamaProduk() + "\" telah habis");
                } else if (produk.getStokTerkini() <= produk.getStokMinimum()) {
                    appendNotificationIfNeeded(
                            toCreate,
                            user,
                            produk,
                            NotificationType.stok_minimum,
                            "Stok produk \"" + produk.getNamaProduk()
                                    + "\" mendekati batas minimum (" + produk.getStokTerkini() + ")");
                }
            }

            for (ExpiringBatchResponse batch : expiringBatches) {
                Produk produk = products.stream()
                        .filter(item -> item.getId().equals(batch.getProdukId()))
                        .findFirst()
                        .orElse(null);

                if (produk == null) {
                    continue;
                }

                appendNotificationIfNeeded(
                        toCreate,
                        user,
                        produk,
                        NotificationType.kedaluwarsa,
                        "Batch " + batch.getNomorBatch() + " produk \"" + batch.getNamaProduk()
                                + "\" mendekati kedaluwarsa (" + batch.getTanggalExpired() + ")");
            }
        }

        if (!toCreate.isEmpty()) {
            notifikasiRepository.saveAll(toCreate);
        }

        return toCreate.size();
    }

    private void appendNotificationIfNeeded(
            List<Notifikasi> collector,
            Pengguna pengguna,
            Produk produk,
            NotificationType type,
            String message) {
        boolean existsUnread = notifikasiRepository.existsByPenggunaIdAndProdukIdAndJenisAndStatus(
                pengguna.getId(),
                produk.getId(),
                type,
                NotificationStatus.belum_dibaca);

        if (existsUnread) {
            return;
        }

        Notifikasi notification = new Notifikasi();
        notification.setPengguna(pengguna);
        notification.setProduk(produk);
        notification.setJenis(type);
        notification.setPesan(message);
        notification.setStatus(NotificationStatus.belum_dibaca);
        collector.add(notification);
    }

    private StockStatusResponse toStockStatusResponse(Produk produk) {
        String status;
        if (produk.getStokTerkini() == null || produk.getStokTerkini() <= 0) {
            status = "stok_habis";
        } else if (produk.getStokTerkini() <= produk.getStokMinimum()) {
            status = "stok_minimum";
        } else {
            status = "aman";
        }

        return new StockStatusResponse(
                produk.getId(),
                produk.getKodeProduk(),
                produk.getNamaProduk(),
                produk.getKategori().getNamaKategori(),
                produk.getStokTerkini(),
                produk.getStokMinimum(),
                status);
    }

    private ExpiringBatchResponse toExpiringBatchResponse(Batch batch, LocalDate today) {
        long daysLeft = ChronoUnit.DAYS.between(today, batch.getTanggalExpired());
        return new ExpiringBatchResponse(
                batch.getId(),
                batch.getNomorBatch(),
                batch.getTanggalExpired(),
                batch.getProduk().getId(),
                batch.getProduk().getKodeProduk(),
                batch.getProduk().getNamaProduk(),
                daysLeft);
    }
}
