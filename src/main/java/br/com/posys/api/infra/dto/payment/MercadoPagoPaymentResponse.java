package br.com.posys.api.infra.dto.payment;

import java.util.ArrayList;
import java.util.List;

public class MercadoPagoPaymentResponse {
    private List<MercadoPagoResponse> results = new ArrayList<>();
    private Paging paging;

    public List<MercadoPagoResponse> getResults() {
        return results;
    }

    public void setResults(List<MercadoPagoResponse> results) {
        this.results = results;
    }

    public Paging getPaging() {
        return paging;
    }

    public void setPaging(Paging paging) {
        this.paging = paging;
    }

    public class Paging {
        private Integer total;
        private Integer limit;
        private Integer offset;

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }
    }
}
