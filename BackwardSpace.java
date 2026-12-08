// Places this class in the project's package so related game classes can use it.
package com.mycompany.racetofifty;

// Declares BackwardSpace as a class that inherits the behavior and structure of SpecialSpace.
public class BackwardSpace extends SpecialSpace {

    // Declares a field that stores this object's data and cannot be reassigned after initialization.
    private final int spaces;

    // Declares the public BackwardSpace method or constructor so other classes can use this operation.
    public BackwardSpace(int spaceNumber, int spaces) {
        // Calls the parent-class constructor to initialize the inherited portion of this object.
        super(spaceNumber);
        // Stores the result of the expression on the right in this.spaces.
        this.spaces = spaces;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Marks the next method as an implementation that replaces a method inherited from a parent class.
    @Override
    // Declares the public applyEffect method or constructor so other classes can use this operation.
    public void applyEffect(Player player) {
        // Changes the player's board position by the number of spaces supplied.
        player.move(-spaces);
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Marks the next method as an implementation that replaces a method inherited from a parent class.
    @Override
    // Declares the public getDescription method or constructor so other classes can use this operation.
    public String getDescription() {
        // Sends this value back to the code that called the method and ends the current method.
        return "Move backward " + spaces + " spaces.";
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Marks the next method as an implementation that replaces a method inherited from a parent class.
    @Override
    // Declares the public getSymbol method or constructor so other classes can use this operation.
    public String getSymbol() {
        // Sends this value back to the code that called the method and ends the current method.
        return "↓";
    // Ends the current method, constructor, loop, conditional, or class block.
    }
// Ends the current method, constructor, loop, conditional, or class block.
}
