package ru.t1.project.service;

import ru.t1.project.model.PaymentRegistry;

import java.util.List;
import java.util.Optional;

public interface PaymentRegistryService {

    PaymentRegistry save(PaymentRegistry account);

    Optional<PaymentRegistry> findById(Long id);

    List<PaymentRegistry> findAll();

    void deleteById(Long id);
}
