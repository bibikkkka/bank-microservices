package ru.t1.project.service;


import ru.t1.project.model.ProductRegistry;

import java.util.List;
import java.util.Optional;

public interface ProductRegistryService {

    ProductRegistry save(ProductRegistry productRegistry);

    Optional<ProductRegistry> findById(Long id);

    List<ProductRegistry> findAll();

    void deleteById(Long id);
}
