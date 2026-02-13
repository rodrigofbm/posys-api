package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.dto.store.StoreDTO;
import br.com.posys.api.application.input.store.StoreRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@Tag(name = "Store")
public interface StoreControllerOpenApi {

    @Operation(summary = "Listar", description = "Lista todos as lojas", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = StoreDTO.class)))),
    })
    ResponseEntity<List<StoreDTO>> list();

    @Operation(summary = "Buscar", description = "Busca loja por ID", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = StoreDTO.class))),
            @ApiResponse(description = "Loja não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<StoreDTO> getById(Long id);

    @Operation(summary = "Adicionar", description = "Adiciona loja", responses = {
            @ApiResponse(description = "Criado", responseCode = "201", content = @Content)
    })
    ResponseEntity<?> save(StoreRequest store);

    @Operation(summary = "Atualizar", description = "Atualiza loja por ID", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = StoreDTO.class))),
            @ApiResponse(description = "Loja não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<StoreDTO> replace(Long id, StoreRequest store);

    @Operation(summary = "Ativar", description = "Ativa loja por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja não encontrado", responseCode = "404", content = @Content)
    })
    void active(Long id);

    @Operation(summary = "Abrir", description = "Abre loja por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja não encontrado", responseCode = "404", content = @Content)
    })
    void open(Long id);

    @Operation(summary = "Atualizar", description = "Atualiza loja por ID", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = StoreDTO.class))),
            @ApiResponse(description = "Loja não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<StoreDTO> update(Long id, Map<String, Object> map);

    @Operation(summary = "Deletar", description = "Deleta loja por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja não encontrado", responseCode = "404", content = @Content)
    })
    void delete(Long id);

    @Operation(summary = "Inativar", description = "Inativa loja por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja não encontrado", responseCode = "404", content = @Content)
    })
    void inactive(Long id);

    @Operation(summary = "Fechar", description = "Fecha loja por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja não encontrado", responseCode = "404", content = @Content)
    })
    void close(Long id);
}

