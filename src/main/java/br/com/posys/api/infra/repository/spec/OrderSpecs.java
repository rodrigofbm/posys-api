package br.com.posys.api.infra.repository.spec;

import br.com.posys.api.domain.insights.filter.OrderFilter;
import br.com.posys.api.domain.model.Order;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

import java.util.ArrayList;

public class OrderSpecs {
    public static Specification<Order> withFilter(OrderFilter filter) {
        return (root, query, builder) -> {
            if(Order.class.equals(query.getResultType())) {
                root.fetch("raffle");
                root.fetch("customer");
            }
            
            var predicates = new ArrayList<Predicate>();

            if(filter.getCustomerId() != null) {
                predicates.add(builder.equal(root.get("customer").get("id"), filter.getCustomerId()));
            }

            if(filter.getStatus() != null) {
                predicates.add(builder.equal(root.get("status"), filter.getStatus()));
            }

            if(filter.getRaffleId() != null) {
                predicates.add(builder.equal(root.get("raffle").get("id"), filter.getRaffleId()));
            }

            if(filter.getCreatedAtStart() != null) {
                predicates.add(builder.greaterThanOrEqualTo(root.get("createdAt"), filter.getCreatedAtStart()));
            }

            if(filter.getCreatedAtEnd() != null) {
                predicates.add(builder.lessThanOrEqualTo(root.get("createdAt"), filter.getCreatedAtEnd()));
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
