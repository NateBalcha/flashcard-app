package com.nateProject.flashcards.services;

import com.nateProject.flashcards.domain.entities.Card;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CardService {

    List<Card> listCards();
    Card createCard(Card card);
    Optional<Card> getCard(UUID id);
    Card updateCard(UUID id, Card card);
    void deleteCard(UUID id);


}
