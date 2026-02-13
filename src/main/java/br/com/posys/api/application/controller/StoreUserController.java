package br.com.posys.api.application.controller;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.dto.user.UserDTO;
import br.com.posys.api.domain.model.User;
import br.com.posys.api.openapi.controller.StoreUserControllerOpenApi;
import br.com.posys.api.service.StoreService;
import br.com.posys.api.service.StoreUserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stores/{storeId}/users")
public class StoreUserController implements StoreUserControllerOpenApi {

    private final DtoAssembler<User, UserDTO> userDtoAssembler;
    private final StoreService storeService;
    private final StoreUserService service;

    public StoreUserController(DtoAssembler<User, UserDTO> userDtoAssembler, StoreService storeService, StoreUserService service) {
        this.userDtoAssembler = userDtoAssembler;
        this.storeService = storeService;
        this.service = service;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<UserDTO>> list(@PathVariable Long storeId) {
        var store = storeService.getById(storeId);
        var users = store.getUsers();
        return ResponseEntity.ok(userDtoAssembler.toCollectionDto(users, UserDTO.class));
    }

    @PutMapping("/{userId}")
    @Override
    public ResponseEntity<?> add(@PathVariable Long storeId, @PathVariable Long userId) {
        service.addUser(storeId, userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{userId}")
    @Override
    public ResponseEntity<?> remove(@PathVariable Long storeId, @PathVariable Long userId) {
        service.removeUser(storeId, userId);
        return ResponseEntity.noContent().build();
    }
}
