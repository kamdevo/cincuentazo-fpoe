package com.example.cincuentazo.models;

import java.util.ArrayList;
import java.util.List;

/**
 * The table where the cards are played face up, one on top of the other.
 * <p>
 * It keeps the pile of played cards and the current sum. Only the last
 * card of the pile (the top card) is visible.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class Table {

    /** Cards played on the table. The last one is the top card. */
    private final List<Card> playedCards = new ArrayList<>();

    /** Current sum of the table. */
    private int sum = 0;

    /**
     * Places the first card of the game. This card starts the sum.
     * <p>
     * At the start an A is worth 1, so the sum can start at
     * 0 (a 9), 1 (an A) or -10 (a J, Q or K), as the rules say.
     *
     * @param card the first card of the game
     */
    public void placeFirstCard(Card card) {
        playedCards.add(card);
        if (card.isAce()) {
            sum = 1;
        } else {
            sum = card.getValue(0);
        }
    }

    /**
     * Places a card on top of the pile and updates the sum with its value.
     *
     * @param card the card that was played
     */
    public void placeCard(Card card) {
        sum = sum + card.getValue(sum);
        playedCards.add(card);
    }

    /**
     * Returns the card on top of the pile (the last one played).
     *
     * @return the top card
     */
    public Card getTopCard() {
        return playedCards.get(playedCards.size() - 1);
    }

    /**
     * Removes all the cards of the pile except the top one and returns them.
     * It is used to refill the deck when it runs out of cards.
     * The sum of the table does not change.
     *
     * @return the cards that were under the top card
     */
    public List<Card> takeCardsExceptTop() {
        Card topCard = getTopCard();

        List<Card> oldCards = new ArrayList<>(playedCards);
        oldCards.remove(oldCards.size() - 1);

        playedCards.clear();
        playedCards.add(topCard);
        return oldCards;
    }

    /**
     * Returns the current sum of the table.
     *
     * @return the sum
     */
    public int getSum() {
        return sum;
    }
}
