package br.com.posys.api.domain.insights.response;

import java.math.BigDecimal;
import java.util.Date;

public class DailySale {
    private Date date;
    private Long totalSales;
    private BigDecimal totalBilled;

    public DailySale(Date date, Long totalSales, BigDecimal totalBilled) {
        this.date = date;
        this.totalSales = totalSales;
        this.totalBilled = totalBilled;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Long getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(Long totalSales) {
        this.totalSales = totalSales;
    }

    public BigDecimal getTotalBilled() {
        return totalBilled;
    }

    public void setTotalBilled(BigDecimal totalBilled) {
        this.totalBilled = totalBilled;
    }
}
