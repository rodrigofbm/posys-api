package br.com.posys.api.domain.usecase;

import br.com.posys.api.domain.dto.PixPaymentDTO;
import br.com.posys.api.domain.dto.PixPaymentResponseDTO;

public interface Payment {
    PixPaymentResponseDTO processPayment(PixPaymentDTO pixPaymentDTO);
}
