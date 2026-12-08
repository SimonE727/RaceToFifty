// Places this class in the project's package so related game classes can use it.
package com.mycompany.racetofifty;

/**
 * Information about what happened during one player's turn.
 */
// Declares the TurnResult class, which contains the data and operations for this part of the game.
public class TurnResult {

    // Declares a field that stores this object's data and cannot be reassigned after initialization.
    private final int roll;
    // Declares a field that stores this object's data and cannot be reassigned after initialization.
    private final String message;

    // Declares the public TurnResult method or constructor so other classes can use this operation.
    public TurnResult(int roll, String message) {
        // Stores the result of the expression on the right in this.roll.
        this.roll = roll;
        // Stores the result of the expression on the right in this.message.
        this.message = message;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getRoll method or constructor so other classes can use this operation.
    public int getRoll() {
        // Sends this value back to the code that called the method and ends the current method.
        return roll;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getMessage method or constructor so other classes can use this operation.
    public String getMessage() {
        // Sends this value back to the code that called the method and ends the current method.
        return message;
    // Ends the current method, constructor, loop, conditional, or class block.
    }
// Ends the current method, constructor, loop, conditional, or class block.
}
