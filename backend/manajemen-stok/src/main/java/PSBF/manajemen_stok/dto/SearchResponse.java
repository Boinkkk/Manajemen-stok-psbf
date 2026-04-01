package PSBF.manajemen_stok.dto;

import java.util.List;

public class SearchResponse {

    private final List<ProdukResponse> products;
    private final List<StokMasukResponse> incomingStocks;
    private final List<OrderDistribusiResponse> distributionOrders;
    private final List<StokKeluarResponse> outgoingStocks;

    public SearchResponse(
            List<ProdukResponse> products,
            List<StokMasukResponse> incomingStocks,
            List<OrderDistribusiResponse> distributionOrders,
            List<StokKeluarResponse> outgoingStocks) {
        this.products = products;
        this.incomingStocks = incomingStocks;
        this.distributionOrders = distributionOrders;
        this.outgoingStocks = outgoingStocks;
    }

    public List<ProdukResponse> getProducts() { return products; }
    public List<StokMasukResponse> getIncomingStocks() { return incomingStocks; }
    public List<OrderDistribusiResponse> getDistributionOrders() { return distributionOrders; }
    public List<StokKeluarResponse> getOutgoingStocks() { return outgoingStocks; }
}
