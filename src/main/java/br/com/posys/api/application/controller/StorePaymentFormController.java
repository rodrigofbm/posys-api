package br.com.posys.api.application.controller;

import java.util.List;

import br.com.posys.api.openapi.controller.StorePaymentFormControllerOpenApi;
import br.com.posys.api.service.StorePaymentFormService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.dto.paymentform.PaymentFormDTO;
import br.com.posys.api.domain.model.PaymentForm;
import br.com.posys.api.service.StoreService;

@RestController
@RequestMapping("/api/stores/{storeId}/payments-forms")
public class StorePaymentFormController implements StorePaymentFormControllerOpenApi {

    private final DtoAssembler<PaymentForm, PaymentFormDTO> paymentFormDtoAssembler;
    private final StoreService storeService;
    private final StorePaymentFormService service;

    public StorePaymentFormController(
            DtoAssembler<PaymentForm, PaymentFormDTO> paymentFormDtoAssembler,
            StoreService storeService,
            StorePaymentFormService service) {
        this.paymentFormDtoAssembler = paymentFormDtoAssembler;
        this.storeService = storeService;
        this.service = service;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<PaymentFormDTO>> list(@PathVariable Long storeId) {
        var store = storeService.getById(storeId);
        var paymentForms = store.getPaymentForms();
        return ResponseEntity
                .ok(paymentFormDtoAssembler.toCollectionDto(paymentForms, PaymentFormDTO.class));
    }

    @PutMapping("/{paymentFormId}")
    @Override
    public ResponseEntity<?> add(@PathVariable Long storeId, @PathVariable Long paymentFormId) {
        service.addPaymentForm(storeId, paymentFormId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{paymentFormId}")
    @Override
    public ResponseEntity<?> remove(@PathVariable Long storeId, @PathVariable Long paymentFormId) {
        service.removePaymentForm(storeId, paymentFormId);
        return ResponseEntity.noContent().build();
    }
}
