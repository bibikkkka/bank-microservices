package ru.t1.project.service;

import ru.t1.project.model.Account;

import java.util.List;
import java.util.Optional;

public interface AccountService {

    Account save(Account account);

    Optional<Account> findById(Long id);

    List<Account> findAll();

    void deleteById(Long id);
}
