package br.com.posys.api.domain.enumeration;

import java.util.Arrays;
import java.util.List;

public enum OrderStatus {
    CREATED("Criado"),
    CONFIRMED("Confirmado", CREATED),
    DELIVERY("Saiu", CONFIRMED),
    DELIVERED("Entregue", DELIVERY),
    CANCELED("Cancelado", CREATED);

    private String description;
    private List<OrderStatus> previousStatusAllowed;

    OrderStatus(String description, OrderStatus... previousStatusAllowed) {
        this.description = description;
        this.previousStatusAllowed = Arrays.asList(previousStatusAllowed);
    }

    public String getDescription() {
        return description;
    }

    public boolean canChangeToNewStatus(OrderStatus newStatus) {
        return newStatus.previousStatusAllowed.contains(this);
    }
}
