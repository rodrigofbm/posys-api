package br.com.posys.api.application.assembler;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Component;

@Component
public class DtoAssembler<E, D> {
    private final ModelMapper mapper;

    public DtoAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public D toModel(E entity, Class<D> destination) {
        return mapper.map(entity, destination);
    }

    public List<D> toCollectionDto(Collection<E> list, Class<D> destination) {
        return list.stream().map(entity -> mapper.map(entity, destination)).collect(Collectors.toList());
    }

    public Page<D> toCollectionDto(Page<E> list, Class<D> destination) {
        return new PageImpl<>(toCollectionDto(list.getContent(), destination), list.getPageable(), list.getTotalElements());
    }
}
