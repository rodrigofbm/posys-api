package br.com.posys.api.application.controller;

import br.com.posys.api.service.PaymentOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@PreAuthorize("hasRole('RUN_JOBS')")
public class JobController {
    private final PaymentOrderService paymentOrderService;

    public JobController(PaymentOrderService paymentOrderService) {
        this.paymentOrderService = paymentOrderService;
    }

    @PostMapping("verifyPayments")
    public ResponseEntity<?> save() {
        paymentOrderService.updateNotPaidStatusByPaymentIdAndCreatedDate();
        return ResponseEntity.ok().build();
    }
}
