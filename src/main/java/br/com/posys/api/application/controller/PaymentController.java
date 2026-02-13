package br.com.posys.api.application.controller;

import br.com.posys.api.application.input.payment.MercadoPagoPaymentRequest;
import br.com.posys.api.service.PaymentOrderService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentOrderService paymentOrderService;

    public PaymentController(PaymentOrderService paymentOrderService) {
        this.paymentOrderService = paymentOrderService;
    }

    @PostMapping
    public ResponseEntity<?> listAll(@RequestBody MercadoPagoPaymentRequest request) {
        paymentOrderService.processWebHook(request);
        return ResponseEntity.ok().build();
    }
}
