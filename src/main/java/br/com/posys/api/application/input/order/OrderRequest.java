package br.com.posys.api.application.input.order;

import br.com.posys.api.domain.enumeration.OrderStatus;

import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

public class OrderRequest {
    @NotNull
    private Long raffleId;
    @NotNull
    private Long userId;

    private Long paymentFormId;

    @NotNull
    private Integer quantity;

    private String affiliateCode;

    private OffsetDateTime createdAt = OffsetDateTime.now();

    private Boolean active = Boolean.TRUE;

    private OrderStatus status = OrderStatus.CREATED;

    public Long getRaffleId() {
        return raffleId;
    }

    public void setRaffleId(Long raffleId) {
        this.raffleId = raffleId;
    }

    public Long getPaymentFormId() {
        return 1L;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public Boolean getActive() {
        return active;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getAffiliateCode() {
        return affiliateCode;
    }

    public void setAffiliateCode(String affiliateCode) {
        this.affiliateCode = affiliateCode;
    }
}
