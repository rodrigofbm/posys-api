package br.com.posys.api.application.assembler.order;

import br.com.posys.api.application.input.order.OrderRequest;
import br.com.posys.api.domain.model.Order;

import org.modelmapper.ModelMapper;

import org.springframework.stereotype.Component;

@Component
public class OrderAssembler {
    private final ModelMapper mapper;

    public OrderAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public Order toDomainObject(OrderRequest request) {
        return mapper.map(request, Order.class);
    }

    public void copyToDomainObject(OrderRequest request, Order order) {
        mapper.map(request, order);
    }
}
