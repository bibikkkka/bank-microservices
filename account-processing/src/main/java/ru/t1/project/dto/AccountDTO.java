package ru.t1.project.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AccountDTO {

    private Long id;
    private Long clientId;
    private BigDecimal balance;
    private Boolean cardExist;

}
