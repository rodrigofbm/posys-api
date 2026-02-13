package br.com.posys.api.application.assembler.city;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.posys.api.application.input.city.CityRequest;
import br.com.posys.api.domain.model.City;
import br.com.posys.api.domain.model.State;

@Component
public class CityAssembler {
    private final ModelMapper mapper;

    public CityAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public City toDomainObject(CityRequest request) {
        return mapper.map(request, City.class);
    }

    public void copyToDomainObject(CityRequest request, City city) {
        city.setState(new State());
        var cityId = city.getId().longValue();
        mapper.map(request, city);
        city.setId(cityId);
    }
}