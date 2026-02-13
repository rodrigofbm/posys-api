package br.com.posys.api.domain.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.*;

import br.com.posys.api.domain.enumeration.OrderStatus;
import br.com.posys.api.domain.event.OrderConfirmedEvent;

import br.com.posys.api.domain.event.OrderCreatedEvent;
import jakarta.persistence.*;

import org.hibernate.annotations.UpdateTimestamp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.domain.AbstractAggregateRoot;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "tb_order")
public class Order extends AbstractAggregateRoot<Order> {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Boolean active;
    private String code;
    private BigDecimal subtotal;
    private BigDecimal deliveryFree;
    private BigDecimal totalValue;
    private OffsetDateTime confirmedAt;
    private OffsetDateTime deliveryAt;
    private OffsetDateTime deliveredAt;
    private OffsetDateTime canceledAt;
    private Long paymentId;
    private String qrCode;

    @Embedded
    private Address deliveryAddress;

    @ManyToOne
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_form_id")
    private PaymentForm paymentForm;

    @Column(name = "created_at", nullable = false, columnDefinition = "datetime")
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", columnDefinition = "datetime")
    private OffsetDateTime updatedAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items = new ArrayList<>();

    @PrePersist
    private void generateRandomCode() {
        setCode(UUID.randomUUID().toString());
    }

    public void sendOrderConfirmedEvent() {
        registerEvent(new OrderConfirmedEvent(this));
    }

    public void sendOrderCreatedEvent() {
        registerEvent(new OrderCreatedEvent(this));
    }
}
