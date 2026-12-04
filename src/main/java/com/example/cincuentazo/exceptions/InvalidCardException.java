package com.example.cincuentazo.exceptions;

/**
 * Own <b>checked</b> exception thrown when a player tries to play a card
 * that makes the table sum go over 50.
 * <p>
 * It extends {@link Exception}, so it is a checked exception: any method
 * that can throw it must declare it with {@code throws}, and the code that
 * calls that method is forced by the compiler to catch it.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class InvalidCardException extends Exception {

    /**
     * Creates the exception with a message that explains why the card cannot be played.
     *
     * @param message the detail message
     */
    public InvalidCardException(String message) {
        super(message);
    }
}
