package com.nateProject.flashcards.domain.entities;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "word", nullable = false)
    private String word;

    @Column(name= "definition", nullable = false)
    private String definition;

    // @Enumerated(EnumType.STRING) is a JPA annotation that tells Hibernate how to save a Java enum field in the database: as its name (text) instead of as a number.
    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty", nullable = false)
    private CardDifficulty difficulty;

    @Column(name = "created", nullable = false)
    private LocalDateTime created;

    @Column(name = "updated", nullable = false)
    private LocalDateTime updated;

    /*
    So the empty constructor is for Hibernate, and the full constructor is for you, when you create a card in your own code.
    Java removes the default empty constructor as soon as you write any other constructor, which is why you have to add it back explicitly.
     */
    public Card(){

    }

    public Card(UUID id, String word, String definition, CardDifficulty difficulty, LocalDateTime created, LocalDateTime updated) {
        this.id = id;
        this.updated = updated;
        this.created = created;
        this.difficulty = difficulty;
        this.definition = definition;
        this.word = word;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public CardDifficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(CardDifficulty difficulty) {
        this.difficulty = difficulty;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public LocalDateTime getUpdated() {
        return updated;
    }

    public void setUpdated(LocalDateTime updated) {
        this.updated = updated;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return Objects.equals(id, card.id) && Objects.equals(word, card.word) && Objects.equals(definition, card.definition) && difficulty == card.difficulty && Objects.equals(created, card.created) && Objects.equals(updated, card.updated);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, word, definition, difficulty, created, updated);
    }

    @Override
    public String toString() {
        return "Card{" +
                "id=" + id +
                ", word='" + word + '\'' +
                ", definition='" + definition + '\'' +
                ", difficulty=" + difficulty +
                ", created=" + created +
                ", updated=" + updated +
                '}';
    }
}
