package com.nateProject.flashcards.mappers;

import com.nateProject.flashcards.domain.dto.CardDto;
import com.nateProject.flashcards.domain.entities.Card;

public interface CardMapper {

    Card fromDto(CardDto cardDto); // JSON in  → entity

    CardDto toDto(Card card); // entity   → JSON out
}
