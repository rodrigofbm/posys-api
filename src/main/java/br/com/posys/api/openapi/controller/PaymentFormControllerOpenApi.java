package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.dto.paymentform.PaymentFormDTO;
import br.com.posys.api.application.input.paymentform.PaymentFormRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "PaymentForm")
public interface PaymentFormControllerOpenApi {

    @Operation(summary = "Listar", description = "Lista todas as formas de pagamento", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = PaymentFormDTO.class)))),
    })
    ResponseEntity<List<PaymentFormDTO>> list();

    @Operation(summary = "Buscar", description = "Busca forma de pagamento por ID", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PaymentFormDTO.class))),
        @ApiResponse(description = "Forma de pagamento não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<PaymentFormDTO> getById(Long id);

    @Operation(summary = "Adicionar", description = "Adiciona forma de pagamento", responses = {
        @ApiResponse(description = "Criado", responseCode = "201", content = @Content)
    })
    ResponseEntity<?> save(PaymentFormRequest request);

    @Operation(summary = "Atualizar", description = "Atualiza forma de pagamento por ID", responses = {
        @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PaymentFormDTO.class))),
        @ApiResponse(description = "Forma de pagamento não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<PaymentFormDTO> update(Long id, PaymentFormRequest request);

    @Operation(summary = "Deletar", description = "Deleta forma de pagamento por ID", responses = {
        @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
        @ApiResponse(description = "Forma de pagamento não encontrada", responseCode = "404", content = @Content)
    })
    void delete(Long id);
}
