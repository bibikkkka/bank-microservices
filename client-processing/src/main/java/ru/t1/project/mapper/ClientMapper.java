package ru.t1.project.mapper;

import ru.t1.project.dto.ClientDTO;
import ru.t1.project.model.Client;

public interface ClientMapper {

    Client toEntity(ClientDTO clientDto);

    ClientDTO toDto(Client client);
}
