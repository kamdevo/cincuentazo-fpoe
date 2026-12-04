package com.example.cincuentazo.exceptions;

/**
 * Own <b>unchecked</b> exception thrown when someone tries to take a card
 * from a deck that has no cards.
 * <p>
 * It extends {@link RuntimeException}, so it is an unchecked exception:
 * the compiler does not force anyone to catch it. It means a programming
 * error, because the game always refills the deck before it gets empty.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class EmptyDeckException extends RuntimeException {

    /**
     * Creates the exception with a message that explains the problem.
     *
     * @param message the detail message
     */
    public EmptyDeckException(String message) {
        super(message);
    }
}
