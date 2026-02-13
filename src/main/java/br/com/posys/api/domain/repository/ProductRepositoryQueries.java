package br.com.posys.api.domain.repository;

import br.com.posys.api.domain.model.ProductPhoto;

public interface ProductRepositoryQueries {
    ProductPhoto save(ProductPhoto photo);
    void delete(ProductPhoto productPhoto);
}
