package ru.t1.project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.t1.project.dto.ClientDTO;
import ru.t1.project.service.ClientService;


@RestController
@RequestMapping("/rest/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping("/all")
    public ResponseEntity<Iterable<ClientDTO>> getAllClients() {
        if (clientService.findAll().isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            Iterable<ClientDTO> clientDTOS = clientService.findAll().stream().map(clientService::toDTO).toList();
            return ResponseEntity.ok(clientDTOS);
        }
    }
}
