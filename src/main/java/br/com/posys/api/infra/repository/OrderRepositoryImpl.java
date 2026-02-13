package br.com.posys.api.infra.repository;

import br.com.posys.api.domain.dto.PayerDTO;
import br.com.posys.api.domain.dto.PixPaymentDTO;
import br.com.posys.api.domain.dto.PixPaymentResponseDTO;
import br.com.posys.api.domain.model.Order;
import br.com.posys.api.domain.repository.OrderRepositoryQueries;

import br.com.posys.api.domain.usecase.Payment;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Repository
public class OrderRepositoryImpl implements OrderRepositoryQueries {
    @PersistenceContext
    private EntityManager manager;
    private final Payment payment;

    public OrderRepositoryImpl(Payment payment) {
        this.payment = payment;
    }

    @Transactional
    @Override
    public PixPaymentResponseDTO create(Order order) {
        order.setCode(UUID.randomUUID().toString());
        manager.merge(order);
        manager.flush();

        var pixPayment = new PixPaymentDTO();
        var payer = new PayerDTO();
        var user = order.getCustomer();

        payer.setFirstName(user.getName());
        payer.setEmail(user.getEmail());
        payer.setPayerCpf(user.getCpf());
        pixPayment.setPayer(payer);
        pixPayment.setOrderCode(order.getCode());
        pixPayment.setTransactionAmount(order.getTotalValue());
        pixPayment.setProductDescription("Pedido: " + order.getCode());
        var paymentResponse = payment.processPayment(pixPayment);

        order.setPaymentId(paymentResponse.getId());
        manager.merge(order);
        paymentResponse.setOrderCode(order.getCode());
        return paymentResponse;
    }
}
