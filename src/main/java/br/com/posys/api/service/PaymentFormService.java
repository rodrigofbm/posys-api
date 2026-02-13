package br.com.posys.api.service;

import java.util.List;

import br.com.posys.api.domain.exception.EntityInUseException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.PaymentForm;
import br.com.posys.api.domain.repository.PaymentFormRepository;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

@Service
public class PaymentFormService {

    private final PaymentFormRepository repository;

    public PaymentFormService(PaymentFormRepository repository) {
        this.repository = repository;
    }

    public List<PaymentForm> list() {
        return repository.findAll();
    }

    public PaymentForm getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                String.format("Forma de pagamento de código %d não encontrada", id)
            ));
    }

    @Transactional
    public PaymentForm save(PaymentForm paymentForm) {
        return repository.save(paymentForm);
    }

    @Transactional
    public PaymentForm update(PaymentForm paymentForm) {
        return repository.save(paymentForm);
    }

    @Transactional
    public void delete(@PathVariable Long id) {
        try {
            repository.deleteById(id);
            repository.flush();
        } catch(EmptyResultDataAccessException e) {
            throw new EntityNotFoundException(
                String.format("Forma de pagamento de código %d não encontrada", id)
            );
        } catch (DataIntegrityViolationException e) {
            throw new EntityInUseException(
                String.format("Forma de pagamento de código %d não pode ser removida pois está em uso", id)
            );
        }
    }
}
