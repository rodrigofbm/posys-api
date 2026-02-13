package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.input.state.StateRequest;
import br.com.posys.api.application.dto.state.StateDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "State")
public interface StateControllerOpenApi {

    @Operation(summary = "Listar", description = "Lista todos os Estados", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = StateDTO.class)))),
    })
    ResponseEntity<List<StateDTO>> list();

    @Operation(summary = "Buscar", description = "Busca Estado por ID", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = StateDTO.class))),
            @ApiResponse(description = "Estado não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<StateDTO> getById(Long id);

    @Operation(summary = "Adicionar", description = "Adiciona Estado", responses = {
            @ApiResponse(description = "Criado", responseCode = "201", content = @Content)
    })
    ResponseEntity<?> save(StateRequest state);

    @Operation(summary = "Atualizar", description = "Atualiza cidade parcialmente", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = StateDTO.class))),
            @ApiResponse(description = "Estado não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<StateDTO> update(Long id, StateRequest state);

    @Operation(summary = "Deletar", description = "Deletar Estado por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Estado não encontrada", responseCode = "404", content = @Content)
    })
    void delete(Long id);
}
