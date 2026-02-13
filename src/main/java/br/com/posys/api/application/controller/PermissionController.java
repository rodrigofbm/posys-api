package br.com.posys.api.application.controller;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.assembler.permission.PermissionAssembler;
import br.com.posys.api.domain.exception.BadRequestException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.Permission;
import br.com.posys.api.service.PermissionService;
import br.com.posys.api.application.dto.permission.PermissionDTO;
import br.com.posys.api.application.input.permission.PermissionRequest;
import br.com.posys.api.openapi.controller.PermissionControllerOpenApi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/permissions")
public class PermissionController implements PermissionControllerOpenApi {

    private final DtoAssembler<Permission, PermissionDTO> permissionDtoAssembler;
    private final PermissionAssembler permissionAssembler;
    private final PermissionService service;

    public PermissionController(DtoAssembler<Permission, PermissionDTO> permissionDtoAssembler, PermissionAssembler permissionAssembler, PermissionService service) {
        this.permissionDtoAssembler = permissionDtoAssembler;
        this.permissionAssembler = permissionAssembler;
        this.service = service;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<PermissionDTO>> listAll() {
        return ResponseEntity.ok(permissionDtoAssembler.toCollectionDto(service.list(), PermissionDTO.class));
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<PermissionDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(permissionDtoAssembler.toModel(service.findById(id), PermissionDTO.class));
    }

    @PostMapping
    @Override
    public ResponseEntity<PermissionDTO> save(@RequestBody @Valid PermissionRequest request) {
        Permission entity;
        try {
            entity = service.save(permissionAssembler.toDomainObject(request));
        } catch (EntityNotFoundException e) {
            throw new BadRequestException(e.getMessage());
        }
        var location = URI.create(String.format("/api/permissions/%s", entity.getId()));
        return ResponseEntity.created(location).build();
    }
    
    @PutMapping("/{id}")
    @Override
    public ResponseEntity<PermissionDTO> update(@PathVariable Long id, @RequestBody @Valid PermissionRequest request) {
        var entity = service.findById(id);
        permissionAssembler.copyToDomainObject(request, entity);
        return ResponseEntity.ok(permissionDtoAssembler.toModel(service.update(entity), PermissionDTO.class));
    }

    @DeleteMapping("/{id}")
    @Override
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
