
// Places this class in the project's package so related game classes can use it.
package com.mycompany.racetofifty;

// Imports Random, which this file uses for its stated Java or JavaFX functionality.
import java.util.Random;

// Declares the WinProbability class, which contains the data and operations for this part of the game.
public class WinProbability {

    // Declares a field that stores information used internally by this class.
    private static final int NUMBER_OF_SIMULATIONS = 10000;

    // Declares a public member that can be accessed by other classes in the project.
    public static double calculateHumanWinProbability(
            // Supplies the next argument in the constructor or method call above.
            int playerPosition,
            // Supplies the next argument in the constructor or method call above.
            boolean playerSkipTurn,
            // Supplies the next argument in the constructor or method call above.
            int computerPosition,
            // Begins the block that contains the statements for this declaration or control structure.
            boolean computerSkipTurn) {

        // Initializes int humanWins to 0, establishing its starting value.
        int humanWins = 0;
        // Creates a new Random object and stores its reference in Random random.
        Random random = new Random();

        // Repeats the following block for each value covered by this loop's starting point and stopping condition.
        for (int i = 0; i < NUMBER_OF_SIMULATIONS; i++) {

            // Creates a new Game object and stores its reference in Game simulatedGame.
            Game simulatedGame = new Game(
                    // Supplies the next argument in the constructor or method call above.
                    random,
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

            // Simulate the rest of the game from the current state.
            // Repeats the following block as long as this condition remains true.
            while (!simulatedGame.isGameOver()) {

                // Reads a value from the object so the surrounding code can use it.
                simulatedGame.playTurn(simulatedGame.getPlayer());

                // Checks this condition and runs the following block only when the condition is true.
                if (!simulatedGame.isGameOver()) {
                    // Reads a value from the object so the surrounding code can use it.
                    simulatedGame.playTurn(simulatedGame.getComputer());
                // Ends the current method, constructor, loop, conditional, or class block.
                }
            // Ends the current method, constructor, loop, conditional, or class block.
            }

            // Checks this condition and runs the following block only when the condition is true.
            if (simulatedGame.getWinner() == simulatedGame.getPlayer()) {
                // Increases this counter by one to record another completed item or event.
                humanWins++;
            // Ends the current method, constructor, loop, conditional, or class block.
            }
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Sends this value back to the code that called the method and ends the current method.
        return (double) humanWins / NUMBER_OF_SIMULATIONS * 100.0;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public main method or constructor so other classes can use this operation.
    public static void main(String[] args) {
        // Provides the next part of the expression or declaration used by this class.
        double probability = calculateHumanWinProbability(
                // Provides the next part of the expression or declaration used by this class.
                0, false, 0, false
        // Continues the arguments for the method call or expression shown on this line.
        );

        // Provides the next part of the expression or declaration used by this class.
        System.out.printf(
                // Supplies the next argument in the constructor or method call above.
                "Estimated human winning probability: %.2f%%%n",
                // Provides the next part of the expression or declaration used by this class.
                probability
        // Continues the arguments for the method call or expression shown on this line.
        );
    // Ends the current method, constructor, loop, conditional, or class block.
    }
// Ends the current method, constructor, loop, conditional, or class block.
}