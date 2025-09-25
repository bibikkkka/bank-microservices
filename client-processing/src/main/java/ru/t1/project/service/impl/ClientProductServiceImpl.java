package ru.t1.project.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.t1.project.model.ClientProduct;
import ru.t1.project.repository.ClientProductRepository;
import ru.t1.project.service.ClientProductService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ClientProductServiceImpl  implements ClientProductService {

    private final ClientProductRepository clientProductRepository;

    @Override
    public ClientProduct save(ClientProduct clientProduct) {
        return clientProductRepository.save(clientProduct);
    }

    @Override
    public Optional<ClientProduct> findById(Long id) {
        return clientProductRepository.findById(id);
    }

    @Override
    public List<ClientProduct> findAll() {
        return clientProductRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        clientProductRepository.deleteById(id);
    }
}
