package br.com.posys.api.application.controller;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.dto.auth.AuthDTO;
import br.com.posys.api.application.dto.user.UserDTO;
import br.com.posys.api.application.input.auth.AuthRequest;

import br.com.posys.api.application.input.cellphone.CellPhoneRequest;
import br.com.posys.api.application.input.user.UserCreateRequest;
import br.com.posys.api.domain.model.User;
import br.com.posys.api.infra.usecase.TokenService;
import br.com.posys.api.service.AuthenticationService;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final DtoAssembler<User, UserDTO> userDtoAssembler;
    private final AuthenticationService service;
    private final TokenService tokenService;

    public AuthenticationController(
            DtoAssembler<User, UserDTO> userDtoAssembler,
            AuthenticationService service,
            TokenService tokenService) {
        this.userDtoAssembler = userDtoAssembler;
        this.service = service;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthDTO> login(@RequestBody @Valid AuthRequest body) {
        var auth = service.auth(body);
        var principal = (User) auth.getPrincipal();
        var token = tokenService.generateToken(principal);

        return ResponseEntity.ok(new AuthDTO(principal.getName(), principal.getEmail(), token));
    }

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@RequestBody @Valid UserCreateRequest body) {
        var result = service.register(body);

        if(result == null) return  ResponseEntity.ok(null);
        return ResponseEntity.ok(userDtoAssembler.toModel(result, UserDTO.class));
    }

    @PostMapping("/verifyIfExists")
    public ResponseEntity<UserDTO> verifyIfExists(@RequestBody @Valid CellPhoneRequest request) {
        var result = service.findByCellPhone(request);
        if(result == null) return  ResponseEntity.ok(null);
        return ResponseEntity.ok(userDtoAssembler.toModel(result, UserDTO.class));
    }
}
