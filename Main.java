
// Places this class in the project's package so related game classes can use it.
package com.mycompany.racetofifty;

// Imports Application, which this file uses for its stated Java or JavaFX functionality.
import javafx.application.Application;
// Imports Task, which this file uses for its stated Java or JavaFX functionality.
import javafx.concurrent.Task;
// Imports Insets, which this file uses for its stated Java or JavaFX functionality.
import javafx.geometry.Insets;
// Imports Pos, which this file uses for its stated Java or JavaFX functionality.
import javafx.geometry.Pos;
// Imports Scene, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.Scene;
// Imports Button, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.control.Button;
// Imports Label, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.control.Label;
// Imports BorderPane, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.layout.BorderPane;
// Imports HBox, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.layout.HBox;
// Imports VBox, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.layout.VBox;
// Imports Stage, which this file uses for its stated Java or JavaFX functionality.
import javafx.stage.Stage;

// Declares Main as a class that inherits the behavior and structure of Application.
public class Main extends Application {

    // Declares a field that stores information used internally by this class.
    private Game game;
    // Declares a field that stores information used internally by this class.
    private BoardView boardView;
    // Declares a field that stores information used internally by this class.
    private Scoreboard scoreboard;
    // Declares a field that stores information used internally by this class.
    private Label statusLabel;
    // Declares a field that stores information used internally by this class.
    private Label diceLabel;
    // Declares a field that stores information used internally by this class.
    private Label probabilityLabel;
    // Declares a field that stores information used internally by this class.
    private Button rollButton;

    // Declares a field that stores information used internally by this class.
    private int totalPlayerWins;
    // Declares a field that stores information used internally by this class.
    private int totalComputerWins;

    // Declares a field that stores information used internally by this class.
    private Task<Double> probabilityTask;

    // Marks the next method as an implementation that replaces a method inherited from a parent class.
    @Override
    // Declares the public start method or constructor so other classes can use this operation.
    public void start(Stage stage) {
        // Creates a new Game object and stores its reference in game.
        game = new Game();
        // Initializes totalPlayerWins to 0, establishing its starting value.
        totalPlayerWins = 0;
        // Initializes totalComputerWins to 0, establishing its starting value.
        totalComputerWins = 0;

        // Creates a new Label object and stores its reference in Label title.
        Label title = new Label("RACE TO FIFTY");
        // Applies the specified CSS styling to change how this JavaFX component looks.
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");

        // Creates a new Scoreboard object and stores its reference in scoreboard.
        scoreboard = new Scoreboard();
        // Creates a new BoardView object and stores its reference in boardView.
        boardView = new BoardView();

        // Creates a new Label object and stores its reference in probabilityLabel.
        probabilityLabel = new Label(
                // Provides the next part of the expression or declaration used by this class.
                "Human winning probability: calculating..."
        // Continues the arguments for the method call or expression shown on this line.
        );
        // Applies the specified CSS styling to change how this JavaFX component looks.
        probabilityLabel.setStyle(
                // Provides the next part of the expression or declaration used by this class.
                "-fx-font-size: 14px; -fx-font-weight: bold;"
        // Continues the arguments for the method call or expression shown on this line.
        );

        // Creates a new Label object and stores its reference in statusLabel.
        statusLabel = new Label(
                // Provides the next part of the expression or declaration used by this class.
                "Your turn! Press Roll Dice to begin."
        // Continues the arguments for the method call or expression shown on this line.
        );
        // Calls statusLabel.setWrapText to perform the operation indicated by its method name.
        statusLabel.setWrapText(true);
        // Applies the specified CSS styling to change how this JavaFX component looks.
        statusLabel.setStyle("-fx-font-size: 15px;");

        // Creates a new Label object and stores its reference in diceLabel.
        diceLabel = new Label("Dice: -");
        // Applies the specified CSS styling to change how this JavaFX component looks.
        diceLabel.setStyle(
                // Provides the next part of the expression or declaration used by this class.
                "-fx-font-size: 18px; -fx-font-weight: bold;"
        // Continues the arguments for the method call or expression shown on this line.
        );

        // Creates a new Button object and stores its reference in rollButton.
        rollButton = new Button("Roll Dice");
        // Applies the specified CSS styling to change how this JavaFX component looks.
        rollButton.setStyle(
                // Provides the next part of the expression or declaration used by this class.
                "-fx-font-size: 16px; -fx-padding: 10 25 10 25;"
        // Continues the arguments for the method call or expression shown on this line.
        );
        // Connects this button's action to the code that should run when the user clicks it.
        rollButton.setOnAction(event -> playRound());

        // Creates a new Button object and stores its reference in Button newGameButton.
        Button newGameButton = new Button("New Game");
        // Connects this button's action to the code that should run when the user clicks it.
        newGameButton.setOnAction(event -> startNewGame());

        // Creates a new HBox object and stores its reference in HBox controls.
        HBox controls = new HBox(15, rollButton, newGameButton, diceLabel);
        // Sets how the component's contents are aligned within its available space.
        controls.setAlignment(Pos.CENTER);

        // Creates a new VBox object and stores its reference in VBox top.
        VBox top = new VBox(12, title, scoreboard, probabilityLabel);
        // Sets how the component's contents are aligned within its available space.
        top.setAlignment(Pos.CENTER);
        // Adds spacing between the component's edges and its contents.
        top.setPadding(new Insets(15));

        // Creates a new VBox object and stores its reference in VBox bottom.
        VBox bottom = new VBox(12, statusLabel, controls);
        // Sets how the component's contents are aligned within its available space.
        bottom.setAlignment(Pos.CENTER);
        // Adds spacing between the component's edges and its contents.
        bottom.setPadding(new Insets(15));

        // Creates a new BorderPane object and stores its reference in BorderPane root.
        BorderPane root = new BorderPane();
        // Calls root.setTop to perform the operation indicated by its method name.
        root.setTop(top);
        // Calls root.setCenter to perform the operation indicated by its method name.
        root.setCenter(boardView);
        // Calls root.setBottom to perform the operation indicated by its method name.
        root.setBottom(bottom);
        // Adds spacing between the component's edges and its contents.
        root.setPadding(new Insets(10));
        // Applies the specified CSS styling to change how this JavaFX component looks.
        root.setStyle("-fx-background-color: #eef2f7;");

        // Calls updateDisplay to perform the operation indicated by its method name.
        updateDisplay();

        // Creates a new Scene object and stores its reference in Scene scene.
        Scene scene = new Scene(root, 950, 780);
        // Calls stage.setTitle to perform the operation indicated by its method name.
        stage.setTitle("Race to Fifty");
        // Calls stage.setScene to perform the operation indicated by its method name.
        stage.setScene(scene);
        // Calls stage.setMinWidth to perform the operation indicated by its method name.
        stage.setMinWidth(750);
        // Calls stage.setMinHeight to perform the operation indicated by its method name.
        stage.setMinHeight(650);
        // Calls stage.show to perform the operation indicated by its method name.
        stage.show();

        // Calls calculateProbabilityInBackground to perform the operation indicated by its method name.
        calculateProbabilityInBackground();
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares a field that stores information used internally by this class.
    private void playRound() {
        // Checks this condition and runs the following block only when the condition is true.
        if (game.isGameOver()) {
            // Ends the current method immediately without returning a value.
            return;
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Enables or disables the control so the user can or cannot interact with it.
        rollButton.setDisable(true);

        // Human player's turn.
        // Reads a value from the object so the surrounding code can use it.
        TurnResult humanResult = game.playTurn(game.getPlayer());

        // Changes the text displayed by this JavaFX label or control.
        diceLabel.setText(humanResult.getRoll() == 0
                // Provides the next part of the expression or declaration used by this class.
                ? "Dice: skipped"
                // Reads a value from the object so the surrounding code can use it.
                : "Your roll: " + humanResult.getRoll());

        // Changes the text displayed by this JavaFX label or control.
        statusLabel.setText(humanResult.getMessage());
        // Calls updateDisplay to perform the operation indicated by its method name.
        updateDisplay();

        // Checks this condition and runs the following block only when the condition is true.
        if (game.isGameOver()) {
            // Calls showWinner to perform the operation indicated by its method name.
            showWinner();
            // Ends the current method immediately without returning a value.
            return;
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Computer's turn.
        // Reads a value from the object so the surrounding code can use it.
        TurnResult computerResult = game.playTurn(game.getComputer());

        // Changes the text displayed by this JavaFX label or control.
        statusLabel.setText(
                // Provides the next part of the expression or declaration used by this class.
                humanResult.getMessage() + "\n"
                // Continues the arguments for the method call or expression shown on this line.
                + computerResult.getMessage()
        // Continues the arguments for the method call or expression shown on this line.
        );

        // Checks this condition and runs the following block only when the condition is true.
        if (computerResult.getRoll() == 0) {
            // Changes the text displayed by this JavaFX label or control.
            diceLabel.setText("Computer skipped");
        // Runs this alternative block when the preceding if condition was false.
        } else {
            // Changes the text displayed by this JavaFX label or control.
            diceLabel.setText(
                    // Continues the arguments for the method call or expression shown on this line.
                    "Computer rolled: " + computerResult.getRoll()
            // Continues the arguments for the method call or expression shown on this line.
            );
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Calls updateDisplay to perform the operation indicated by its method name.
        updateDisplay();

        // Checks this condition and runs the following block only when the condition is true.
        if (game.isGameOver()) {
            // Calls showWinner to perform the operation indicated by its method name.
            showWinner();
        // Runs this alternative block when the preceding if condition was false.
        } else {
            // Recalculate using the updated positions.
            // Calls calculateProbabilityInBackground to perform the operation indicated by its method name.
            calculateProbabilityInBackground();
        // Ends the current method, constructor, loop, conditional, or class block.
        }
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares a field that stores information used internally by this class.
    private void updateDisplay() {
        // Provides the next part of the expression or declaration used by this class.
        boardView.updateBoard(
                // Continues the arguments for the method call or expression shown on this line.
                game.getPlayer().getPosition(),
                // Continues the arguments for the method call or expression shown on this line.
                game.getComputer().getPosition()
        // Continues the arguments for the method call or expression shown on this line.
        );

        // Provides the next part of the expression or declaration used by this class.
        scoreboard.update(
                // Continues the arguments for the method call or expression shown on this line.
                game.getPlayer(),
                // Continues the arguments for the method call or expression shown on this line.
                game.getComputer(),
                // Supplies the next argument in the constructor or method call above.
                totalPlayerWins,
                // Provides the next part of the expression or declaration used by this class.
                totalComputerWins
        // Continues the arguments for the method call or expression shown on this line.
        );
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares a field that stores information used internally by this class.
    private void showWinner() {
        // Reads a value from the object so the surrounding code can use it.
        String winner = game.getWinner().getName();

        // Checks this condition and runs the following block only when the condition is true.
        if (game.getWinner() == game.getPlayer()) {
            // Increases this counter by one to record another completed item or event.
            totalPlayerWins++;
            // Changes the text displayed by this JavaFX label or control.
            probabilityLabel.setText(
                    // Provides the next part of the expression or declaration used by this class.
                    "Human winning probability: 100.00%"
            // Continues the arguments for the method call or expression shown on this line.
            );
        // Runs this alternative block when the preceding if condition was false.
        } else {
            // Increases this counter by one to record another completed item or event.
            totalComputerWins++;
            // Changes the text displayed by this JavaFX label or control.
            probabilityLabel.setText(
                    // Provides the next part of the expression or declaration used by this class.
                    "Human winning probability: 0.00%"
            // Continues the arguments for the method call or expression shown on this line.
            );
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Changes the text displayed by this JavaFX label or control.
        statusLabel.setText(winner + " wins! Reached space 50.");
        // Enables or disables the control so the user can or cannot interact with it.
        rollButton.setDisable(true);
        // Calls updateDisplay to perform the operation indicated by its method name.
        updateDisplay();
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares a field that stores information used internally by this class.
    private void startNewGame() {
        // Stop the previous probability calculation if one is running.
        // Checks this condition and runs the following block only when the condition is true.
        if (probabilityTask != null) {
            // Calls probabilityTask.cancel to perform the operation indicated by its method name.
            probabilityTask.cancel();
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Creates a new Game object and stores its reference in game.
        game = new Game();

        // Changes the text displayed by this JavaFX label or control.
        diceLabel.setText("Dice: -");
        // Changes the text displayed by this JavaFX label or control.
        statusLabel.setText("New game! Your turn.");

        // Calls updateDisplay to perform the operation indicated by its method name.
        updateDisplay();

        // Calls calculateProbabilityInBackground to perform the operation indicated by its method name.
        calculateProbabilityInBackground();
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares a field that stores information used internally by this class.
    private void calculateProbabilityInBackground() {

        // Checks this condition and runs the following block only when the condition is true.
        if (game.isGameOver()) {
            // Ends the current method immediately without returning a value.
            return;
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Cancel an older calculation if necessary.
        // Checks this condition and runs the following block only when the condition is true.
        if (probabilityTask != null) {
            // Calls probabilityTask.cancel to perform the operation indicated by its method name.
            probabilityTask.cancel();
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Save the current game state before starting the background task.
        // Reads a value from the object so the surrounding code can use it.
        int playerPosition = game.getPlayer().getPosition();
        // Reads a value from the object so the surrounding code can use it.
        boolean playerSkipTurn = game.getPlayer().getSkipTurn();

        // Reads a value from the object so the surrounding code can use it.
        int computerPosition = game.getComputer().getPosition();
        // Reads a value from the object so the surrounding code can use it.
        boolean computerSkipTurn = game.getComputer().getSkipTurn();

        // Changes the text displayed by this JavaFX label or control.
        probabilityLabel.setText(
                // Provides the next part of the expression or declaration used by this class.
                "Human winning probability: calculating..."
        // Continues the arguments for the method call or expression shown on this line.
        );

        // Enables or disables the control so the user can or cannot interact with it.
        rollButton.setDisable(true);

        // Creates a new Task<> object and stores its reference in Task<Double> newTask.
        Task<Double> newTask = new Task<>() {
            // Marks the next method as an implementation that replaces a method inherited from a parent class.
            @Override
            // Begins the block that contains the statements for this declaration or control structure.
            protected Double call() {
                // Sends this value back to the code that called the method and ends the current method.
                return WinProbability.calculateHumanWinProbability(
                        // Supplies the next argument in the constructor or method call above.
                        playerPosition,
                        // Supplies the next argument in the constructor or method call above.
                        playerSkipTurn,
                        // Supplies the next argument in the constructor or method call above.
                        computerPosition,
                        // Provides the next part of the expression or declaration used by this class.
                        computerSkipTurn
                // Continues the arguments for the method call or expression shown on this line.
                );
            // Ends the current method, constructor, loop, conditional, or class block.
            }
        // Completes this statement as part of the current method's operation.
        };

        // Stores the result of the expression on the right in probabilityTask.
        probabilityTask = newTask;

        // Begins the block that contains the statements for this declaration or control structure.
        newTask.setOnSucceeded(event -> {

            // Ignore results from an older calculation.
            // Checks this condition and runs the following block only when the condition is true.
            if (probabilityTask != newTask) {
                // Ends the current method immediately without returning a value.
                return;
            // Ends the current method, constructor, loop, conditional, or class block.
            }

            // Changes the text displayed by this JavaFX label or control.
            probabilityLabel.setText(String.format(
                    // Supplies the next argument in the constructor or method call above.
                    "Estimated human winning probability: %.2f%%",
                    // Continues the arguments for the method call or expression shown on this line.
                    newTask.getValue()
            // Continues the arguments for the method call or expression shown on this line.
            ));

            // Enables or disables the control so the user can or cannot interact with it.
            rollButton.setDisable(false);
        // Continues the arguments for the method call or expression shown on this line.
        });

        // Begins the block that contains the statements for this declaration or control structure.
        newTask.setOnFailed(event -> {

            // Checks this condition and runs the following block only when the condition is true.
            if (probabilityTask != newTask) {
                // Ends the current method immediately without returning a value.
                return;
            // Ends the current method, constructor, loop, conditional, or class block.
            }

            // Changes the text displayed by this JavaFX label or control.
            probabilityLabel.setText(
                    // Provides the next part of the expression or declaration used by this class.
                    "Could not calculate winning probability."
            // Continues the arguments for the method call or expression shown on this line.
            );

            // Enables or disables the control so the user can or cannot interact with it.
            rollButton.setDisable(false);
        // Continues the arguments for the method call or expression shown on this line.
        });

        // Creates a new Thread object and stores its reference in Thread probabilityThread.
        Thread probabilityThread = new Thread(newTask);
        // Calls probabilityThread.setDaemon to perform the operation indicated by its method name.
        probabilityThread.setDaemon(true);
        // Calls probabilityThread.start to perform the operation indicated by its method name.
        probabilityThread.start();
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public main method or constructor so other classes can use this operation.
    public static void main(String[] args) {
        // Calls launch to perform the operation indicated by its method name.
        launch(args);
    // Ends the current method, constructor, loop, conditional, or class block.
    }
// Ends the current method, constructor, loop, conditional, or class block.
}