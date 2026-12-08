// Declares the package shared by the game's Java classes.
package com.mycompany.racetofifty;

// Begins the existing documentation comment describing the purpose of this parent class.
/**
 // Documents that this class is the common parent for all special board-space types.
 * Parent class for every type of special board space.
 // Ends the documentation comment.
 */
// Declares an abstract base class, meaning it provides shared structure but is not instantiated directly.
public abstract class SpecialSpace {

    // Declares a protected, final integer that stores this special space's board position; subclasses can access it, but it cannot be reassigned.
    protected final int spaceNumber;

    // Begins the constructor and accepts the board position for this special space.
    public SpecialSpace(int spaceNumber) {
        // Stores the supplied board position in the spaceNumber field.
        this.spaceNumber = spaceNumber;
    // Closes the constructor.
    }

    // Declares a public getter that allows other classes to retrieve this space's board position.
    public int getSpaceNumber() {
        // Returns the stored board position.
        return spaceNumber;
    // Closes the getSpaceNumber method.
    }

    // Declares an abstract method that every concrete special-space subclass must implement to apply its effect to a player.
    public abstract void applyEffect(Player player);

    // Declares an abstract method that every concrete special-space subclass must implement to provide a readable description.
    public abstract String getDescription();

    // Declares an abstract method that every concrete special-space subclass must implement to provide its display symbol.
    public abstract String getSymbol();
// Closes the SpecialSpace class.
}
