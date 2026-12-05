package com.example.cincuentazo.controllers;

import com.example.cincuentazo.exceptions.InvalidCardException;
import com.example.cincuentazo.models.Card;
import com.example.cincuentazo.models.Game;
import com.example.cincuentazo.models.Player;
import com.example.cincuentazo.threads.GameTimerThread;
import com.example.cincuentazo.threads.MachinePlayerThread;
import com.example.cincuentazo.threads.MachineTurnListener;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Controller of the game screen ({@code game-view.fxml}).
 * <p>
 * It connects the model, the view and the threads:
 * <ul>
 *     <li>The human plays by clicking a card of the hand and then the deck.</li>
 *     <li>The machines play with a {@link MachinePlayerThread}, which calls
 *     {@link #onMachinePlay(Player)} and {@link #onMachineDraw(Player)}.</li>
 *     <li>A {@link GameTimerThread} shows the game time.</li>
 * </ul>
 * After every change the screen is drawn again with {@link #updateView()}.
 *
 * @author Juan Camilo Morales
 * @author Nicolas Palacios
 * @author Juan Camilo Pinzon
 * @version 1.0
 */
public class GameController implements MachineTurnListener {

    /** Shows whose turn it is. */
    @FXML
    private Label turnLabel;

    /** Shows the game time. It is updated by the {@link GameTimerThread}. */
    @FXML
    private Label timeLabel;

    /** Box where the machine players are drawn. */
    @FXML
    private HBox machinesBox;

    /** The deck (face down). It shows how many cards are left. */
    @FXML
    private Label deckLabel;

    /** The card on top of the table. */
    @FXML
    private Label topCardLabel;

    /** The table sum. */
    @FXML
    private Label sumLabel;

    /** Instructions and errors for the human player. */
    @FXML
    private Label messageLabel;

    /** Title above the human hand. */
    @FXML
    private Label handTitleLabel;

    /** Box where the cards of the human are drawn. */
    @FXML
    private HBox humanHandBox;

    /** The model with all the rules of the game. */
    private Game game;

    /** Thread that counts the game time. */
    private GameTimerThread timerThread;

    /** {@code true} when the human already played a card and now must take one from the deck. */
    private boolean humanMustDraw = false;

    /** {@code true} when the game is over. */
    private boolean finished = false;

    /**
     * Starts a new game. Called by the menu right after the window is created.
     *
     * @param machinePlayers how many machine players there are (1, 2 or 3)
     */
    public void startGame(int machinePlayers) {
        game = new Game(machinePlayers);

        timerThread = new GameTimerThread(timeLabel);
        timerThread.start();

        startTurn();
    }

    /**
     * Starts the turn of the current player.
     * <ul>
     *     <li>If the player cannot play any card, the player is eliminated (HU-5)
     *     and the turn goes to the next one.</li>
     *     <li>If it is a machine, a {@link MachinePlayerThread} plays for it.</li>
     *     <li>If it is the human, the game waits for a click on a card.</li>
     * </ul>
     */
    private void startTurn() {
        Player player = game.getCurrentPlayer();

        if (!player.hasPlayableCard(game.getTableSum())) {
            game.eliminatePlayer(player);
            if (game.isGameOver()) {
                endGame();
                return;
            }
            game.nextTurn();
            startTurn();
            return;
        }

        updateView();
        if (player.isMachine()) {
            showMessage(player.getName() + " is thinking...");
            new MachinePlayerThread(player, this).start();
        } else {
            showMessage("Your turn: click a card to play it.");
        }
    }

    /**
     * Human action: plays the clicked card (HU-3).
     * If the card makes the sum go over 50, the model throws an
     * {@link InvalidCardException} and the player is told to choose another one.
     *
     * @param card the card that was clicked
     */
    private void onHumanCardClicked(Card card) {
        if (!isHumanTurn()) {
            showMessage("Wait for your turn.");
            return;
        }
        if (humanMustDraw) {
            showMessage("You already played. Now take a card from the deck.");
            return;
        }

        try {
            game.playCard(game.getHumanPlayer(), card);
            humanMustDraw = true;
            showMessage("Now click the deck to take a card.");
            updateView();
        } catch (InvalidCardException e) {
            showMessage(e.getMessage() + ". Choose another card.");
        }
    }

    /**
     * Human action: takes a card from the deck after playing one (HU-4)
     * and gives the turn to the next player.
     */
    @FXML
    private void onDeckClicked() {
        if (!isHumanTurn()) {
            showMessage("Wait for your turn.");
            return;
        }
        if (!humanMustDraw) {
            showMessage("First play a card, then take one from the deck.");
            return;
        }

        game.drawCard(game.getHumanPlayer());
        humanMustDraw = false;

        game.nextTurn();
        startTurn();
    }

    /**
     * Called (on the JavaFX thread) by the {@link MachinePlayerThread}
     * when the machine has to play a card.
     *
     * @param machine the machine player that has the turn
     */
    @Override
    public void onMachinePlay(Player machine) {
        Card card = machine.chooseCard(game.getTableSum());
        try {
            game.playCard(machine, card);
            showMessage(machine.getName() + " played " + card + ".");
        } catch (InvalidCardException e) {
            // It does not happen: the machine only chooses cards that can be played
            showMessage(e.getMessage());
        }
        updateView();
    }

    /**
     * Called (on the JavaFX thread) by the {@link MachinePlayerThread}
     * when the machine has to take a card. This ends the machine's turn.
     *
     * @param machine the machine player that has the turn
     */
    @Override
    public void onMachineDraw(Player machine) {
        game.drawCard(machine);

        game.nextTurn();
        startTurn();
    }

    /**
     * Ends the game, stops the timer and shows the winner (HU-6).
     */
    private void endGame() {
        finished = true;
        timerThread.stopTimer();
        updateView();

        Player winner = game.getWinner();
        String text;
        if (winner.isMachine()) {
            text = winner.getName() + " wins the game!";
        } else {
            text = "You win the game!";
        }

        showMessage(text);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game over");
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.show();
    }

    /**
     * Draws the whole screen again with the data of the model:
     * turn, machine players, deck, table card, sum and human hand.
     */
    private void updateView() {
        if (finished) {
            turnLabel.setText("Game over");
        } else {
            turnLabel.setText("Turn: " + game.getCurrentPlayer().getName());
        }

        // Machine players: their cards are face down (HU-2)
        machinesBox.getChildren().clear();
        for (Player player : game.getPlayers()) {
            if (player.isMachine()) {
                machinesBox.getChildren().add(createMachineBox(player));
            }
        }

        // Deck: it shows how many cards are left
        deckLabel.setText(String.valueOf(game.getDeckSize()));

        // Table: only the card on top is visible
        Card topCard = game.getTopCard();
        topCardLabel.setText(getCardText(topCard));
        topCardLabel.getStyleClass().remove("red-card");
        if (topCard.isRed()) {
            topCardLabel.getStyleClass().add("red-card");
        }
        sumLabel.setText(String.valueOf(game.getTableSum()));

        // Human hand: the cards are face up (HU-2)
        Player human = game.getHumanPlayer();
        if (human.isEliminated()) {
            handTitleLabel.setText("You were eliminated");
        } else {
            handTitleLabel.setText("Your hand");
        }

        humanHandBox.getChildren().clear();
        for (Card card : human.getHand()) {
            humanHandBox.getChildren().add(createHumanCard(card));
        }
    }

    /**
     * Creates the box of a machine player: its name and its cards face down.
     *
     * @param machine the machine player
     * @return the box to show in the screen
     */
    private VBox createMachineBox(Player machine) {
        Label nameLabel = new Label(machine.getName());
        nameLabel.getStyleClass().add("info");

        HBox cardsBox = new HBox(5);
        cardsBox.setAlignment(Pos.CENTER);
        cardsBox.setMinHeight(48);
        for (int i = 0; i < machine.getHand().size(); i++) {
            Label cardBack = new Label();
            cardBack.getStyleClass().add("small-back");
            cardsBox.getChildren().add(cardBack);
        }

        VBox box = new VBox(8, nameLabel, cardsBox);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("machine-box");

        if (machine.isEliminated()) {
            Label eliminatedLabel = new Label("Eliminated");
            eliminatedLabel.getStyleClass().add("eliminated");
            box.getChildren().add(eliminatedLabel);
        }
        return box;
    }

    /**
     * Creates a face-up card of the human hand. Clicking it plays the card.
     *
     * @param card the card to draw
     * @return the label that shows the card
     */
    private Label createHumanCard(Card card) {
        Label cardLabel = new Label(getCardText(card));
        cardLabel.getStyleClass().addAll("card", "human-card");

        if (card.isRed()) {
            cardLabel.getStyleClass().add("red-card");
        }

        cardLabel.setOnMouseClicked(event -> onHumanCardClicked(card));
        return cardLabel;
    }

    /**
     * Returns the text shown inside a card: the rank and, below it, the suit.
     *
     * @param card the card
     * @return the text, for example "10\n♥"
     */
    private String getCardText(Card card) {
        return card.getRank() + "\n" + card.getSuit();
    }

    /**
     * Tells if the human can act now.
     *
     * @return {@code true} if the game is running and the human has the turn
     */
    private boolean isHumanTurn() {
        return !finished && game.getCurrentPlayer() == game.getHumanPlayer();
    }

    /**
     * Shows a message for the human player.
     *
     * @param text the message
     */
    private void showMessage(String text) {
        messageLabel.setText(text);
    }
}
