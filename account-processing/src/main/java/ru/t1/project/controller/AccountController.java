package ru.t1.project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.t1.project.model.Account;
import ru.t1.project.service.AccountService;

@RestController
@RequestMapping("/rest/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/all")
    public ResponseEntity<Iterable<Account>> getAllClients() {
        if (accountService.findAll().isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            Iterable<Account> accounts = accountService.findAll();
            return ResponseEntity.ok(accounts);
        }
    }

}
