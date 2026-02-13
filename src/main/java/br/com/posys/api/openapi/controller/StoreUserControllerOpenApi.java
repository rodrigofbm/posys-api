package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.dto.user.UserDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "StoretUser")
public interface StoreUserControllerOpenApi {

    @Operation(summary = "Listar produtos", description = "Lista todos os produtos de uma loja", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = UserDTO.class)))),
            @ApiResponse(description = "Loja não encontrado", responseCode = "404")
    })
    ResponseEntity<List<UserDTO>> list(Long storeId);

    @Operation(summary = "Adicionar usuário", description = "Adiciona usuário a uma loja", responses = {
            @ApiResponse(description = "Criado", responseCode = "201", content = @Content),
            @ApiResponse(description = "Loja/usuário não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> add(Long storeId, Long userId);

    @Operation(summary = "Remover usuário", description = "Remove usuário a uma loja", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja/usuário não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> remove(Long storeId, Long userId);
}
