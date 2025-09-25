package ru.t1.project.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.t1.project.model.PaymentRegistry;
import ru.t1.project.model.ProductRegistry;
import ru.t1.project.repository.ProductRegistryRepository;
import ru.t1.project.service.PaymentRegistryService;
import ru.t1.project.service.ProductRegistryService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductRegistryServiceImpl implements ProductRegistryService {

    private final ProductRegistryRepository productRegistryRepository;

    @Override
    public ProductRegistry save(ProductRegistry productRegistry) {
        return productRegistryRepository.save(productRegistry);
    }

    @Override
    public Optional<ProductRegistry> findById(Long id) {
        return productRegistryRepository.findById(id);
    }

    @Override
    public List<ProductRegistry> findAll() {
        return productRegistryRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        productRegistryRepository.deleteById(id);
    }
}
