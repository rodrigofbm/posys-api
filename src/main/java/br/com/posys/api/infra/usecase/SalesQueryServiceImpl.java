package br.com.posys.api.infra.usecase;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import br.com.posys.api.domain.enumeration.OrderStatus;
import br.com.posys.api.domain.insights.filter.DailySaleFilter;
import br.com.posys.api.domain.insights.response.DailySale;
import br.com.posys.api.domain.usecase.SalesQueryService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.Order;
import jakarta.persistence.criteria.Predicate;

import org.springframework.stereotype.Repository;

@Repository
public class SalesQueryServiceImpl implements SalesQueryService {

    private final EntityManager manager;

    public SalesQueryServiceImpl(EntityManager manager) {
        this.manager = manager;
    }

    @Override
    public List<DailySale> getDailySales(DailySaleFilter filter, String timezoneOffset) {
        var builder = manager.getCriteriaBuilder();
        var query = builder.createQuery(DailySale.class);
        var root = query.from(Order.class);
        var timezoneFunc = builder.function("timezone", Date.class,  builder.literal(timezoneOffset), root.get("createdAt"));
        var dateFunc = builder.function("date", Date.class, timezoneFunc);
        var predicates = new ArrayList<Predicate>();
        var select = builder.construct(DailySale.class, 
           dateFunc, 
           builder.count(root.get("id")),
           builder.sum(root.get("totalValue"))
        );

        //root.fetch("raffle");

        query.select(select);
        query.groupBy(dateFunc);

        if(filter.getRaffleId() == null) return new ArrayList<>(0);
        predicates.add(builder.equal(root.get("raffle"), filter.getRaffleId()));
        if(filter.getCreatedAtStart() != null) predicates.add(builder.greaterThanOrEqualTo(root.get("createdAt"), filter.getCreatedAtStart()));
        if(filter.getCreatedAtEnd() != null) predicates.add(builder.lessThanOrEqualTo(root.get("createdAt"), filter.getCreatedAtEnd()));

        predicates.add(root.get("status").in(OrderStatus.CONFIRMED));

        query.where(predicates.toArray(new Predicate[0]));

        return manager.createQuery(query).getResultList();
    }
}
