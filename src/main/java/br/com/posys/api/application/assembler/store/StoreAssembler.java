package br.com.posys.api.application.assembler.store;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.posys.api.application.input.store.StoreRequest;
import br.com.posys.api.domain.model.City;
import br.com.posys.api.domain.model.Store;

@Component
public class StoreAssembler {

    private final ModelMapper mapper;

    public StoreAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public Store toDomainObject(StoreRequest request) {
        return mapper.map(request, Store.class);
    }

    public void copyToDomainObject(StoreRequest request, Store store) {
        var storeId = store.getId().longValue();
        store.getAddress().setCity(new City());
        mapper.map(request, store);
        store.setId(storeId);
    }
}
