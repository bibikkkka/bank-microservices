package ru.t1.project.service;

import ru.t1.project.model.Account;
import ru.t1.project.model.Card;

import java.util.List;
import java.util.Optional;

public interface CardService {

    Card save(Card card);

    Optional<Card> findById(Long id);

    List<Card> findAll();

    void deleteById(Long id);
}
