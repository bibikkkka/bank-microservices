package ru.t1.project.service;

import ru.t1.project.model.Account;
import ru.t1.project.model.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionService {

    Transaction save(Transaction transaction);

    Optional<Transaction> findById(Long id);

    List<Transaction> findAll();

    void deleteById(Long id);
}
