package br.com.posys.api.application.controller;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.domain.model.Permission;
import br.com.posys.api.service.GroupPermissionService;
import br.com.posys.api.service.GroupService;
import br.com.posys.api.application.dto.permission.PermissionDTO;
import br.com.posys.api.openapi.controller.GroupPermissionControllerOpenApi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups/{groupId}/permissions")
public class GroupPermissionController implements GroupPermissionControllerOpenApi {

    private final DtoAssembler<Permission, PermissionDTO> permissionDtoAssembler;
    private final GroupService groupService;
    private final GroupPermissionService service;

    public GroupPermissionController(DtoAssembler<Permission, PermissionDTO> permissionDtoAssembler, GroupService groupService, GroupPermissionService service) {
        this.permissionDtoAssembler = permissionDtoAssembler;
        this.groupService = groupService;
        this.service = service;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<PermissionDTO>> list(@PathVariable Long groupId) {
        var raffle = groupService.findById(groupId);
        var permissions = raffle.getPermissions();
        return ResponseEntity
          .ok(permissionDtoAssembler.toCollectionDto(permissions, PermissionDTO.class));
    }

    @PutMapping("/{permissionId}")
    @Override
    public ResponseEntity<?> add(@PathVariable Long groupId, @PathVariable Long permissionId) {
        service.addPermission(groupId, permissionId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{permissionId}")
    @Override
    public ResponseEntity<?> remove(@PathVariable Long groupId, @PathVariable Long permissionId) {
        service.removePermission(groupId, permissionId);
        return ResponseEntity.noContent().build();
    }
}
