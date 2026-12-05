package com.example.cincuentazo.models;

import com.example.cincuentazo.exceptions.EmptyDeckException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Deck}: taking cards and adding cards to the bottom.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
class DeckTest {

    /**
     * A new deck has the 52 cards of a poker deck.
     */
    @Test
    void newDeckHas52Cards() {
        Deck deck = new Deck();
        assertEquals(52, deck.size());
    }

    /**
     * Taking a card removes it from the deck.
     */
    @Test
    void drawCardRemovesOneCard() {
        Deck deck = new Deck();
        Card card = deck.drawCard();
        assertNotNull(card);
        assertEquals(51, deck.size());
    }

    /**
     * Cards added to the bottom are in the deck again.
     */
    @Test
    void addCardsToBottomPutsThemBack() {
        Deck deck = new Deck();
        List<Card> cards = new ArrayList<>();
        cards.add(deck.drawCard());
        cards.add(deck.drawCard());

        deck.addCardsToBottom(cards);
        assertEquals(52, deck.size());
    }

    /**
     * Taking a card from an empty deck throws the own unchecked exception.
     */
    @Test
    void emptyDeckThrowsException() {
        Deck deck = new Deck();
        for (int i = 0; i < 52; i++) {
            deck.drawCard();
        }
        assertTrue(deck.isEmpty());
        assertThrows(EmptyDeckException.class, () -> deck.drawCard());
    }
}
