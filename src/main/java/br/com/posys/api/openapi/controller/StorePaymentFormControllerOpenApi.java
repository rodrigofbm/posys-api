package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.dto.paymentform.PaymentFormDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "StorePaymentForm")
public interface StorePaymentFormControllerOpenApi {
    @Operation(summary = "Listar formas de pagamento", description = "Lista todas as formas de pagamento da loja", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = PaymentFormDTO.class)))),
            @ApiResponse(description = "Loja não encontrada", responseCode = "404")
    })
    ResponseEntity<List<PaymentFormDTO>> list(Long storeId);

    @Operation(summary = "Adicionar forma de pagamento", description = "Adiciona forma de pagamento a uma loja", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja/Forma de pagamento não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> add(Long storeId, Long paymentFormId);

    @Operation(summary = "Remover forma de pagamento", description = "Remove forma de pagamento a uma loja", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja/Forma de pagamento não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> remove(Long storeId, Long paymentFormId);
}
