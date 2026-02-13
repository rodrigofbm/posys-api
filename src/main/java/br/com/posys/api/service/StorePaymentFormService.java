package br.com.posys.api.service;

import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.repository.PaymentFormRepository;
import br.com.posys.api.domain.repository.StoreRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StorePaymentFormService {
    private final StoreRepository storeRepository;
    private final PaymentFormRepository paymentFormRepository;

    public StorePaymentFormService(StoreRepository storeRepository, PaymentFormRepository paymentFormRepository) {
        this.storeRepository = storeRepository;
        this.paymentFormRepository = paymentFormRepository;
    }

    @Transactional
    public void removePaymentForm(Long storeId, Long paymentFormId) {
        var store = storeRepository.findById(storeId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Loja de código %d não encontrada", storeId)
        ));
        var paymentForm = paymentFormRepository.findById(paymentFormId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Forma de pagamento de código %d não encontrada", paymentFormId)
        ));

        store.removePaymentForm(paymentForm);
    }

    @Transactional
    public void addPaymentForm(Long storeId, Long paymentFormId) {
        var store = storeRepository.findById(storeId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Loja de código %d não encontrada", storeId)
        ));
        var paymentForm = paymentFormRepository.findById(paymentFormId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Forma de pagamento de código %d não encontrada", paymentFormId)
        ));

        store.addPaymentForm(paymentForm);
    }
}