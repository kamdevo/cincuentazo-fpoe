package com.example.cincuentazo.views;

import com.example.cincuentazo.controllers.GameController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Window that contains the game screen.
 * <p>
 * It loads {@code game-view.fxml} and keeps a reference to its controller,
 * so the menu can tell it how many machine players there are.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class GameView extends Stage {

    /** Controller created by the FXML loader for this view. */
    private final GameController controller;

    /**
     * Creates the game window by loading its FXML file.
     *
     * @throws IOException if the FXML file cannot be loaded
     */
    public GameView() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/com/example/cincuentazo/game-view.fxml")
        );
        Parent root = fxmlLoader.load();
        controller = fxmlLoader.getController();

        Scene scene = new Scene(root);

        setTitle("Cincuentazo - Game");
        setScene(scene);
        setResizable(false);
    }

    /**
     * Returns the controller of this view, so other controllers can pass data to it.
     *
     * @return the game controller
     */
    public GameController getController() {
        return controller;
    }
}
