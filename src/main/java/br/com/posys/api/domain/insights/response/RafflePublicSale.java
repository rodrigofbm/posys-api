package br.com.posys.api.domain.insights.response;

import java.util.ArrayList;
import java.util.List;

public class RafflePublicSale {
    private List<CustomerSummary> topCustomers = new ArrayList<>();

    public List<CustomerSummary> getTopCustomers() {
        return topCustomers;
    }

    public void setTopCustomers(List<CustomerSummary> topCustomers) {
        this.topCustomers = topCustomers;
    }
}
