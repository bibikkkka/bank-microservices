package ru.t1.project.service;

import ru.t1.project.dto.ClientDTO;
import ru.t1.project.model.Client;

import java.util.List;
import java.util.Optional;

public interface ClientService {

    Client save(Client client);

    Optional<Client> findById(Long id);

    List<Client> findAll();

    void deleteById(Long id);

    ClientDTO toDTO(Client client);

    Client toEntity(ClientDTO clientDTO);
}
