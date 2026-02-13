package br.com.posys.api.application.controller;

import java.util.List;

import br.com.posys.api.openapi.controller.DashboardControllerOpenApi;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.posys.api.domain.insights.filter.DailySaleFilter;
import br.com.posys.api.domain.insights.response.DailySale;
import br.com.posys.api.domain.usecase.SaleReportService;
import br.com.posys.api.domain.usecase.SalesQueryService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController implements DashboardControllerOpenApi {
    private final SalesQueryService salesQueryService;
    private final SaleReportService saleReportService;

    public DashboardController(SalesQueryService salesQueryService, SaleReportService saleReportService) {
        this.salesQueryService = salesQueryService;
        this.saleReportService = saleReportService;
    }

    @GetMapping(path = "/daily-sales", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<List<DailySale>> getDailySales(DailySaleFilter filter, @RequestParam(required = false, defaultValue = "00") String timezoneOffset) {
        return ResponseEntity.ok(salesQueryService.getDailySales(filter, timezoneOffset));
    }

    @GetMapping(path = "/daily-sales", produces = MediaType.APPLICATION_PDF_VALUE)
    @Override
    public ResponseEntity<byte[]> getDailySalesPdf(DailySaleFilter filter, @RequestParam(required = false, defaultValue = "00") String timezoneOffset) {
        var bytePdf = saleReportService.dailySalesReport(filter, timezoneOffset);
        var headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=vendas-diarias.pdf");

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .headers(headers)
                .body(bytePdf);
    }
}
