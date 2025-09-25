package ru.t1.project.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.t1.project.model.Payment;
import ru.t1.project.repository.PaymentRepository;
import ru.t1.project.service.PaymentService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    @Override
    public Payment save(Payment payment) {
        return paymentRepository.save(payment);
    }

    @Override
    public Optional<Payment> findById(Long id) {
        return paymentRepository.findById(id);
    }

    @Override
    public List<Payment> findAll() {
        return paymentRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        paymentRepository.deleteById(id);
    }
}
