package ru.t1.project.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.t1.project.dto.ClientDTO;
import ru.t1.project.model.Client;
import ru.t1.project.model.enums.DocumentType;
import ru.t1.project.repository.ClientRepository;
import ru.t1.project.service.ClientService;
import ru.t1.project.service.UserService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final UserService userService;

    @Override
    public Client save(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return clientRepository.findById(id);
    }

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public ClientDTO toDTO(Client client) {
        if (client == null) return null;
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setClientId(client.getClientId());
        dto.setUserId(client.getUser() != null ? client.getUser().getId() : null);
        dto.setFirstName(client.getFirstName());
        dto.setMiddleName(client.getMiddleName());
        dto.setLastName(client.getLastName());
        dto.setDateOfBirth(client.getDateOfBirth());
        dto.setDocumentType(client.getDocumentType() != null ? client.getDocumentType().name() : null);
        dto.setDocumentId(client.getDocumentId());
        dto.setDocumentPrefix(client.getDocumentPrefix());
        dto.setDocumentSuffix(client.getDocumentSuffix());
        return dto;
    }

    public Client toEntity(ClientDTO dto) {
        if (dto == null) return null;
        Client client = new Client();
        client.setId(dto.getId());
        client.setClientId(dto.getClientId());
        client.setUser(dto.getUserId() != null ? userService.findById(dto.getUserId()).orElse(null) : null);
        client.setFirstName(dto.getFirstName());
        client.setMiddleName(dto.getMiddleName());
        client.setLastName(dto.getLastName());
        client.setDateOfBirth(dto.getDateOfBirth());
        client.setDocumentType(dto.getDocumentType() != null ? DocumentType.valueOf(dto.getDocumentType()) : null);
        client.setDocumentId(dto.getDocumentId());
        client.setDocumentPrefix(dto.getDocumentPrefix());
        client.setDocumentSuffix(dto.getDocumentSuffix());
        return client;
    }

    @Override
    public void deleteById(Long id) {
        clientRepository.deleteById(id);
    }
}
