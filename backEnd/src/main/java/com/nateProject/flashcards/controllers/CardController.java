package com.nateProject.flashcards.controllers;

import com.nateProject.flashcards.domain.dto.CardDto;
import com.nateProject.flashcards.domain.entities.Card;
import com.nateProject.flashcards.mappers.CardMapper;
import com.nateProject.flashcards.services.CardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/cards")
public class CardController {
    private final CardService cardService;
    private final CardMapper cardMapper;

    public CardController(CardService cardService, CardMapper cardMapper) {
        this.cardService = cardService;
        this.cardMapper = cardMapper;
    }

    // GET /api/cards
    // Returns every card in the database as a list of CardDtos (JSON array).
    @GetMapping
    public List<CardDto> listCard(){
        return cardService.listCards()          // 1. ask the service for all cards → List<Card> (entities)
                .stream()                       // 2. put them on a conveyor belt
                .map(cardMapper::toDto)         // 3. convert each Card entity into a CardDto
                .toList();                      // 4. collect the DTOs into a new List<CardDto>
    }

    // POST /api/cards
    // Reads the new card from the JSON request body (@RequestBody), converts it to an entity,
    // lets the service validate and save it, then returns the saved card (now with its generated id).
    @PostMapping
    public CardDto createCard(@RequestBody CardDto cardDto){
        Card createCard = cardService.createCard(cardMapper.fromDto(cardDto));
        return cardMapper.toDto(createCard);
    }

    // GET /api/cards/{id}
    // Takes the id from the URL (@PathVariable) and returns that one card.
    // If no card has that id, the Optional is empty and the response is 200 with null (a 404 is a planned feature).
    @GetMapping(path = "/{id}")
    public Optional<CardDto> getCard(@PathVariable UUID id){
        return cardService.getCard(id)
                .map(cardMapper::toDto);
    }

    // PUT /api/cards/{id}
    // Takes the id from the URL and the updated card from the JSON body.
    // The service checks that both ids match, validates the fields, updates the existing card, and saves it.
    // Returns the updated card.
    @PutMapping(path = "/{id}")
    public CardDto updateCard(
            @PathVariable UUID id,
            @RequestBody CardDto cardDto
    ){
        Card updatedCard =  cardService.updateCard(
                id,
                cardMapper.fromDto(cardDto)
        );
        return cardMapper.toDto(updatedCard);
    }

    // DELETE /api/cards/{id}
    // Deletes the card with the id from the URL. Returns no body.
    @DeleteMapping(path= "/{id}")
    public void deleteCard(@PathVariable UUID id){
        cardService.deleteCard(id);
    }

}
