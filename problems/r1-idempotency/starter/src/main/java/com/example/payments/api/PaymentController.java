package com.example.payments.api;

import com.example.payments.domain.Payment;
import com.example.payments.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Payment charge(@RequestHeader("X-Tenant-Id") String tenantId,
                          @RequestHeader(value = "Idempotency-Key", required = false) String idempotencyKey,
                          @RequestBody PaymentRequest request) {
        return service.charge(tenantId, request.orderId(), idempotencyKey, request.amount());
    }
}
