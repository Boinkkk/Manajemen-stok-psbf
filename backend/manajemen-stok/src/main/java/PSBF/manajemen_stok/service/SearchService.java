package PSBF.manajemen_stok.service;

import PSBF.manajemen_stok.dto.OrderDistribusiResponse;
import PSBF.manajemen_stok.dto.ProdukResponse;
import PSBF.manajemen_stok.dto.SearchResponse;
import PSBF.manajemen_stok.dto.StokKeluarResponse;
import PSBF.manajemen_stok.dto.StokMasukResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SearchService {

    private final ProdukService produkService;
    private final StokMasukService stokMasukService;
    private final OrderDistribusiService orderDistribusiService;
    private final StokKeluarService stokKeluarService;

    public SearchService(
            ProdukService produkService,
            StokMasukService stokMasukService,
            OrderDistribusiService orderDistribusiService,
            StokKeluarService stokKeluarService) {
        this.produkService = produkService;
        this.stokMasukService = stokMasukService;
        this.orderDistribusiService = orderDistribusiService;
        this.stokKeluarService = stokKeluarService;
    }

    @Transactional(readOnly = true)
    public SearchResponse search(
            String keyword,
            LocalDate dateFrom,
            LocalDate dateTo,
            Long kategoriId,
            Long supplierId,
            Long distributorId) {
        String normalizedKeyword = normalizeKeyword(keyword);
        Predicate<String> containsKeyword = value -> contains(value, normalizedKeyword);

        List<ProdukResponse> allProducts = produkService.findAll();
        Map<Long, Long> categoryByProduct = allProducts.stream()
                .collect(Collectors.toMap(ProdukResponse::getId, ProdukResponse::getKategoriId));

        List<ProdukResponse> products = allProducts.stream()
                .filter(item -> kategoriId == null || item.getKategoriId().equals(kategoriId))
                .filter(item -> normalizedKeyword == null
                        || containsKeyword.test(item.getKodeProduk())
                        || containsKeyword.test(item.getNamaProduk())
                        || containsKeyword.test(item.getNamaKategori()))
                .toList();

        List<StokMasukResponse> incomingStocks = stokMasukService.findAll().stream()
                .filter(item -> supplierId == null || item.getSupplierId().equals(supplierId))
                .filter(item -> dateFrom == null || !item.getTanggalMasuk().isBefore(dateFrom))
                .filter(item -> dateTo == null || !item.getTanggalMasuk().isAfter(dateTo))
                .filter(item -> kategoriId == null || item.getDetails().stream()
                        .anyMatch(detail -> kategoriId.equals(categoryByProduct.get(detail.getProdukId()))))
                .filter(item -> normalizedKeyword == null
                        || containsKeyword.test(item.getNomorTransaksi())
                        || containsKeyword.test(item.getNamaSupplier())
                        || item.getDetails().stream().anyMatch(detail ->
                                containsKeyword.test(detail.getKodeProduk()) || containsKeyword.test(detail.getNamaProduk())))
                .toList();

        List<OrderDistribusiResponse> distributionOrders = orderDistribusiService.findAll().stream()
                .filter(item -> distributorId == null || item.getDistributorId().equals(distributorId))
                .filter(item -> dateFrom == null || !item.getTanggalOrder().isBefore(dateFrom))
                .filter(item -> dateTo == null || !item.getTanggalOrder().isAfter(dateTo))
                .filter(item -> kategoriId == null || item.getDetails().stream()
                        .anyMatch(detail -> kategoriId.equals(categoryByProduct.get(detail.getProdukId()))))
                .filter(item -> normalizedKeyword == null
                        || containsKeyword.test(item.getNomorOrder())
                        || containsKeyword.test(item.getNamaDistributor())
                        || containsKeyword.test(item.getStatus())
                        || item.getDetails().stream().anyMatch(detail ->
                                containsKeyword.test(detail.getKodeProduk()) || containsKeyword.test(detail.getNamaProduk())))
                .toList();

        List<StokKeluarResponse> outgoingStocks = stokKeluarService.findAll().stream()
                .filter(item -> distributorId == null || item.getDistributorId().equals(distributorId))
                .filter(item -> dateFrom == null || !item.getTanggalKeluar().isBefore(dateFrom))
                .filter(item -> dateTo == null || !item.getTanggalKeluar().isAfter(dateTo))
                .filter(item -> kategoriId == null || item.getDetails().stream()
                        .anyMatch(detail -> kategoriId.equals(categoryByProduct.get(detail.getProdukId()))))
                .filter(item -> normalizedKeyword == null
                        || containsKeyword.test(item.getNomorTransaksi())
                        || containsKeyword.test(item.getNamaDistributor())
                        || item.getDetails().stream().anyMatch(detail ->
                                containsKeyword.test(detail.getKodeProduk()) || containsKeyword.test(detail.getNamaProduk())))
                .toList();

        return new SearchResponse(products, incomingStocks, distributionOrders, outgoingStocks);
    }

    private String normalizeKeyword(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim().toLowerCase(Locale.ROOT);
    }

    private boolean contains(String source, String keyword) {
        if (keyword == null) {
            return true;
        }
        if (source == null) {
            return false;
        }
        return source.toLowerCase(Locale.ROOT).contains(keyword);
    }
}
