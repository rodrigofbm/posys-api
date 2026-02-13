package br.com.posys.api.application.assembler;

import org.modelmapper.ModelMapper;

import org.springframework.stereotype.Component;

@Component
public class RequestAssembler<E,R> {
    private final ModelMapper mapper;

    public RequestAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }
    
    public R fromDomainObject(E entity, Class<R> destination) {
        return mapper.map(entity, destination);
    }
}
