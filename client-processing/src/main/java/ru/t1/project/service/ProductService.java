package ru.t1.project.service;

import ru.t1.project.dto.ProductDTO;
import ru.t1.project.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    Product save(Product product);

    Optional<Product> findById(Long id);

    List<Product> findAll();

    void deleteById(Long id);
}
