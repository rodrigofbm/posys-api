package br.com.posys.api.domain.repository;

import java.math.BigDecimal;
import java.util.List;

import br.com.posys.api.domain.model.Store;

public interface StoreRepositoryQueries {
    List<Store> findAllWithDeliveryFreeAndSimilarName(String name);
    List<Store> find(String name, BigDecimal deliveryFeeStart, BigDecimal deliveryFeeEnd);
}
