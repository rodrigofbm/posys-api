package br.com.posys.api.domain.usecase;

import br.com.posys.api.domain.insights.response.RafflePublicSale;

public interface RaffleSalesQueryService {
    RafflePublicSale getPublicSales(Long id);
}
