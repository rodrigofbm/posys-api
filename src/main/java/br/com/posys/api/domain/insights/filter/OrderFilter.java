package br.com.posys.api.domain.insights.filter;

import br.com.posys.api.domain.enumeration.OrderStatus;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.OffsetDateTime;

public class OrderFilter {
    private Long customerId;
    private Long raffleId;
    private OrderStatus status;
    private String cellPhone;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private OffsetDateTime createdAtStart;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private OffsetDateTime createdAtEnd;

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getRaffleId() {
        return raffleId;
    }

    public void setRaffleId(Long raffleId) {
        this.raffleId = raffleId;
    }

    public OffsetDateTime getCreatedAtStart() {
        return createdAtStart;
    }

    public void setCreatedAtStart(OffsetDateTime createdAtStart) {
        this.createdAtStart = createdAtStart;
    }

    public OffsetDateTime getCreatedAtEnd() {
        return createdAtEnd;
    }

    public void setCreatedAtEnd(OffsetDateTime createdAtEnd) {
        this.createdAtEnd = createdAtEnd;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public String getCellPhone() {
        return cellPhone;
    }

    public void setCellPhone(String cellPhone) {
        this.cellPhone = cellPhone;
    }
}
