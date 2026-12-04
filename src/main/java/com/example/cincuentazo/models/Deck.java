package com.example.cincuentazo.models;

import com.example.cincuentazo.exceptions.EmptyDeckException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The face-down deck the players take cards from.
 * <p>
 * The first card of the list is the top of the deck and the last
 * card is the bottom.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class Deck {

    /** Cards of the deck. Index 0 is the top. */
    private final List<Card> cards = new ArrayList<>();

    /**
     * Creates a full deck of 52 cards (13 ranks x 4 suits) and shuffles it.
     */
    public Deck() {
        for (String suit : Card.SUITS) {
            for (String rank : Card.RANKS) {
                cards.add(new Card(rank, suit));
            }
        }
        shuffle();
    }

    /**
     * Mixes the cards in a random order.
     */
    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * Takes the card on top of the deck.
     *
     * @return the card that was on top
     * @throws EmptyDeckException if the deck has no cards
     */
    public Card drawCard() {
        if (cards.isEmpty()) {
            throw new EmptyDeckException("The deck has no cards left");
        }
        return cards.remove(0);
    }

    /**
     * Puts some cards at the bottom of the deck.
     * Used for the cards of an eliminated player and for the cards
     * taken back from the table.
     *
     * @param newCards the cards to add
     */
    public void addCardsToBottom(List<Card> newCards) {
        cards.addAll(newCards);
    }

    /**
     * Tells if the deck has no cards.
     *
     * @return {@code true} if the deck is empty
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    /**
     * Returns how many cards are left in the deck.
     *
     * @return the number of cards
     */
    public int size() {
        return cards.size();
    }
}
