package br.com.posys.api.application.controller;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.dto.group.GroupDTO;
import br.com.posys.api.domain.model.Group;
import br.com.posys.api.service.UserGroupService;
import br.com.posys.api.service.UserService;
import br.com.posys.api.openapi.controller.UserGroupControllerOpenApi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/groups")
public class UserGroupController implements UserGroupControllerOpenApi {

    private final DtoAssembler<Group, GroupDTO> groupDtoAssembler;
    private final UserService userService;
    private final UserGroupService service;

    public UserGroupController(DtoAssembler<Group, GroupDTO> groupDtoAssembler, UserService userService, UserGroupService service) {
        this.groupDtoAssembler = groupDtoAssembler;
        this.userService = userService;
        this.service = service;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<GroupDTO>> list(@PathVariable Long userId) {
        var user = userService.findById(userId);
        var groups = user.getGroups();
        return ResponseEntity
          .ok(groupDtoAssembler.toCollectionDto(groups, GroupDTO.class));
    }

    @PutMapping("/{groupId}")
    @Override
    public ResponseEntity<?> add(@PathVariable Long userId, @PathVariable Long groupId) {
        service.addGroup(userId, groupId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{groupId}")
    @Override
    public ResponseEntity<?> remove(@PathVariable Long userId, @PathVariable Long groupId) {
        service.removeGroup(userId, groupId);
        return ResponseEntity.noContent().build();
    }
}
