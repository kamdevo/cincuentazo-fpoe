package com.example.cincuentazo.models;

import com.example.cincuentazo.exceptions.InvalidCardException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Game}: preparing the game, playing cards,
 * eliminating players and finding the winner.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
class GameTest {

    /**
     * Every player starts with 4 cards, one card goes to the table
     * and the rest stay in the deck. The human starts.
     */
    @Test
    void newGameDealsFourCardsToEachPlayer() {
        Game game = new Game(3);

        assertEquals(4, game.getPlayers().size());
        for (Player player : game.getPlayers()) {
            assertEquals(4, player.getHand().size());
        }
        // 52 cards - 16 in the hands - 1 on the table
        assertEquals(35, game.getDeckSize());
        assertEquals(game.getHumanPlayer(), game.getCurrentPlayer());
    }

    /**
     * Only 1, 2 or 3 machine players are allowed.
     */
    @Test
    void wrongNumberOfMachinesThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Game(0));
        assertThrows(IllegalArgumentException.class, () -> new Game(4));
    }

    /**
     * Playing a valid card moves it from the hand to the table and updates the sum.
     *
     * @throws InvalidCardException if the card cannot be played (it should not happen)
     */
    @Test
    void playCardUpdatesTheSum() throws InvalidCardException {
        Game game = new Game(1);
        Player human = game.getHumanPlayer();
        Card nine = new Card("9", "♥");
        human.addCard(nine);
        int sumBefore = game.getTableSum();

        game.playCard(human, nine);

        assertEquals(sumBefore, game.getTableSum());
        assertEquals(nine, game.getTopCard());
        assertFalse(human.getHand().contains(nine));
    }

    /**
     * Playing a card that makes the sum go over 50 throws the own checked exception.
     *
     * @throws InvalidCardException if one of the first cards cannot be played (it should not happen)
     */
    @Test
    void cardOverFiftyThrowsException() throws InvalidCardException {
        Game game = new Game(1);
        Player human = game.getHumanPlayer();

        // Play tens until another ten does not fit
        while (game.getTableSum() + 10 <= Game.MAX_SUM) {
            Card ten = new Card("10", "♣");
            human.addCard(ten);
            game.playCard(human, ten);
        }

        Card ten = new Card("10", "♦");
        human.addCard(ten);
        assertThrows(InvalidCardException.class, () -> game.playCard(human, ten));
    }

    /**
     * An eliminated player gives the cards to the deck and the
     * last player in the game is the winner.
     */
    @Test
    void lastPlayerLeftWins() {
        Game game = new Game(1);
        Player human = game.getHumanPlayer();
        Player machine = game.getPlayers().get(1);
        int deckBefore = game.getDeckSize();

        assertFalse(game.isGameOver());
        game.eliminatePlayer(human);

        assertTrue(human.isEliminated());
        assertEquals(0, human.getHand().size());
        assertEquals(deckBefore + 4, game.getDeckSize());
        assertTrue(game.isGameOver());
        assertEquals(machine, game.getWinner());
    }

    /**
     * The turn skips the players that were eliminated.
     */
    @Test
    void nextTurnSkipsEliminatedPlayers() {
        Game game = new Game(2);
        Player machine1 = game.getPlayers().get(1);
        Player machine2 = game.getPlayers().get(2);

        game.eliminatePlayer(machine1);
        game.nextTurn();

        assertEquals(machine2, game.getCurrentPlayer());
    }
}
