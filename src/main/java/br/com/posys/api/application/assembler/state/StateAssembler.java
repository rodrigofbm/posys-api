package br.com.posys.api.application.assembler.state;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.posys.api.application.input.state.StateRequest;
import br.com.posys.api.domain.model.State;

@Component
public class StateAssembler {
    private final ModelMapper mapper;

    public StateAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public State toDomainObject(StateRequest request) {
        return mapper.map(request, State.class);
    }

    public void copyToDomainObject(StateRequest request, State state) {
        var stateId = state.getId().longValue();
        mapper.map(request, state);
        state.setId(stateId);
    }
}
