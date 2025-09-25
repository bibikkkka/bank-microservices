package ru.t1.project.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ClientDTO {

    private Long id;
    private Long clientId;
    private Long userId;
    private String firstName;
    private String middleName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String documentType;
    private Long documentId;
    private String documentPrefix;
    private String documentSuffix;
}
