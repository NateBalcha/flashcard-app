package com.nateProject.flashcards.services.impl;

import com.nateProject.flashcards.domain.entities.Card;
import com.nateProject.flashcards.domain.entities.CardDifficulty;
import com.nateProject.flashcards.repositories.CardRepository;
import com.nateProject.flashcards.services.CardService;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class CardServiceImpl implements CardService {

    // CardRepository is the only part of your app that can talk to the database.
    // CardServiceImpl decides what should happen, but it can't read or save anything itself,
    // so it hands that work to the repository.
    private final CardRepository cardRepository; // its private so it can only be used here

    // Spring calls this once at startup and passes in the CardRepository bean (dependency injection).
    // It's saved in the field above so every method in this class can use it to reach the database.
    public CardServiceImpl(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }


    @Override
    public List<Card> listCards() {
        return cardRepository.findAll();
    }

    @Override
    public Card createCard(Card card) {
        if(null != card.getId()) {
            throw new IllegalArgumentException("Card already has an ID");
        }
        if(card.getWord() == null || card.getWord().isBlank()){
            throw new IllegalArgumentException("Card term cannot be empty");
        }
        if(card.getDefinition() == null || card.getDefinition().isBlank()){
            throw new IllegalArgumentException("Card definition cannot be empty");
        }

        CardDifficulty cardDifficulty = Optional.ofNullable(card.getDifficulty())
                .orElse(CardDifficulty.MEDIUM);

        LocalDateTime now = LocalDateTime.now();

        Card cardToSave = new Card(
                null,
                card.getWord(),
                card.getDefinition(),
                cardDifficulty,
                now,
                now
        );

        return cardRepository.save(cardToSave);
    }

    @Override
    public Optional<Card> getCard(UUID id) {
        return cardRepository.findById(id);
    }

    @Override
    public Card updateCard(UUID id, Card card) {
        if(null == card.getId()) {
            throw new IllegalArgumentException("Card id is required");
        }
        if(!Objects.equals(id, card.getId())) {
            throw new IllegalArgumentException("Card id does not match");
        }

        if(card.getWord() == null || card.getWord().isBlank()){
            throw new IllegalArgumentException("Card term cannot be empty");
        }
        if(card.getDefinition() == null || card.getDefinition().isBlank()){
            throw new IllegalArgumentException("Card definition cannot be empty");
        }
        if(null == card.getDifficulty()){
            throw new IllegalArgumentException("Card difficulty cannot be empty");
        }

        Card cardToChange = cardRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Card not found"));

//        CardDifficulty difficulty = Optional.ofNullable(card.getDifficulty())
//                .orElse(cardToChange.getDifficulty());

        cardToChange.setWord(card.getWord());
        cardToChange.setDefinition(card.getDefinition());
        cardToChange.setDifficulty(card.getDifficulty());
        cardToChange.setUpdated(LocalDateTime.now());

        return cardRepository.save(cardToChange);
    }

    @Override
    public void deleteCard(UUID id) {
        cardRepository.deleteById(id);
    }
}
