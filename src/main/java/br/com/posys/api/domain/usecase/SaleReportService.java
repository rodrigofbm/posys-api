package br.com.posys.api.domain.usecase;

import br.com.posys.api.domain.insights.filter.DailySaleFilter;

public interface SaleReportService {
    byte[] dailySalesReport(DailySaleFilter filter, String timezoneOffset);
}
