package br.com.posys.api.domain.repository;

import br.com.posys.api.domain.dto.PixPaymentResponseDTO;
import br.com.posys.api.domain.model.Order;

public interface OrderRepositoryQueries {
    PixPaymentResponseDTO create(Order order);
}
