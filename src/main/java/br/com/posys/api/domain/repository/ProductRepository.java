package br.com.posys.api.domain.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;

import br.com.posys.api.domain.model.Product;
import br.com.posys.api.domain.model.ProductPhoto;
import br.com.posys.api.domain.model.Store;

public interface ProductRepository extends CustomJpaRepository<Product, Long>, ProductRepositoryQueries {
    Optional<Product> findFirstByIdAndStoreId(Long id, Long storeId);

    @Query("from Product p where p.active = true and p.store = :store")
    List<Product> findAllByActiveAndStore(Store store);

    List<Product> findAllByStore(Store store);

    @Query("select pp from ProductPhoto pp join pp.product p where p.store.id = :storeId and pp.product.id = :photoId")
    Optional<ProductPhoto> findPhotoById(Long storeId, Long photoId);
}