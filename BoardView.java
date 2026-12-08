// Places this class in the project's package so related game classes can use it.
package com.mycompany.racetofifty;

// Imports Insets, which this file uses for its stated Java or JavaFX functionality.
import javafx.geometry.Insets;
// Imports Pos, which this file uses for its stated Java or JavaFX functionality.
import javafx.geometry.Pos;
// Imports Label, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.control.Label;
// Imports GridPane, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.layout.GridPane;
// Imports StackPane, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.layout.StackPane;
// Imports VBox, which this file uses for its stated Java or JavaFX functionality.
import javafx.scene.layout.VBox;

// Declares BoardView as a class that inherits the behavior and structure of GridPane.
public class BoardView extends GridPane {

    // Declares a field that stores this object's data and cannot be reassigned after initialization.
    private final StackPane[] spaces = new StackPane[51];

    // Declares the public BoardView method or constructor so other classes can use this operation.
    public BoardView() {
        // Calls setAlignment to perform the operation indicated by its method name.
        setAlignment(Pos.CENTER);
        // Calls setHgap to perform the operation indicated by its method name.
        setHgap(5);
        // Calls setVgap to perform the operation indicated by its method name.
        setVgap(5);
        // Calls setPadding to perform the operation indicated by its method name.
        setPadding(new Insets(10));

        // Build a 10-column by 5-row board in a zigzag pattern.
        // Repeats the following block for each value covered by this loop's starting point and stopping condition.
        for (int number = 1; number <= 50; number++) {
            // Stores the result of the expression on the right in int rowFromBottom.
            int rowFromBottom = (number - 1) / 10;
            // Stores the result of the expression on the right in int positionInRow.
            int positionInRow = (number - 1) % 10;

            // Provides the next part of the expression or declaration used by this class.
            int column = rowFromBottom % 2 == 0
                    // Completes this statement as part of the current method's operation.
                    ? positionInRow : 9 - positionInRow;
            // Stores the result of the expression on the right in int row.
            int row = 4 - rowFromBottom;

            // Stores the result of the expression on the right in StackPane cell.
            StackPane cell = createSpace(number);
            // Stores the result of the expression on the right in spaces[number].
            spaces[number] = cell;
            // Calls add to perform the operation indicated by its method name.
            add(cell, column, row);
        // Ends the current method, constructor, loop, conditional, or class block.
        }
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares a field that stores information used internally by this class.
    private StackPane createSpace(int number) {
        // Creates a new Label object and stores its reference in Label numberLabel.
        Label numberLabel = new Label(String.valueOf(number));
        // Applies the specified CSS styling to change how this JavaFX component looks.
        numberLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        // Creates a new Label object and stores its reference in Label symbolLabel.
        Label symbolLabel = new Label(getSpecialSymbol(number));
        // Applies the specified CSS styling to change how this JavaFX component looks.
        symbolLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Creates a new Label object and stores its reference in Label markerLabel.
        Label markerLabel = new Label("");
        // Applies the specified CSS styling to change how this JavaFX component looks.
        markerLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        // Creates a new VBox object and stores its reference in VBox contents.
        VBox contents = new VBox(2, numberLabel, symbolLabel, markerLabel);
        // Sets how the component's contents are aligned within its available space.
        contents.setAlignment(Pos.CENTER);

        // Creates a new StackPane object and stores its reference in StackPane cell.
        StackPane cell = new StackPane(contents);
        // Calls cell.setPrefSize to perform the operation indicated by its method name.
        cell.setPrefSize(75, 75);
        // Calls cell.setMinSize to perform the operation indicated by its method name.
        cell.setMinSize(55, 55);
        // Applies the specified CSS styling to change how this JavaFX component looks.
        cell.setStyle("-fx-background-color: white;"
                // Provides the next part of the expression or declaration used by this class.
                + "-fx-border-color: #9ca3af; -fx-border-radius: 5;"
                // Continues the arguments for the method call or expression shown on this line.
                + "-fx-background-radius: 5;");

        // Sends this value back to the code that called the method and ends the current method.
        return cell;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares a field that stores information used internally by this class.
    private String getSpecialSymbol(int number) {
        // Selects which case to execute based on the value being examined.
        switch (number) {
            // Identifies a particular value that the switch statement should handle.
            case 5:
            // Identifies a particular value that the switch statement should handle.
            case 20:
            // Identifies a particular value that the switch statement should handle.
            case 35:
                // Sends this value back to the code that called the method and ends the current method.
                return "↑";
            // Identifies a particular value that the switch statement should handle.
            case 15:
            // Identifies a particular value that the switch statement should handle.
            case 30:
            // Identifies a particular value that the switch statement should handle.
            case 45:
                // Sends this value back to the code that called the method and ends the current method.
                return "↓";
            // Identifies a particular value that the switch statement should handle.
            case 10:
            // Identifies a particular value that the switch statement should handle.
            case 25:
            // Identifies a particular value that the switch statement should handle.
            case 40:
                // Sends this value back to the code that called the method and ends the current method.
                return "Ⅱ";
            // Identifies a particular value that the switch statement should handle.
            case 50:
                // Sends this value back to the code that called the method and ends the current method.
                return "FINISH";
            // Handles any switch value that was not matched by one of the listed cases.
            default:
                // Sends this value back to the code that called the method and ends the current method.
                return "";
        // Ends the current method, constructor, loop, conditional, or class block.
        }
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public updateBoard method or constructor so other classes can use this operation.
    public void updateBoard(int playerPosition, int computerPosition) {
        // Repeats the following block for each value covered by this loop's starting point and stopping condition.
        for (int number = 1; number <= 50; number++) {
            // Stores the result of the expression on the right in StackPane cell.
            StackPane cell = spaces[number];
            // Reads a value from the object so the surrounding code can use it.
            VBox contents = (VBox) cell.getChildren().get(0);
            // Reads a value from the object so the surrounding code can use it.
            Label markerLabel = (Label) contents.getChildren().get(2);

            // Initializes String marker to "", establishing its starting value.
            String marker = "";
            // Checks this condition and runs the following block only when the condition is true.
            if (number == playerPosition && number == computerPosition) {
                // Stores the result of the expression on the right in marker.
                marker = "🔵 🔴";
            // Checks this additional condition only if the preceding if/else-if condition was false.
            } else if (number == playerPosition) {
                // Stores the result of the expression on the right in marker.
                marker = "🔵 YOU";
            // Checks this additional condition only if the preceding if/else-if condition was false.
            } else if (number == computerPosition) {
                // Stores the result of the expression on the right in marker.
                marker = "🔴 CPU";
            // Ends the current method, constructor, loop, conditional, or class block.
            }

            // Changes the text displayed by this JavaFX label or control.
            markerLabel.setText(marker);

            // Stores the result of the expression on the right in String background.
            String background = "white";
            // Checks this condition and runs the following block only when the condition is true.
            if (number == 5 || number == 20 || number == 35) {
                // Stores the result of the expression on the right in background.
                background = "#dcfce7";
            // Checks this additional condition only if the preceding if/else-if condition was false.
            } else if (number == 15 || number == 30 || number == 45) {
                // Stores the result of the expression on the right in background.
                background = "#fee2e2";
            // Checks this additional condition only if the preceding if/else-if condition was false.
            } else if (number == 10 || number == 25 || number == 40) {
                // Stores the result of the expression on the right in background.
                background = "#dbeafe";
            // Checks this additional condition only if the preceding if/else-if condition was false.
            } else if (number == 50) {
                // Stores the result of the expression on the right in background.
                background = "#fef3c7";
            // Ends the current method, constructor, loop, conditional, or class block.
            }

            // Checks this condition and runs the following block only when the condition is true.
            if (number == playerPosition && number == computerPosition) {
                // Stores the result of the expression on the right in background.
                background = "#e9d5ff";
            // Checks this additional condition only if the preceding if/else-if condition was false.
            } else if (number == playerPosition) {
                // Stores the result of the expression on the right in background.
                background = "#bfdbfe";
            // Checks this additional condition only if the preceding if/else-if condition was false.
            } else if (number == computerPosition) {
                // Stores the result of the expression on the right in background.
                background = "#fecaca";
            // Ends the current method, constructor, loop, conditional, or class block.
            }

            // Applies the specified CSS styling to change how this JavaFX component looks.
            cell.setStyle("-fx-background-color: " + background + ";"
                    // Provides the next part of the expression or declaration used by this class.
                    + "-fx-border-color: #9ca3af; -fx-border-radius: 5;"
                    // Continues the arguments for the method call or expression shown on this line.
                    + "-fx-background-radius: 5;");
        // Ends the current method, constructor, loop, conditional, or class block.
        }
    // Ends the current method, constructor, loop, conditional, or class block.
    }
// Ends the current method, constructor, loop, conditional, or class block.
}
