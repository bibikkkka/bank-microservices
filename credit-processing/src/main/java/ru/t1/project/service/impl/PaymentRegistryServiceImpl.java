package ru.t1.project.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.t1.project.model.PaymentRegistry;
import ru.t1.project.repository.PaymentRegistryRepository;
import ru.t1.project.service.PaymentRegistryService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PaymentRegistryServiceImpl implements PaymentRegistryService {

    private final PaymentRegistryRepository paymentRegistryRepository;

    @Override
    public PaymentRegistry save(PaymentRegistry account) {
        return paymentRegistryRepository.save(account);
    }

    @Override
    public Optional<PaymentRegistry> findById(Long id) {
        return paymentRegistryRepository.findById(id);
    }

    @Override
    public List<PaymentRegistry> findAll() {
        return paymentRegistryRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        paymentRegistryRepository.deleteById(id);
    }
}
