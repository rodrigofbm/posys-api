package br.com.posys.api.application.controller;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.domain.model.Group;
import br.com.posys.api.application.assembler.group.GroupAssembler;
import br.com.posys.api.application.dto.group.GroupDTO;
import br.com.posys.api.application.input.group.GroupRequest;
import br.com.posys.api.domain.exception.BadRequestException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.service.GroupService;
import br.com.posys.api.openapi.controller.GroupControllerOpenApi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/groups")
public class GroupController implements GroupControllerOpenApi {

    private final DtoAssembler<Group, GroupDTO> groupDtoAssembler;
    private final GroupAssembler groupAssembler;
    private final GroupService service;
    
    public GroupController(DtoAssembler<Group, GroupDTO> groupDtoAssembler, GroupAssembler groupAssembler, GroupService service) {
        this.groupDtoAssembler = groupDtoAssembler;
        this.groupAssembler = groupAssembler;
        this.service = service;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<GroupDTO>> listAll() {
        return ResponseEntity.ok(groupDtoAssembler.toCollectionDto(service.list(), GroupDTO.class));
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<GroupDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(groupDtoAssembler.toModel(service.findById(id), GroupDTO.class));
    }

    @PostMapping
    @Override
    public ResponseEntity<GroupDTO> save(@RequestBody @Valid GroupRequest request) {
        Group entity;
        try {
            entity = service.save(groupAssembler.toDomainObject(request));
        } catch (EntityNotFoundException e) {
            throw new BadRequestException(e.getMessage());
        }
        var location = URI.create(String.format("/api/groups/%s", entity.getId()));
        return ResponseEntity.created(location).build();
    }
    
    @PutMapping("/{id}")
    @Override
    public ResponseEntity<GroupDTO> update(@PathVariable Long id, @RequestBody @Valid GroupRequest request) {
        var entity = service.findById(id);
        groupAssembler.copyToDomainObject(request, entity);
        return ResponseEntity.ok(groupDtoAssembler.toModel(service.update(entity), GroupDTO.class));
    }

    @DeleteMapping("/{id}")
    @Override
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
