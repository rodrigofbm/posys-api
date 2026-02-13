package br.com.posys.api.openapi.controller;

import br.com.posys.api.domain.insights.filter.DailySaleFilter;
import br.com.posys.api.domain.insights.response.DailySale;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "Dashboard")
public interface DashboardControllerOpenApi {

    @Operation(summary = "Vendas diárias", description = "Lista todas as vendas diárias", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200",
                    content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = DailySale.class)))),
    })
    ResponseEntity<List<DailySale>> getDailySales(DailySaleFilter filter, String timezoneOffset);

    @Operation(summary = "PDF vendas diárias", description = "PDF de vendas diárias", responses = {
            @ApiResponse(description = "Operação com sucesso", responseCode = "200", content = @Content(mediaType = "application/pdf"))
    })
    ResponseEntity<byte[]> getDailySalesPdf(DailySaleFilter filter, String timezoneOffset);
}