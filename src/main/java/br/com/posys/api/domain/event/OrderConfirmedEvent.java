package br.com.posys.api.domain.event;

import br.com.posys.api.domain.model.Order;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrderConfirmedEvent {
    private Order order;
}
