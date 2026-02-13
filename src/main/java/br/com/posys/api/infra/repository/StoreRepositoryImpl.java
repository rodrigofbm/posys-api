package br.com.posys.api.infra.repository;

import br.com.posys.api.domain.model.Store;
import br.com.posys.api.domain.repository.StoreRepository;
import br.com.posys.api.domain.repository.StoreRepositoryQueries;
import static br.com.posys.api.infra.repository.spec.StoreSpec.*;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.Predicate;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StoreRepositoryImpl implements StoreRepositoryQueries {
    @PersistenceContext
    private EntityManager manager;
    private final StoreRepository repository;

    @Lazy
    public StoreRepositoryImpl(StoreRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Store> find(String name, BigDecimal deliveryFeeStart, BigDecimal deliveryFeeEnd) {
        var builder = manager.getCriteriaBuilder();
        var criteria = builder.createQuery(Store.class);
        var root = criteria.from(Store.class);
        var predicates = new ArrayList<Predicate>();

        if(StringUtils.hasLength(name)) predicates.add(builder.like(root.get("name"), "%" + name + "%"));
        if(deliveryFeeStart != null) predicates.add(builder.greaterThanOrEqualTo(root.get("deliveryFee"), deliveryFeeStart));
        if(deliveryFeeEnd != null) predicates.add(builder.lessThanOrEqualTo(root.get("deliveryFee"), deliveryFeeEnd));

        criteria.where(predicates.toArray(new Predicate[0]));

        return manager
                .createQuery(criteria)
                .getResultList();
    }

    @Override
    public List<Store> findAllWithDeliveryFreeAndSimilarName(String name) {
        return repository.findAll(withDeliveryFree().and(withSimilarName(name)));
    }

    /* @Override
    public List<Restaurant> find(String name, BigDecimal deliveryFeeStart, BigDecimal deliveryFeeEnd) {
        var jpql = new StringBuilder();
        var parameters = new HashMap<String, Object>(3);
        jpql.append("from Restaurant where 0 = 0 ");

        if(StringUtils.hasLength(name)) {
            jpql.append("and name like :name ");
            parameters.put("name", "%"+name+"%");
        }

        if(deliveryFeeStart != null) {
            jpql.append("and deliveryFee >= :deliveryFeeStart ");
            parameters.put("deliveryFeeStart", deliveryFeeStart);
        }

        if(deliveryFeeEnd != null) {
            jpql.append("and deliveryFee <= :deliveryFeeEnd ");
            parameters.put("deliveryFeeEnd", deliveryFeeEnd);
        }

        var query =  manager.createQuery(jpql.toString(), Restaurant.class);

        parameters.forEach((key, value) -> query.setParameter(key, value));
        return query.getResultList();
    } */
}
