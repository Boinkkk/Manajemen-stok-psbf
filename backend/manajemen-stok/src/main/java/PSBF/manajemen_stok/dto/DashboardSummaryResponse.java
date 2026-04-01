package PSBF.manajemen_stok.dto;

import java.util.List;

public class DashboardSummaryResponse {

    private final long totalProduk;
    private final long totalSupplier;
    private final long totalDistributor;
    private final long totalTransaksiMasuk;
    private final long totalTransaksiKeluar;
    private final long totalOrderPending;
    private final long totalNotifikasiBelumDibaca;
    private final List<StockStatusResponse> lowStockProducts;
    private final List<ExpiringBatchResponse> expiringBatches;

    public DashboardSummaryResponse(
            long totalProduk,
            long totalSupplier,
            long totalDistributor,
            long totalTransaksiMasuk,
            long totalTransaksiKeluar,
            long totalOrderPending,
            long totalNotifikasiBelumDibaca,
            List<StockStatusResponse> lowStockProducts,
            List<ExpiringBatchResponse> expiringBatches) {
        this.totalProduk = totalProduk;
        this.totalSupplier = totalSupplier;
        this.totalDistributor = totalDistributor;
        this.totalTransaksiMasuk = totalTransaksiMasuk;
        this.totalTransaksiKeluar = totalTransaksiKeluar;
        this.totalOrderPending = totalOrderPending;
        this.totalNotifikasiBelumDibaca = totalNotifikasiBelumDibaca;
        this.lowStockProducts = lowStockProducts;
        this.expiringBatches = expiringBatches;
    }

    public long getTotalProduk() { return totalProduk; }
    public long getTotalSupplier() { return totalSupplier; }
    public long getTotalDistributor() { return totalDistributor; }
    public long getTotalTransaksiMasuk() { return totalTransaksiMasuk; }
    public long getTotalTransaksiKeluar() { return totalTransaksiKeluar; }
    public long getTotalOrderPending() { return totalOrderPending; }
    public long getTotalNotifikasiBelumDibaca() { return totalNotifikasiBelumDibaca; }
    public List<StockStatusResponse> getLowStockProducts() { return lowStockProducts; }
    public List<ExpiringBatchResponse> getExpiringBatches() { return expiringBatches; }
}
