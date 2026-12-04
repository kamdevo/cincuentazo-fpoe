package com.example.cincuentazo.threads;

import com.example.cincuentazo.models.Player;
import javafx.application.Platform;

import java.util.Random;

/**
 * Thread that plays the turn of a machine player.
 * <p>
 * The machine waits between 2 and 4 seconds before playing a card, and
 * again between 2 and 4 seconds before taking a card from the deck.
 * The waiting happens in this thread, so the window does not freeze.
 * <p>
 * Only the JavaFX thread can change the screen, so the actions are
 * sent to it with {@link Platform#runLater(Runnable)}.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class MachinePlayerThread extends Thread {

    /** Shortest time the machine waits, in milliseconds. */
    private static final int MIN_DELAY = 2000;

    /** Longest time the machine waits, in milliseconds. */
    private static final int MAX_DELAY = 4000;

    /** Used to pick a random waiting time. */
    private static final Random random = new Random();

    /** The machine player whose turn is played by this thread. */
    private final Player machine;

    /** Object that does the real play and draw (the game controller). */
    private final MachineTurnListener listener;

    /**
     * Creates the thread. It does not start until {@link #start()} is called.
     *
     * @param machine  the machine player that has the turn
     * @param listener the object that is told when to play and when to draw
     */
    public MachinePlayerThread(Player machine, MachineTurnListener listener) {
        this.machine = machine;
        this.listener = listener;
        // A daemon thread does not keep the program open when the window is closed
        setDaemon(true);
    }

    /**
     * Code that runs in the new thread when {@link #start()} is called:
     * wait, play a card, wait, take a card.
     */
    @Override
    public void run() {
        try {
            Thread.sleep(randomDelay());
            Platform.runLater(() -> listener.onMachinePlay(machine));

            Thread.sleep(randomDelay());
            Platform.runLater(() -> listener.onMachineDraw(machine));
        } catch (InterruptedException e) {
            // Thread.sleep forces us to catch this exception. It only happens
            // if another thread interrupts this one, so the turn is cancelled
        }
    }

    /**
     * Returns a random time between 2 and 4 seconds.
     *
     * @return the time in milliseconds
     */
    private int randomDelay() {
        return MIN_DELAY + random.nextInt(MAX_DELAY - MIN_DELAY + 1);
    }
}
