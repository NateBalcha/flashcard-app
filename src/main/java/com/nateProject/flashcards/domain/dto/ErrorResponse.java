package com.nateProject.flashcards.domain.dto;

public record ErrorResponse(
        int status,
        String message,
        String details
) {
}
