package com.example.cincuentazo.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * A player of the game. It can be the human player or a machine player.
 * <p>
 * Each player has a hand of cards and can be eliminated when none of
 * the cards in the hand can be played.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class Player {

    /** Used by the machine players to pick a card. */
    private static final Random random = new Random();

    /** Name shown in the screen, for example "You" or "Machine 1". */
    private final String name;

    /** {@code true} if this player is controlled by the computer. */
    private final boolean machine;

    /** Cards in the hand of the player. */
    private final List<Card> hand = new ArrayList<>();

    /** {@code true} when the player is out of the game. */
    private boolean eliminated = false;

    /**
     * Creates a player with an empty hand.
     *
     * @param name    the name of the player
     * @param machine {@code true} for a machine player, {@code false} for the human
     */
    public Player(String name, boolean machine) {
        this.name = name;
        this.machine = machine;
    }

    /**
     * Adds a card to the hand.
     *
     * @param card the card to add
     */
    public void addCard(Card card) {
        hand.add(card);
    }

    /**
     * Removes a card from the hand.
     *
     * @param card the card to remove
     */
    public void removeCard(Card card) {
        hand.remove(card);
    }

    /**
     * Returns the cards of the hand that can be played without
     * making the table sum go over 50.
     *
     * @param tableSum the current sum of the table
     * @return the playable cards (empty if there are none)
     */
    public List<Card> getPlayableCards(int tableSum) {
        List<Card> playable = new ArrayList<>();
        for (Card card : hand) {
            if (card.canBePlayed(tableSum)) {
                playable.add(card);
            }
        }
        return playable;
    }

    /**
     * Tells if the player has at least one card that can be played.
     * When it is {@code false} the player must be eliminated.
     *
     * @param tableSum the current sum of the table
     * @return {@code true} if there is a playable card
     */
    public boolean hasPlayableCard(int tableSum) {
        return !getPlayableCards(tableSum).isEmpty();
    }

    /**
     * Chooses a card to play. It is used by the machine players:
     * it picks a random card from the ones that can be played.
     *
     * @param tableSum the current sum of the table
     * @return the chosen card, or {@code null} if no card can be played
     */
    public Card chooseCard(int tableSum) {
        List<Card> playable = getPlayableCards(tableSum);
        if (playable.isEmpty()) {
            return null;
        }
        return playable.get(random.nextInt(playable.size()));
    }

    /**
     * Removes all the cards from the hand and returns them.
     * Used when the player is eliminated.
     *
     * @return the cards the player had
     */
    public List<Card> giveUpCards() {
        List<Card> cards = new ArrayList<>(hand);
        hand.clear();
        return cards;
    }

    /**
     * Returns the name of the player.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Tells if this is a machine player.
     *
     * @return {@code true} for a machine player
     */
    public boolean isMachine() {
        return machine;
    }

    /**
     * Returns the cards in the hand.
     *
     * @return the hand
     */
    public List<Card> getHand() {
        return hand;
    }

    /**
     * Tells if the player is out of the game.
     *
     * @return {@code true} if the player was eliminated
     */
    public boolean isEliminated() {
        return eliminated;
    }

    /**
     * Marks the player as eliminated or not.
     *
     * @param eliminated the new state
     */
    public void setEliminated(boolean eliminated) {
        this.eliminated = eliminated;
    }
}
