package br.com.posys.api.domain.repository;

import br.com.posys.api.domain.model.Store;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


public interface StoreRepository extends CustomJpaRepository<Store, Long>, StoreRepositoryQueries, JpaSpecificationExecutor<Store> {
    List<Store> findByDeliveryFeeBetween(BigDecimal deliveryFeeStart, BigDecimal deliveryFeeEnd);
    Optional<Store> findFirstByNameContaining(String name);
    List<Store> findTop2ByNameContaining(String name);
}

