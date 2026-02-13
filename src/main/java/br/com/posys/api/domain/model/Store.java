package br.com.posys.api.domain.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.*;

import org.hibernate.annotations.UpdateTimestamp;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "tb_store")
public class Store {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Boolean active;
    private Boolean open;

    @Column(name = "delivery_fee")
    private BigDecimal deliveryFee;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @Embedded
    private Address address;

    @ManyToMany
    @JoinTable(name = "tb_store_payment_form",
            joinColumns = @JoinColumn(name = "store_id"),
            inverseJoinColumns = @JoinColumn(name="payment_form_id"))
    private Set<PaymentForm> paymentForms = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "tb_store_user",
            joinColumns = @JoinColumn(name = "store_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id"))
    private Set<User> users = new HashSet<>();

    @OneToMany(mappedBy = "store")
    private List<Product> products = new ArrayList<>();

    public void removePaymentForm(PaymentForm paymentForm) {
        getPaymentForms().remove(paymentForm);
    }

    public void addPaymentForm(PaymentForm paymentForm) {
        getPaymentForms().add(paymentForm);
    }

    public void addProduct(Product product) {
        getProducts().add(product);
    }

    public void removeUser(User user) {
        getUsers().remove(user);
    }

    public void addUser(User user) {
        getUsers().add(user);
    }
}