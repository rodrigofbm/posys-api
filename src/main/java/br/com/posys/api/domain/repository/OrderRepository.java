package br.com.posys.api.domain.repository;

import br.com.posys.api.domain.enumeration.OrderStatus;
import br.com.posys.api.domain.model.Order;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends CustomJpaRepository<Order, Long>,
        JpaSpecificationExecutor<Order>, OrderRepositoryQueries {

    @Query("from Order o where o.status = :status and o.paymentId in :paymentIds")
    List<Order> listByStatusAndPaymentIds(OrderStatus status, List<Long> paymentIds);

    Optional<Order> findByCode(String code);

    Optional<Order> findByPaymentId(Long paymentId);
}
