package br.com.posys.api.infra.usecase;

import java.util.HashMap;
import java.util.Locale;

import br.com.posys.api.domain.insights.filter.DailySaleFilter;
import br.com.posys.api.domain.usecase.SaleReportService;
import br.com.posys.api.domain.usecase.SalesQueryService;
import br.com.posys.api.infra.exception.ReportException;
import org.springframework.stereotype.Service;

import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class PdfSaleReportService implements SaleReportService {

    private final SalesQueryService salesQueryService;

    public PdfSaleReportService(SalesQueryService salesQueryService) {
        this.salesQueryService = salesQueryService;
    }


    @Override
    public byte[] dailySalesReport(DailySaleFilter filter, String timezoneOffset) {
        try {
            var inputStream = this.getClass().getResourceAsStream("/reports/daily-sales.jasper");
            var parameters = new HashMap<String, Object>();
            parameters.put("REPORT_LOCALE", new Locale("pt", "BR"));
            var dailySales = salesQueryService.getDailySales(filter, timezoneOffset);
            var dataSource = new JRBeanCollectionDataSource(dailySales);
            var jasperPrint = JasperFillManager.fillReport(inputStream, parameters, dataSource);
        
            return JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (Exception e) {
            throw new ReportException("Não foi possível emitir relatório", e);
        }
    }
}
