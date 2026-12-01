package com.nateProject.flashcards.domain.dto;

import com.nateProject.flashcards.domain.entities.CardDifficulty;

import java.util.UUID;

public record CardDto(
        UUID id,
        String word,
        String definition,
        CardDifficulty difficulty
) {
}
