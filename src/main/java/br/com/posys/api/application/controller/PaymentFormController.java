package br.com.posys.api.application.controller;

import java.net.URI;
import java.util.List;

import br.com.posys.api.domain.model.PaymentForm;
import jakarta.validation.Valid;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.dto.paymentform.PaymentFormDTO;
import br.com.posys.api.application.input.paymentform.PaymentFormRequest;
import br.com.posys.api.service.PaymentFormService;
import br.com.posys.api.openapi.controller.PaymentFormControllerOpenApi;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.posys.api.application.assembler.paymentform.PaymentFormAssembler;

@RestController
@RequestMapping("/api/payments-forms")
public class PaymentFormController implements PaymentFormControllerOpenApi {
    private final PaymentFormService service;
    private final PaymentFormAssembler paymentFormAssembler;
    private final DtoAssembler<PaymentForm, PaymentFormDTO> paymentFormDtoAssembler;

    public PaymentFormController(PaymentFormService service, PaymentFormAssembler paymentFormAssembler,
            DtoAssembler<PaymentForm, PaymentFormDTO> paymentFormDtoAssembler) {
        this.service = service;
        this.paymentFormAssembler = paymentFormAssembler;
        this.paymentFormDtoAssembler = paymentFormDtoAssembler;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<PaymentFormDTO>> list() {
        return ResponseEntity.ok(paymentFormDtoAssembler.toCollectionDto(service.list(), PaymentFormDTO.class));
    }  

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<PaymentFormDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentFormDtoAssembler.toModel(service.getById(id), PaymentFormDTO.class));
    }

    @PostMapping
    @Override
    public ResponseEntity<?> save(@RequestBody @Valid PaymentFormRequest request) {
        var body = service.save(paymentFormAssembler.toDomainObject(request));
        var location = URI.create(String.format("/api/payments-forms/%s", body.getId()));
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<PaymentFormDTO> update(@PathVariable Long id, @RequestBody @Valid PaymentFormRequest request) {
        var entity = service.getById(id);
        paymentFormAssembler.copyToDomainObject(request, entity);
        return ResponseEntity.ok(paymentFormDtoAssembler.toModel(service.update(entity), PaymentFormDTO.class));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
