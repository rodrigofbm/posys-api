package br.com.posys.api.domain.listener;

import br.com.posys.api.domain.event.OrderCreatedEvent;
import br.com.posys.api.domain.model.Order;
import br.com.posys.api.domain.repository.OrderRepository;
import br.com.posys.api.domain.usecase.Payment;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class OrderCreatedListener {
    private final Payment payment;
    private final OrderRepository orderRepository;

    public OrderCreatedListener(Payment payment, OrderRepository orderRepository) {
        this.payment = payment;
        this.orderRepository = orderRepository;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMPLETION)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void onOrderCreated(OrderCreatedEvent event) {
        generatePayment(event.getOrder());
    }

    public void generatePayment(Order order) {

    }
}
