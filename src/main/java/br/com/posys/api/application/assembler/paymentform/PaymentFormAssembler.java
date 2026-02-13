package br.com.posys.api.application.assembler.paymentform;

import br.com.posys.api.application.input.paymentform.PaymentFormRequest;
import br.com.posys.api.domain.model.PaymentForm;

import org.modelmapper.ModelMapper;

import org.springframework.stereotype.Component;

@Component
public class PaymentFormAssembler {
    private final ModelMapper mapper;

    public PaymentFormAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public PaymentForm toDomainObject(PaymentFormRequest request) {
        return mapper.map(request, PaymentForm.class);
    }

    public void copyToDomainObject(PaymentFormRequest request, PaymentForm paymentForm) {
        var paymentFormId = paymentForm.getId().longValue();
        mapper.map(request, paymentForm);
        paymentForm.setId(paymentFormId);
    }
}
