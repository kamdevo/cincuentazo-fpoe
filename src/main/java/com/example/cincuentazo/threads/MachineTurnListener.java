package com.example.cincuentazo.threads;

import com.example.cincuentazo.models.Player;

/**
 * Object that is told by a {@link MachinePlayerThread} when the machine
 * player has to play a card and when it has to take a card from the deck.
 * <p>
 * The game controller implements this interface. This way the thread does
 * not need to know the controller, it only knows that someone is listening.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public interface MachineTurnListener {

    /**
     * Called when the machine player has finished "thinking" and must play a card.
     * It always runs on the JavaFX thread.
     *
     * @param machine the machine player that has the turn
     */
    void onMachinePlay(Player machine);

    /**
     * Called when the machine player must take a card from the deck,
     * which also ends its turn. It always runs on the JavaFX thread.
     *
     * @param machine the machine player that has the turn
     */
    void onMachineDraw(Player machine);
}
