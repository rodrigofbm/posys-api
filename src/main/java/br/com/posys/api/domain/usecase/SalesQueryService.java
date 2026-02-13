package br.com.posys.api.domain.usecase;

import java.util.List;

import br.com.posys.api.domain.insights.filter.DailySaleFilter;
import br.com.posys.api.domain.insights.response.DailySale;

public interface SalesQueryService {
    List<DailySale> getDailySales(DailySaleFilter filter, String timezoneOffset);
}
