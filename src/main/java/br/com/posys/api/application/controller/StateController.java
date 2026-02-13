package br.com.posys.api.application.controller;

import br.com.posys.api.openapi.controller.StateControllerOpenApi;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.assembler.state.StateAssembler;
import br.com.posys.api.application.dto.state.StateDTO;
import br.com.posys.api.application.input.state.StateRequest;
import br.com.posys.api.domain.model.State;
import br.com.posys.api.service.StateService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/states")
public class StateController implements StateControllerOpenApi {
    private final DtoAssembler<State, StateDTO> stateDtoAssembler;
    private final StateAssembler stateAssembler;
    private final StateService service;

    public StateController(DtoAssembler<State, StateDTO> stateDtoAssembler, StateAssembler stateAssembler, StateService service) {
        this.stateDtoAssembler = stateDtoAssembler;
        this.stateAssembler = stateAssembler;
        this.service = service;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<StateDTO>> list() {
        return ResponseEntity.ok(stateDtoAssembler.toCollectionDto(service.list(), StateDTO.class));
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<StateDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(stateDtoAssembler.toModel(service.getById(id), StateDTO.class));
    }

    @PostMapping
    @Override
    public ResponseEntity<?> save(@RequestBody @Valid StateRequest state) {
        var body = service.save(stateAssembler.toDomainObject(state));
        var location = URI.create(String.format("/api/states/%s", body.getId()));
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<StateDTO> update(@PathVariable Long id, @RequestBody @Valid StateRequest state) {
        var entity = service.getById(id);
        stateAssembler.copyToDomainObject(state, entity);
        return ResponseEntity.ok(stateDtoAssembler.toModel(service.update(id, entity), StateDTO.class));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

