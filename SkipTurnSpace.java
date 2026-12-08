// Declares the package that groups this class with the other Race to Fifty game classes.
package com.mycompany.racetofifty;

// Defines a special board-space type that inherits the shared behavior and structure from SpecialSpace.
public class SkipTurnSpace extends SpecialSpace {

    // Begins the constructor, which receives the board position assigned to this skip-turn space.
    public SkipTurnSpace(int spaceNumber) {
        // Passes the supplied board position to the SpecialSpace constructor so the parent class can store it.
        super(spaceNumber);
    // Closes the constructor after the parent class has been initialized.
    }

    // Marks the following method as an override of a method declared by the parent class.
    @Override
    // Defines the effect that this special space applies when a player lands on it.
    public void applyEffect(Player player) {
        // Sets the player's skip-turn flag to true so the game can make that player miss a turn.
        player.setSkipTurn(true);
    // Closes the applyEffect method.
    }

    // Marks the following method as an implementation of the parent class's description method.
    @Override
    // Defines the method that provides a readable explanation of this special space.
    public String getDescription() {
        // Returns the text shown or used to explain that the player loses their next turn.
        return "Lose your next turn.";
    // Closes the getDescription method.
    }

    // Marks the following method as an implementation of the parent class's symbol method.
    @Override
    // Defines the method that supplies the visual symbol representing this special space.
    public String getSymbol() {
        // Returns the Roman-numeral-style symbol used to identify the skip-turn space.
        return "Ⅱ";
    // Closes the getSymbol method.
    }
// Closes the SkipTurnSpace class.
}
