package com.nateProject.flashcards.mappers.impl;

import com.nateProject.flashcards.domain.dto.CardDto;
import com.nateProject.flashcards.domain.entities.Card;
import com.nateProject.flashcards.mappers.CardMapper;
import org.springframework.stereotype.Component;

@Component
public class CardMapperImpl implements CardMapper {

    @Override
    public Card fromDto(CardDto cardDto){  // data that travels from FE to BE
        return new Card(
                cardDto.id(),
                cardDto.word(),
                cardDto.definition(),
                cardDto.difficulty(),
                null,
                null
        );
    }

    @Override
    public CardDto toDto(Card card) { // data that is stored in the database. not seen by FE
        return new  CardDto(
                card.getId(),
                card.getWord(),
                card.getDefinition(),
                card.getDifficulty()
        );
    }

}
