package br.com.posys.api.application.dto.city;

import br.com.posys.api.application.dto.state.StateDTO;

public class CityDTO {

    private String name;

    private Long stateId;

    private StateDTO state;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getStateId() {
        return stateId;
    }

    public void setStateId(Long stateId) {
        this.stateId = stateId;
    }

    public StateDTO getState() {
        return state;
    }

    public void setState(StateDTO state) {
        this.state = state;
    }
}
