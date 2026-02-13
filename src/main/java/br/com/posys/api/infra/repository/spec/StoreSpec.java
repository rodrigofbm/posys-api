package br.com.posys.api.infra.repository.spec;

import br.com.posys.api.domain.model.Store;

import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class StoreSpec {
    public static Specification<Store> withSimilarName(String name) {
        return (root, query, builder) -> {
            return builder.like(root.get("name"), "%" + name + "%");
        };
    }

    public static Specification<Store> withDeliveryFree() {
        return (root, query, builder) -> {
            return builder.equal(root.get("deliveryFee"), BigDecimal.ZERO);
        };
    }
}
