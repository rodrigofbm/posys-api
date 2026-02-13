package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.dto.group.GroupDTO;
import br.com.posys.api.application.input.group.GroupRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "Group")
public interface GroupControllerOpenApi {

    @Operation(summary = "Listar", description = "Lista todos os grupos", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = GroupDTO.class)))),
    })
    ResponseEntity<List<GroupDTO>> listAll();

    @Operation(summary = "Buscar", description = "Busca grupo por ID", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GroupDTO.class))),
        @ApiResponse(description = "Grupo não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<GroupDTO> getById(Long id);

    @Operation(summary = "Adicionar", description = "Adiciona grupo", responses = {
        @ApiResponse(description = "Criado", responseCode = "201", content = @Content)
    })
    ResponseEntity<GroupDTO> save(GroupRequest request);

    @Operation(summary = "Buscar", description = "Busca grupo por ID", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GroupDTO.class))),
        @ApiResponse(description = "Grupo não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<GroupDTO> update(Long id, GroupRequest request);

    @Operation(summary = "Deletar", description = "Deletar grupo por ID", responses = {
        @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
        @ApiResponse(description = "Grupo não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> delete(Long id);
}
