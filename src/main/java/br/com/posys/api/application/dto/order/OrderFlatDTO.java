package br.com.posys.api.application.dto.order;

import br.com.posys.api.application.dto.store.StoreFlatDTO;
import br.com.posys.api.application.dto.user.UserDTO;
import br.com.posys.api.domain.enumeration.OrderStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

public class OrderFlatDTO {
    private String code;
    private BigDecimal subtotal;
    private BigDecimal deliveryFree;
    private BigDecimal totalValue;
    private OffsetDateTime createdAt;
    private StoreFlatDTO store;
    private UserDTO customer;
    private OrderStatus status;
    private List<OrderItemDTO> items;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public StoreFlatDTO getStore() {
        return store;
    }

    public void setStore(StoreFlatDTO store) {
        this.store = store;
    }

    public UserDTO getCustomer() {
        return customer;
    }

    public void setCustomer(UserDTO customer) {
        this.customer = customer;
    }

    public List<OrderItemDTO> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDTO> items) {
        this.items = items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
