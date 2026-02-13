package br.com.posys.api.application.dto.order;


import br.com.posys.api.application.dto.address.AddressDTO;
import br.com.posys.api.application.dto.paymentform.PaymentFormDTO;
import br.com.posys.api.application.dto.store.StoreDTO;
import br.com.posys.api.application.dto.user.UserDTO;
import br.com.posys.api.domain.enumeration.OrderStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class OrderDTO {
    private String code;
    private Boolean active;
    private BigDecimal subtotal;
    private BigDecimal deliveryFree;
    private BigDecimal totalValue;
    private OffsetDateTime createdAt;
    private OffsetDateTime confirmedAt;
    private OffsetDateTime deliveryAt;
    private OffsetDateTime deliveredAt;
    private OffsetDateTime canceledAt;
    private StoreDTO store;
    private UserDTO customer;
    private AddressDTO deliveryAddress;
    private OrderStatus status;
    private PaymentFormDTO paymentForm;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getDeliveryFree() {
        return deliveryFree;
    }

    public void setDeliveryFree(BigDecimal deliveryFree) {
        this.deliveryFree = deliveryFree;
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }

    public OffsetDateTime getConfirmedAt() {
        return confirmedAt;
    }

    public void setConfirmedAt(OffsetDateTime confirmedAt) {
        this.confirmedAt = confirmedAt;
    }

    public OffsetDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(OffsetDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public OffsetDateTime getCanceledAt() {
        return canceledAt;
    }

    public void setCanceledAt(OffsetDateTime canceledAt) {
        this.canceledAt = canceledAt;
    }

    public StoreDTO getStore() {
        return store;
    }

    public void setStore(StoreDTO store) {
        this.store = store;
    }

    public UserDTO getCustomer() {
        return customer;
    }

    public void setCustomer(UserDTO customer) {
        this.customer = customer;
    }

    public AddressDTO getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(AddressDTO deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public PaymentFormDTO getPaymentForm() {
        return paymentForm;
    }

    public void setPaymentForm(PaymentFormDTO paymentForm) {
        this.paymentForm = paymentForm;
    }

    public OffsetDateTime getDeliveryAt() {
        return deliveryAt;
    }

    public void setDeliveryAt(OffsetDateTime deliveryAt) {
        this.deliveryAt = deliveryAt;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
