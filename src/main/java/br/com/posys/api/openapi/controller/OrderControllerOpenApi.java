package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.dto.order.OrderDTO;
import br.com.posys.api.application.dto.order.OrderFlatDTO;
import br.com.posys.api.application.input.order.OrderRequest;

import br.com.posys.api.domain.insights.filter.OrderFilter;

import br.com.posys.api.openapi.model.OrderPageModelOpenApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

@Tag(name = "Order")
public interface OrderControllerOpenApi {

    @Operation(summary = "Listar", description = "Lista paginada de pedidos", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OrderPageModelOpenApi.class))),
    })
    ResponseEntity<Page<OrderFlatDTO>> list(OrderFilter filter, Pageable pageable);

    @Operation(summary = "Buscar", description = "Busca pedido por código", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = OrderDTO.class))),
            @ApiResponse(description = "Pedido não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<OrderDTO> getByCode(String code);

    @Operation(summary = "Adicionar", description = "Adiciona pedido", responses = {
            @ApiResponse(description = "Criado", responseCode = "201", content = @Content)
    })
    ResponseEntity<?> create(OrderRequest request);

    @Operation(summary = "Confirmar", description = "Confirma pedido por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Pedido não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> confirmOrder(Long id);

    @Operation(summary = "Sair", description = "Status sair de um pedido por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Pedido não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> deliveryOrder(Long id);

    @Operation(summary = "Entregar", description = "Entrega pedido por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Pedido não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> deliveredOrder(Long id);

    @Operation(summary = "Cancelar", description = "Cancelar pedido por ID", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Pedido não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> cancelOrder(Long id);
}

