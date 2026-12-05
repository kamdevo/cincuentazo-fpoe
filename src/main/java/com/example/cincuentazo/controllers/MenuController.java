package com.example.cincuentazo.controllers;

import com.example.cincuentazo.views.GameView;
import com.example.cincuentazo.views.MenuView;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;

import java.io.IOException;

/**
 * Controller of the main menu ({@code menu-view.fxml}).
 * <p>
 * The player chooses how many machine players to play against
 * (1, 2 or 3) and then starts the game (HU-1).
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class MenuController {

    /** Option to play against 1 machine. */
    @FXML
    private RadioButton oneRadio;

    /** Option to play against 2 machines. */
    @FXML
    private RadioButton twoRadio;

    /** Option to play against 3 machines. */
    @FXML
    private RadioButton threeRadio;

    /** Button that starts the game. It is disabled until an option is chosen. */
    @FXML
    private Button playButton;

    /**
     * Called when one of the options is chosen: now the game can be started.
     */
    @FXML
    private void onMachinesSelected() {
        playButton.setDisable(false);
    }

    /**
     * Opens a new game window with the chosen number of machines and closes the menu.
     *
     * @throws IOException if one of the windows cannot be loaded
     */
    @FXML
    private void onPlayClicked() throws IOException {
        GameView gameView = new GameView();
        gameView.getController().startGame(getSelectedMachines());
        gameView.show();
        MenuView.getInstance().close();
    }

    /**
     * Returns the number of machine players chosen by the player.
     *
     * @return 1, 2 or 3
     */
    private int getSelectedMachines() {
        if (twoRadio.isSelected()) {
            return 2;
        }
        if (threeRadio.isSelected()) {
            return 3;
        }
        return 1;
    }
}
