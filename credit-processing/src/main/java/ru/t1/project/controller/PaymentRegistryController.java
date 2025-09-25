package ru.t1.project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.t1.project.model.PaymentRegistry;
import ru.t1.project.service.PaymentRegistryService;

@RestController
@RequestMapping("/rest/payment_registry")
@RequiredArgsConstructor
public class PaymentRegistryController {

    private final PaymentRegistryService paymentRegistryService;

    @GetMapping("/all")
    public ResponseEntity<Iterable<PaymentRegistry>> getAllPaymentsRegistries() { // TODO: переписать на DTO
        if (paymentRegistryService.findAll().isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            Iterable<PaymentRegistry> paymentRegistries = paymentRegistryService.findAll();
            return ResponseEntity.ok(paymentRegistries);
        }
    }
}
