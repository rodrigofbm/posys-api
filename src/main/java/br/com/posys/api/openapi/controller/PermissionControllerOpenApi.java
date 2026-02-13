package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.input.permission.PermissionRequest;
import br.com.posys.api.application.dto.permission.PermissionDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "Permission")
public interface PermissionControllerOpenApi {

    @Operation(summary = "Listar", description = "Lista todas as permissões", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = PermissionDTO.class)))),
    })
    ResponseEntity<List<PermissionDTO>> listAll();

    @Operation(summary = "Buscar", description = "Busca permissão por ID", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PermissionDTO.class))),
        @ApiResponse(description = "Permissão não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<PermissionDTO> getById(Long id);

    @Operation(summary = "Adicionar", description = "Adiciona permissão", responses = {
        @ApiResponse(description = "Criado", responseCode = "201", content = @Content)
    })
    ResponseEntity<PermissionDTO> save(PermissionRequest request);

    @Operation(summary = "Atualizar", description = "Atualiza permissão", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PermissionDTO.class))),
        @ApiResponse(description = "Permissão não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<PermissionDTO> update(Long id, PermissionRequest request);

    @Operation(summary = "Deletar", description = "Deletar permissão por ID", responses = {
        @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
        @ApiResponse(description = "Permissão não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> delete(Long id);
}
