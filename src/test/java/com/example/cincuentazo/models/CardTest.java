package com.example.cincuentazo.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Card}: the value of each card and when it can be played.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
class CardTest {

    /**
     * Cards from 2 to 8 and the 10 add their number.
     */
    @Test
    void numberCardsAddTheirNumber() {
        assertEquals(2, new Card("2", "♥").getValue(0));
        assertEquals(7, new Card("7", "♣").getValue(0));
        assertEquals(10, new Card("10", "♠").getValue(0));
    }

    /**
     * The 9 adds nothing.
     */
    @Test
    void nineAddsZero() {
        assertEquals(0, new Card("9", "♦").getValue(20));
    }

    /**
     * J, Q and K take away 10.
     */
    @Test
    void figuresTakeAwayTen() {
        assertEquals(-10, new Card("J", "♥").getValue(30));
        assertEquals(-10, new Card("Q", "♥").getValue(30));
        assertEquals(-10, new Card("K", "♥").getValue(30));
    }

    /**
     * The A is worth 10 when the sum does not go over 50, and 1 when it does.
     */
    @Test
    void aceIsTenOrOne() {
        Card ace = new Card("A", "♠");
        assertEquals(10, ace.getValue(40));
        assertEquals(1, ace.getValue(45));
    }

    /**
     * A card can be played only if the new sum is 50 or less.
     */
    @Test
    void cardCanBePlayedOnlyUpToFifty() {
        Card five = new Card("5", "♣");
        assertTrue(five.canBePlayed(45));
        assertFalse(five.canBePlayed(46));
    }

    /**
     * A card with a rank that does not exist cannot be created.
     */
    @Test
    void invalidRankThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Card("1", "♥"));
    }
}
