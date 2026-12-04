package com.example.cincuentazo.threads;

import javafx.application.Platform;
import javafx.scene.control.Label;

/**
 * Thread that counts how long the game has been running and shows it
 * in a label with the format "Time: mm:ss".
 * <p>
 * Every second it wakes up, adds one second and sends the new text to
 * the JavaFX thread with {@link Platform#runLater(Runnable)}.
 * It runs until {@link #stopTimer()} is called.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class GameTimerThread extends Thread {

    /** Label of the game screen where the time is shown. */
    private final Label timeLabel;

    /** Seconds since the game started. */
    private int seconds = 0;

    /**
     * Creates the timer. It does not start counting until {@link #start()} is called.
     *
     * @param timeLabel the label where the time is shown
     */
    public GameTimerThread(Label timeLabel) {
        this.timeLabel = timeLabel;
        // A daemon thread does not keep the program open when the window is closed
        setDaemon(true);
    }

    /**
     * Code that runs in the new thread when {@link #start()} is called:
     * every second it updates the time shown in the label.
     */
    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // stopTimer() was called while sleeping
                return;
            }
            seconds++;
            String text = "Time: " + formatTime(seconds);
            Platform.runLater(() -> timeLabel.setText(text));
        }
    }

    /**
     * Stops the timer. The thread wakes up from its sleep and ends.
     */
    public void stopTimer() {
        interrupt();
    }

    /**
     * Turns a number of seconds into the format mm:ss, for example 75 into "01:15".
     *
     * @param totalSeconds the seconds to format
     * @return the formatted time
     */
    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int secs = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }
}
