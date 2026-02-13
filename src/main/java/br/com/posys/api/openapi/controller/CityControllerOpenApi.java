package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.dto.city.CityDTO;
import br.com.posys.api.application.input.city.CityRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "City")
public interface CityControllerOpenApi {
    @Operation(summary = "Listar", description = "Lista todas as cidades", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CityDTO.class)))),
    })
    ResponseEntity<List<CityDTO>> list();

    @Operation(summary = "Buscar", description = "Busca cidade por ID", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CityDTO.class))),
            @ApiResponse(description = "Cidade não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<CityDTO> getById(Long id);

    @Operation(summary = "Adicionar", description = "Adiciona cidade", responses = {
            @ApiResponse(description = "Criado", responseCode = "201", content = @Content)
    })
    ResponseEntity<CityDTO> save(CityRequest city);

    @Operation(summary = "Atualizar", description = "Atualiza cidade parcialmente", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CityDTO.class))),
            @ApiResponse(description = "Cidade não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<CityDTO> update(Long id, CityRequest city);

    @Operation(summary = "Deletar", description = "Deletar cidade por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Cidade não encontrada", responseCode = "404", content = @Content)
    })
    void delete(Long id);
}
