package br.com.posys.api.openapi.controller;

import br.com.posys.api.application.input.ProductPhotoRequest;
import br.com.posys.api.application.input.product.ProductRequest;
import br.com.posys.api.application.dto.product.ProductDTO;
import br.com.posys.api.application.dto.product.ProductPhotoDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotAcceptableException;

import java.util.List;

@Tag(name = "StoreProduct")
public interface StoreProductControllerOpenApi {

    @Operation(summary = "Listar produtos", description = "Lista todos os produtos de uma loja", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductDTO.class)))),
            @ApiResponse(description = "Loja não encontrada", responseCode = "404")
    })
    ResponseEntity<List<ProductDTO>> list(Long storeId, boolean includeInactive);

    @Operation(summary = "Buscar", description = "Busca produto de uma loja", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDTO.class))),
            @ApiResponse(description = "Loja/Produto não encontrada", responseCode = "404", content = @Content),
    })
    ResponseEntity<ProductDTO> find(Long storeId, Long productId);

    @Operation(summary = "Buscar foto", description = "Busca foto de produto de uma loja", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductPhotoDTO.class))),
            @ApiResponse(description = "Loja/Produto não encontrada", responseCode = "404", content = @Content),
    })
    ResponseEntity<ProductPhotoDTO> findProductPhoto(Long storeId, Long productId);

    @Operation(summary = "Buscar arquivo de foto", description = "Busca arquivo de foto de um produto de uma loja", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "*/*")),
            @ApiResponse(description = "Loja/Produto não encontrada", responseCode = "404", content = @Content),
    })
    ResponseEntity<?> findProductPhotoFile(Long storeId, Long productId, String acceptHeader) throws HttpMediaTypeNotAcceptableException;

    @Operation(summary = "Adicionar produto", description = "Adiciona produto a uma loja", responses = {
            @ApiResponse(description = "Criado", responseCode = "201", content = @Content),
            @ApiResponse(description = "Loja não encontrada", responseCode = "404", content = @Content)
    })
    ResponseEntity<?> add(Long storeId, ProductRequest request);

    @Operation(summary = "Atualizar produto", description = "Atualiza produto a uma loja", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content =  @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDTO.class))),
            @ApiResponse(description = "Loja/produto não encontrado", responseCode = "404", content = @Content)
    })
    ResponseEntity<ProductDTO> update(Long storeId, Long productId, ProductRequest request);

    @Operation(summary = "Atualizar foto", description = "Atualiza foto de produto de uma loja", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductPhotoDTO.class))),
            @ApiResponse(description = "Loja/Produto não encontrada", responseCode = "404", content = @Content),
    })
    ResponseEntity<ProductPhotoDTO> uploadPhoto(Long storeId, Long productId, ProductPhotoRequest request);

    @Operation(summary = "Remover produto", description = "Remove produto de uma loja", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja/Produto não encontrada", responseCode = "404", content = @Content),
    })
    ResponseEntity<?> remove(Long storeId, Long productId);

    @Operation(summary = "Remover foto de produto", description = "Remove foto de produto de uma loja", responses = {
            @ApiResponse(description = "Sem conteúdo", responseCode = "204", content = @Content),
            @ApiResponse(description = "Loja/Produto não encontrada", responseCode = "404", content = @Content),
    })
    ResponseEntity<?> deleteProductPhoto(Long storeId, Long productId);
}
