// Declares the package containing the game's player and supporting classes.
package com.mycompany.racetofifty;

// Defines the Player class, which stores an individual player's identity and game state.
public class Player {

    // Declares the player's name as a private final field, so it can be set once and not reassigned.
    private final String name;
    // Declares the player's current board position as a private integer field.
    private int position;
    // Declares a private flag indicating whether the player must skip their next turn.
    private boolean skipTurn;

    // Begins the constructor and accepts the name that identifies this player.
    public Player(String name) {
        // Stores the supplied name in the player's name field.
        this.name = name;
        // Initializes the player's position to space zero, the starting position.
        this.position = 0;
        // Initializes the skip-turn flag to false because a new player has not been told to miss a turn.
        this.skipTurn = false;
    // Closes the constructor.
    }

    // Declares a public getter for the player's name.
    public String getName() {
        // Returns the player's stored name.
        return name;
    // Closes the getName method.
    }

    // Declares a public getter for the player's current position.
    public int getPosition() {
        // Returns the current board position.
        return position;
    // Closes the getPosition method.
    }

    // Declares a method that moves the player by the number of spaces supplied as an argument.
    public void move(int spaces) {
        // Adds the requested movement amount to the player's current position.
        position += spaces;

        // Checks whether the updated position has moved below the board's starting position.
        if (position < 0) {
            // Resets the position to zero if the movement would place the player before the first space.
            position = 0;
        // Closes the lower-bound check.
        }

        // Checks whether the updated position has moved beyond the board's final space, space 50.
        if (position > 50) {
            // Caps the position at 50 so the player cannot move beyond the end of the board.
            position = 50;
        // Closes the upper-bound check.
        }
    // Closes the move method.
    }

    // Declares a public getter for the player's skip-turn status.
    public boolean getSkipTurn() {
        // Returns true if the player is currently marked to skip a turn, or false otherwise.
        return skipTurn;
    // Closes the getSkipTurn method.
    }

    // Declares a setter that allows the game to change the player's skip-turn status.
    public void setSkipTurn(boolean skipTurn) {
        // Stores the supplied boolean value in the skipTurn field.
        this.skipTurn = skipTurn;
    // Closes the setSkipTurn method.
    }

    // Declares a method that restores the player's state to its starting values.
    public void reset() {
        // Moves the player back to position zero.
        position = 0;
        // Clears the skip-turn flag so the player is no longer marked to miss a turn.
        skipTurn = false;
    // Closes the reset method.
    }

    // Declares a method that prints a short summary of the player's current game status.
    public void displayInfo() {
        // Prints the player's name and current board position to the console.
        System.out.println(name + " is on space " + position);
    // Closes the displayInfo method.
    }
// Closes the Player class.
}
