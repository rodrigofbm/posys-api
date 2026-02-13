package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.input.user.UserCreateRequest;
import br.com.posys.api.application.input.user.UserUpdatePasswordRequest;
import br.com.posys.api.application.input.user.UserUpdateRequest;
import br.com.posys.api.application.dto.user.UserDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "User")
public interface UserControllerOpenApi {

    @Operation(summary = "Listar", description = "Lista todos usuários", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = UserDTO.class)))),
    })
    ResponseEntity<List<UserDTO>> list();

    @Operation(summary = "Buscar", description = "Busca usuário por ID", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserDTO.class))),
        @ApiResponse(description = "Usuário não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<UserDTO> getById(Long id);

    @Operation(summary = "Adicionar", description = "Adiciona usuário", responses = {
        @ApiResponse(description = "Criado", responseCode = "201", content = @Content)
    })
    ResponseEntity<?> save(UserCreateRequest request);

    @Operation(summary = "Atualizar", description = "Atualiza usuário por ID", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserDTO.class))),
        @ApiResponse(description = "Usuário não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<UserDTO> update(Long id, UserUpdateRequest request);

    @Operation(summary = "Atualizar senhar", description = "Atualiza senha de usuário por ID", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserDTO.class))),
        @ApiResponse(description = "Usuário não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<UserDTO> updatePassword(Long id, UserUpdatePasswordRequest request);

    @Operation(summary = "Remover", description = "Remove usuário por ID", responses = {
        @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
        @ApiResponse(description = "Usuário não encontrado", responseCode = "404", content = @Content)
    })
    void delete(Long id);
}
