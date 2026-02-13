package br.com.posys.api.application.assembler.product;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.posys.api.application.input.product.ProductRequest;
import br.com.posys.api.domain.model.Product;

@Component
public class ProductAssembler {
    private final ModelMapper mapper;

    public ProductAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public Product toDomainObject(ProductRequest request) {
        return mapper.map(request, Product.class);
    }

    public void copyToDomainObject(ProductRequest request, Product product) {
        var productId = product.getId().longValue();
        mapper.map(request, product);
        product.setId(productId);
    }
}