package ru.t1.project.service;

import ru.t1.project.model.ClientProduct;

import java.util.List;
import java.util.Optional;

public interface ClientProductService {

    ClientProduct save(ClientProduct clientProduct);

    Optional<ClientProduct> findById(Long id);

    List<ClientProduct> findAll();

    void deleteById(Long id);
}
