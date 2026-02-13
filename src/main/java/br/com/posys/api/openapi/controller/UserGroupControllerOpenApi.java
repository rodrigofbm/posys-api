package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.dto.group.GroupDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "UserGroup")
public interface UserGroupControllerOpenApi {

    @Operation(summary = "Listar usuários", description = "Lista todos os grupos de um usuário", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = GroupDTO.class)))),
        @ApiResponse(description = "Rafflee não encontrado", responseCode = "404")
    })
    ResponseEntity<List<GroupDTO>> list(Long userId);

    @Operation(summary = "Adicionar usuário", description = "Adiciona usuário a um grupo", responses = {
        @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
        @ApiResponse(description = "Usuário/Grupo não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> add(Long userId, Long groupId);

    @Operation(summary = "Remover usuário", description = "Remove usuário de um grupo", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Usuário/Grupo não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> remove(Long userId, Long groupId);
}
