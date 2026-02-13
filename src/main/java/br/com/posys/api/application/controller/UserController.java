package br.com.posys.api.application.controller;

import java.net.URI;
import java.util.List;

import br.com.posys.api.domain.exception.BadRequestException;
import br.com.posys.api.domain.model.User;
import br.com.posys.api.infra.usecase.TokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.assembler.user.UserAssembler;
import br.com.posys.api.application.input.user.UserCreateRequest;
import br.com.posys.api.application.input.user.UserUpdatePasswordRequest;
import br.com.posys.api.application.input.user.UserUpdateRequest;
import br.com.posys.api.service.UserService;
import br.com.posys.api.openapi.controller.UserControllerOpenApi;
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

import br.com.posys.api.application.dto.user.UserDTO;

@RestController
@RequestMapping("/api/users")
public class UserController implements UserControllerOpenApi {

    private final UserService service;
    private final TokenService tokenService;
    private final UserAssembler userAssembler;
    private final DtoAssembler<User, UserDTO> userDtoAssembler;

    public UserController(UserService service, TokenService tokenService, UserAssembler userAssembler, DtoAssembler<User, UserDTO> userDtoAssembler) {
        this.service = service;
        this.tokenService = tokenService;
        this.userAssembler = userAssembler;
        this.userDtoAssembler = userDtoAssembler;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<UserDTO>> list() {
        return ResponseEntity.ok(userDtoAssembler.toCollectionDto(service.list(), UserDTO.class));
    }  

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<UserDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(userDtoAssembler.toModel(service.findById(id), UserDTO.class));
    }

    @GetMapping("/getCurrentUser")
    public ResponseEntity<UserDTO> getByEmail(HttpServletRequest request) {
        var token = tokenService.getToken(request);

        if(token != null) {
            var email = tokenService.validateToken(token);
            return ResponseEntity.ok(userDtoAssembler.toModel(service.findByEmail(email), UserDTO.class));
        }

        return ResponseEntity.badRequest().build();
    }

    @PostMapping
    @Override
    public ResponseEntity<?> save(@RequestBody @Valid UserCreateRequest request) {
        var body = service.save(userAssembler.toDomainObject(request));
        var location = URI.create(String.format("/api/users/%s", body.getId()));
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<UserDTO> update(@PathVariable Long id, @RequestBody @Valid UserUpdateRequest request) {
        var entity = service.findById(id);
        userAssembler.copyToDomainObject(request, entity);

        if(request.getOldPassword() != null && !request.getOldPassword().isBlank()) {
            if(request.getNewPassword() == null || request.getNewPassword().isBlank()){
                throw new BadRequestException("A nova senha não pode estar em branco");
            } else {
                service.updatePassword(entity.getId(), request.getOldPassword(), request.getNewPassword());
            }
        }

        return ResponseEntity.ok(userDtoAssembler.toModel(service.update(entity), UserDTO.class));
    }

    @PutMapping("/{id}/update-password")
    @Override
    public ResponseEntity<UserDTO> updatePassword(@PathVariable Long id, @RequestBody @Valid UserUpdatePasswordRequest request) {
        return ResponseEntity.ok(userDtoAssembler.toModel(service.updatePassword(id, request.getOldPassword(), request.getNewPassword()), UserDTO.class));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
