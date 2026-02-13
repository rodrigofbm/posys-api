package br.com.posys.api.application.dto.order;

import br.com.posys.api.domain.enumeration.OrderStatus;

public class OrderCountByStatus {
    private OrderStatus status;
    private int quantity;
    private int quantitySold;

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public void setQuantitySold(int quantitySold) {
        this.quantitySold = quantitySold;
    }
}
