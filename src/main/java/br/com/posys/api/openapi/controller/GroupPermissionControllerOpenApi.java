package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.dto.permission.PermissionDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "GroupPermission")
public interface GroupPermissionControllerOpenApi {

    @Operation(summary = "Listar permissões", description = "Listar permissões de um grupo", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PermissionDTO.class))),
        @ApiResponse(description = "Grupo não encontrado", responseCode = "404")
    })
    ResponseEntity<List<PermissionDTO>> list(Long groupId);

    @Operation(summary = "Adicionar permissão", description = "Adiciona permissão a um grupo", responses = {
        @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
        @ApiResponse(description = "Grupo/Permissão não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> add(Long groupId, Long permissionId);

    @Operation(summary = "Remover permissão", description = "Remove permissão a um grupo", responses = {
        @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
        @ApiResponse(description = "Grupo/Permissão não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> remove(Long groupId, Long permissionId);
}
