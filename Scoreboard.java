// Declares the package containing the game's interface and game-logic classes.
package com.mycompany.racetofifty;

// Imports Insets so the scoreboard can add space between its content and its outer edges.
import javafx.geometry.Insets;
// Imports Pos to specify how the scoreboard's child elements are aligned.
import javafx.geometry.Pos;
// Imports Label, the JavaFX control used to display text.
import javafx.scene.control.Label;
// Imports HBox, the JavaFX layout that arranges child nodes horizontally.
import javafx.scene.layout.HBox;
// Imports VBox, the JavaFX layout that arranges child nodes vertically.
import javafx.scene.layout.VBox;

// Declares Scoreboard as an HBox, allowing the scoreboard to arrange its two player panels side by side.
public class Scoreboard extends HBox {

    // Creates a label that will display the human player's current board position.
    private final Label playerPosition = new Label();
    // Creates a label that will display the computer player's current board position.
    private final Label computerPosition = new Label();
    // Creates a label that will display the number of games won by the human player.
    private final Label playerWins = new Label();
    // Creates a label that will display the number of games won by the computer.
    private final Label computerWins = new Label();

    // Begins the constructor, which builds and configures the scoreboard interface.
    public Scoreboard() {
        // Centers the HBox's child panels along the layout's alignment position.
        setAlignment(Pos.CENTER);
        // Sets the horizontal gap between the two player panels to 35 pixels.
        setSpacing(35);
        // Adds 10 pixels of padding around the inside edges of the scoreboard.
        setPadding(new Insets(10));

        // Creates a vertical panel with 5 pixels of spacing between its children for the human player's information.
        VBox playerBox = new VBox(5,
                // Creates the heading label identifying this panel as the human player and displays a blue-circle icon.
                new Label("🔵 HUMAN PLAYER"),
                // Adds the label that will show the human player's current position.
                playerPosition,
                // Adds the label that will show the human player's total game wins, then closes the VBox constructor call.
                playerWins);
        // Centers the heading and information labels within the human player's vertical panel.
        playerBox.setAlignment(Pos.CENTER);

        // Creates a second vertical panel with 5 pixels of spacing for the computer's information.
        VBox computerBox = new VBox(5,
                // Creates the heading label identifying this panel as the computer and displays a red-circle icon.
                new Label("🔴 COMPUTER"),
                // Adds the label that will show the computer's current position.
                computerPosition,
                // Adds the label that will show the computer's total game wins, then closes the VBox constructor call.
                computerWins);
        // Centers the heading and information labels within the computer's vertical panel.
        computerBox.setAlignment(Pos.CENTER);

        // Styles the human player's position label with 20-pixel text and bold font weight.
        playerPosition.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        // Applies the same 20-pixel, bold-text styling to the computer's position label.
        computerPosition.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // Adds both vertical player panels to this HBox so they appear together in the scoreboard.
        getChildren().addAll(playerBox, computerBox);
    // Closes the constructor after the scoreboard layout has been assembled.
    }

    // Declares a method for refreshing the scoreboard using the current human and computer Player objects.
    public void update(Player player, Player computer,
                       // Completes the parameter list with the human player's win total and the computer player's win total.
                       int humanWins, int cpuWins) {
        // Updates the human position label with the current position read from the human Player object.
        playerPosition.setText("Position: " + player.getPosition());
        // Updates the computer position label with the current position read from the computer Player object.
        computerPosition.setText("Position: " + computer.getPosition());
        // Updates the human wins label with the supplied total number of games won.
        playerWins.setText("Games won: " + humanWins);
        // Updates the computer wins label with the supplied total number of games won.
        computerWins.setText("Games won: " + cpuWins);
    // Closes the update method.
    }
// Closes the Scoreboard class.
}
