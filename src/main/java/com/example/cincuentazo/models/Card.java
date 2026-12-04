package com.example.cincuentazo.models;

/**
 * A card of a standard poker deck.
 * <p>
 * Each card has a rank (A, 2 to 10, J, Q, K) and a suit (♥, ♦, ♣, ♠).
 * The rank decides how many points the card adds to the table sum:
 * <ul>
 *     <li>2 to 8 and 10 add their number.</li>
 *     <li>9 adds nothing (0).</li>
 *     <li>J, Q and K take away 10.</li>
 *     <li>A adds 10 if the sum stays at 50 or less, otherwise it adds 1.</li>
 * </ul>
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class Card {

    /** All the possible ranks of a card. */
    public static final String[] RANKS = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

    /** All the possible suits of a card: hearts, diamonds, clubs and spades. */
    public static final String[] SUITS = {"♥", "♦", "♣", "♠"};

    /** Rank of the card, for example "A", "7" or "K". */
    private final String rank;

    /** Suit of the card, for example "♥". */
    private final String suit;

    /**
     * Creates a card.
     *
     * @param rank the rank of the card, it must be one of {@link #RANKS}
     * @param suit the suit of the card, it must be one of {@link #SUITS}
     * @throws IllegalArgumentException if the rank or the suit is not valid
     */
    public Card(String rank, String suit) {
        if (!contains(RANKS, rank)) {
            throw new IllegalArgumentException("Invalid rank: " + rank);
        }
        if (!contains(SUITS, suit)) {
            throw new IllegalArgumentException("Invalid suit: " + suit);
        }
        this.rank = rank;
        this.suit = suit;
    }

    /**
     * Returns the points this card adds to the table sum.
     * <p>
     * The table sum is needed because of the A: it is worth 10 when
     * the sum does not go over 50, and 1 when it does.
     *
     * @param tableSum the current sum of the table
     * @return the points of the card (negative for J, Q and K)
     */
    public int getValue(int tableSum) {
        switch (rank) {
            case "A":
                if (tableSum + 10 <= Game.MAX_SUM) {
                    return 10;
                }
                return 1;
            case "9":
                return 0;
            case "J":
            case "Q":
            case "K":
                return -10;
            default:
                // "2" to "8" and "10": the rank is the number itself
                return Integer.parseInt(rank);
        }
    }

    /**
     * Checks if this card can be played without making the table sum go over 50.
     *
     * @param tableSum the current sum of the table
     * @return {@code true} if the new sum would be 50 or less
     */
    public boolean canBePlayed(int tableSum) {
        return tableSum + getValue(tableSum) <= Game.MAX_SUM;
    }

    /**
     * Tells if the card is an A.
     *
     * @return {@code true} if the rank is "A"
     */
    public boolean isAce() {
        return rank.equals("A");
    }

    /**
     * Tells if the card is red (hearts or diamonds). Used by the view to paint it.
     *
     * @return {@code true} if the suit is ♥ or ♦
     */
    public boolean isRed() {
        return suit.equals("♥") || suit.equals("♦");
    }

    /**
     * Returns the rank of the card.
     *
     * @return the rank, for example "K"
     */
    public String getRank() {
        return rank;
    }

    /**
     * Returns the suit of the card.
     *
     * @return the suit, for example "♠"
     */
    public String getSuit() {
        return suit;
    }

    /**
     * Returns the card as text, for example "10♥".
     *
     * @return the rank followed by the suit
     */
    @Override
    public String toString() {
        return rank + suit;
    }

    /**
     * Checks if a value is inside an array.
     *
     * @param array the array to search in
     * @param value the value to look for
     * @return {@code true} if the value is in the array
     */
    private static boolean contains(String[] array, String value) {
        for (String item : array) {
            if (item.equals(value)) {
                return true;
            }
        }
        return false;
    }
}
