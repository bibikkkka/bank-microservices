package ru.t1.project.service;

import ru.t1.project.model.Account;
import ru.t1.project.model.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentService {

    Payment save(Payment payment);

    Optional<Payment> findById(Long id);

    List<Payment> findAll();

    void deleteById(Long id);
}
