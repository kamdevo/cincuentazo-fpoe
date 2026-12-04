package com.example.cincuentazo.models;

import com.example.cincuentazo.exceptions.InvalidCardException;

import java.util.ArrayList;
import java.util.List;

/**
 * Main class of the model. It joins the deck, the table and the players
 * and applies the rules of Cincuentazo.
 * <p>
 * It does not know anything about the screen: the controller calls its
 * methods and then shows the result.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class Game {

    /** The table sum can never go over this number. */
    public static final int MAX_SUM = 50;

    /** Number of cards every player has in the hand. */
    public static final int HAND_SIZE = 4;

    /** Deck the players take cards from. */
    private final Deck deck = new Deck();

    /** Table where the cards are played. */
    private final Table table = new Table();

    /** All the players. Index 0 is always the human player. */
    private final List<Player> players = new ArrayList<>();

    /** Index (in {@link #players}) of the player who has the turn. */
    private int currentIndex = 0;

    /**
     * Prepares a new game: creates the players, gives 4 cards to each one
     * and places the first card on the table. The human player starts.
     *
     * @param machinePlayers how many machine players there are (1, 2 or 3)
     * @throws IllegalArgumentException if the number is not 1, 2 or 3
     */
    public Game(int machinePlayers) {
        if (machinePlayers < 1 || machinePlayers > 3) {
            throw new IllegalArgumentException("There must be 1, 2 or 3 machine players");
        }

        players.add(new Player("You", false));
        for (int i = 1; i <= machinePlayers; i++) {
            players.add(new Player("Machine " + i, true));
        }

        // Every player receives 4 cards, one at a time
        for (int i = 0; i < HAND_SIZE; i++) {
            for (Player player : players) {
                player.addCard(deck.drawCard());
            }
        }

        table.placeFirstCard(deck.drawCard());
    }

    /**
     * Plays a card: takes it out of the player's hand and puts it on the table.
     *
     * @param player the player who plays
     * @param card   the card to play
     * @throws InvalidCardException if the card makes the table sum go over 50
     */
    public void playCard(Player player, Card card) throws InvalidCardException {
        if (!card.canBePlayed(table.getSum())) {
            throw new InvalidCardException("The card " + card + " makes the sum go over " + MAX_SUM);
        }
        player.removeCard(card);
        table.placeCard(card);
    }

    /**
     * The player takes the top card of the deck. If the deck is empty,
     * it is refilled first with the cards of the table.
     *
     * @param player the player who takes the card
     * @return the card taken
     */
    public Card drawCard(Player player) {
        if (deck.isEmpty()) {
            refillDeck();
        }
        Card card = deck.drawCard();
        player.addCard(card);
        return card;
    }

    /**
     * Takes all the table cards except the last one played, shuffles them
     * and puts them in the deck. The table sum does not change.
     */
    private void refillDeck() {
        deck.addCardsToBottom(table.takeCardsExceptTop());
        deck.shuffle();
    }

    /**
     * Eliminates a player and sends their cards to the bottom of the deck.
     *
     * @param player the player to eliminate
     */
    public void eliminatePlayer(Player player) {
        player.setEliminated(true);
        deck.addCardsToBottom(player.giveUpCards());
    }

    /**
     * Gives the turn to the next player that is still in the game.
     * Eliminated players are skipped.
     */
    public void nextTurn() {
        do {
            currentIndex = (currentIndex + 1) % players.size();
        } while (players.get(currentIndex).isEliminated());
    }

    /**
     * Tells if the game is over, that is, if only one player is left.
     *
     * @return {@code true} if only one player is still in the game
     */
    public boolean isGameOver() {
        int playersLeft = 0;
        for (Player player : players) {
            if (!player.isEliminated()) {
                playersLeft++;
            }
        }
        return playersLeft == 1;
    }

    /**
     * Returns the winner: the only player that was not eliminated.
     *
     * @return the winner, or {@code null} if the game is not over yet
     */
    public Player getWinner() {
        if (!isGameOver()) {
            return null;
        }
        for (Player player : players) {
            if (!player.isEliminated()) {
                return player;
            }
        }
        return null;
    }

    /**
     * Returns the player who has the turn.
     *
     * @return the current player
     */
    public Player getCurrentPlayer() {
        return players.get(currentIndex);
    }

    /**
     * Returns the human player (always the first one).
     *
     * @return the human player
     */
    public Player getHumanPlayer() {
        return players.get(0);
    }

    /**
     * Returns all the players, including the eliminated ones.
     *
     * @return the list of players
     */
    public List<Player> getPlayers() {
        return players;
    }

    /**
     * Returns the current sum of the table.
     *
     * @return the table sum
     */
    public int getTableSum() {
        return table.getSum();
    }

    /**
     * Returns the card on top of the table.
     *
     * @return the last card played
     */
    public Card getTopCard() {
        return table.getTopCard();
    }

    /**
     * Returns how many cards are left in the deck.
     *
     * @return the deck size
     */
    public int getDeckSize() {
        return deck.size();
    }
}
