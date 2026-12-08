
// Places this class in the project's package so related game classes can use it.
package com.mycompany.racetofifty;

// Imports Random, which this file uses for its stated Java or JavaFX functionality.
import java.util.Random;

// Declares the Game class, which contains the data and operations for this part of the game.
public class Game {

    // Defines space 50 as the winning space and the maximum board position.
    private static final int FINAL_SPACE = 50;

    // Declares a field that stores this object's data and cannot be reassigned after initialization.
    private final Player player;
    // Declares a field that stores this object's data and cannot be reassigned after initialization.
    private final Player computer;
    // Declares a field that stores this object's data and cannot be reassigned after initialization.
    private final Random random;
    // Declares a field that stores this object's data and cannot be reassigned after initialization.
    private final MyLinkedList<SpecialSpace> specialSpaces;

    // Declares a field that stores information used internally by this class.
    private Player winner;
    // Declares a field that stores information used internally by this class.
    private int playerWins;
    // Declares a field that stores information used internally by this class.
    private int computerWins;

    // Declares the public Game method or constructor so other classes can use this operation.
    public Game() {
        // Calls another constructor in this same class to reuse its initialization logic.
        this(new Random());
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public Game method or constructor so other classes can use this operation.
    public Game(Random random) {
        // Calls another constructor in this same class to reuse its initialization logic.
        this(random, 0, false, 0, false);
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Creates a game starting from the current positions and skip-turn statuses.
    // Declares a public member that can be accessed by other classes in the project.
    public Game(Random random, int playerPosition, boolean playerSkipTurn,
                // Begins the block that contains the statements for this declaration or control structure.
                int computerPosition, boolean computerSkipTurn) {

        // Stores the result of the expression on the right in this.random.
        this.random = random;
        // Creates a new Player object and stores its reference in player.
        player = new Player("Player");
        // Creates a new Player object and stores its reference in computer.
        computer = new Player("Computer");
        // Creates a new MyLinkedList<> object and stores its reference in specialSpaces.
        specialSpaces = new MyLinkedList<>();
        // Initializes winner to null, establishing its starting value.
        winner = null;
        // Initializes playerWins to 0, establishing its starting value.
        playerWins = 0;
        // Initializes computerWins to 0, establishing its starting value.
        computerWins = 0;

        // Changes the player's board position by the number of spaces supplied.
        player.move(playerPosition);
        // Updates whether this player must skip their next turn.
        player.setSkipTurn(playerSkipTurn);

        // Changes the player's board position by the number of spaces supplied.
        computer.move(computerPosition);
        // Updates whether this player must skip their next turn.
        computer.setSkipTurn(computerSkipTurn);

        // Calls createSpecialSpaces to perform the operation indicated by its method name.
        createSpecialSpaces();
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares a field that stores information used internally by this class.
    private void createSpecialSpaces() {
        // Adds the specified item to the collection or layout.
        specialSpaces.add(new ForwardSpace(5, 3));
        // Adds the specified item to the collection or layout.
        specialSpaces.add(new SkipTurnSpace(10));
        // Adds the specified item to the collection or layout.
        specialSpaces.add(new BackwardSpace(15, 4));
        // Adds the specified item to the collection or layout.
        specialSpaces.add(new ForwardSpace(20, 5));
        // Adds the specified item to the collection or layout.
        specialSpaces.add(new SkipTurnSpace(25));
        // Adds the specified item to the collection or layout.
        specialSpaces.add(new BackwardSpace(30, 6));
        // Adds the specified item to the collection or layout.
        specialSpaces.add(new ForwardSpace(35, 4));
        // Adds the specified item to the collection or layout.
        specialSpaces.add(new SkipTurnSpace(40));
        // Adds the specified item to the collection or layout.
        specialSpaces.add(new BackwardSpace(45, 3));
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public playTurn method or constructor so other classes can use this operation.
    public TurnResult playTurn(Player currentPlayer) {
        // Checks this condition and runs the following block only when the condition is true.
        if (winner != null) {
            // Sends this value back to the code that called the method and ends the current method.
            return new TurnResult(0, "The game is already over.");
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Checks this condition and runs the following block only when the condition is true.
        if (currentPlayer.getSkipTurn()) {
            // Updates whether this player must skip their next turn.
            currentPlayer.setSkipTurn(false);
            // Sends this value back to the code that called the method and ends the current method.
            return new TurnResult(0,
                    // Reads a value from the object so the surrounding code can use it.
                    currentPlayer.getName() + " must skip this turn.");
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Stores the result of the expression on the right in int roll.
        int roll = random.nextInt(6) + 1;
        // Reads a value from the object so the surrounding code can use it.
        int oldPosition = currentPlayer.getPosition();

        // The player must land exactly on 50 or remain where they are.
        // Checks this condition and runs the following block only when the condition is true.
        if (oldPosition + roll > FINAL_SPACE) {
            // Sends this value back to the code that called the method and ends the current method.
            return new TurnResult(roll,
                    // Provides the next part of the expression or declaration used by this class.
                    currentPlayer.getName() + " rolled " + roll
                    // Provides the next part of the expression or declaration used by this class.
                    + " but cannot move past 50. They stay on space "
                    // Continues the arguments for the method call or expression shown on this line.
                    + oldPosition + ".");
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Changes the player's board position by the number of spaces supplied.
        currentPlayer.move(roll);

        // Provides the next part of the expression or declaration used by this class.
        String message = currentPlayer.getName() + " rolled " + roll
                // Provides the next part of the expression or declaration used by this class.
                + " and moved from space " + oldPosition
                // Reads a value from the object so the surrounding code can use it.
                + " to space " + currentPlayer.getPosition() + ".";

        // Provides the next part of the expression or declaration used by this class.
        SpecialSpace special = specialSpaces.findBySpaceNumber(
                // Continues the arguments for the method call or expression shown on this line.
                currentPlayer.getPosition()
        // Continues the arguments for the method call or expression shown on this line.
        );

        // Checks this condition and runs the following block only when the condition is true.
        if (special != null) {
            // Reads a value from the object so the surrounding code can use it.
            int beforeEffect = currentPlayer.getPosition();
            // Calls special.applyEffect to perform the operation indicated by its method name.
            special.applyEffect(currentPlayer);

            // Continues the arguments for the method call or expression shown on this line.
            message += "\nSPECIAL SPACE " + special.getSpaceNumber()
                    // Provides the next part of the expression or declaration used by this class.
                    + " " + special.getSymbol() + ": "
                    // Reads a value from the object so the surrounding code can use it.
                    + special.getDescription();

            // Checks this condition and runs the following block only when the condition is true.
            if (currentPlayer.getSkipTurn()) {
                // Continues the arguments for the method call or expression shown on this line.
                message += " " + currentPlayer.getName()
                        // Completes this statement as part of the current method's operation.
                        + " will skip their next turn.";
            // Checks this additional condition only if the preceding if/else-if condition was false.
            } else if (currentPlayer.getPosition() != beforeEffect) {
                // Provides the next part of the expression or declaration used by this class.
                message += " New position: "
                        // Reads a value from the object so the surrounding code can use it.
                        + currentPlayer.getPosition() + ".";
            // Ends the current method, constructor, loop, conditional, or class block.
            }
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Checks this condition and runs the following block only when the condition is true.
        if (currentPlayer.getPosition() == FINAL_SPACE) {
            // Stores the result of the expression on the right in winner.
            winner = currentPlayer;

            // Checks this condition and runs the following block only when the condition is true.
            if (currentPlayer == player) {
                // Increases this counter by one to record another completed item or event.
                playerWins++;
            // Runs this alternative block when the preceding if condition was false.
            } else {
                // Increases this counter by one to record another completed item or event.
                computerWins++;
            // Ends the current method, constructor, loop, conditional, or class block.
            }

            // Continues the arguments for the method call or expression shown on this line.
            message += "\n" + currentPlayer.getName()
                    // Completes this statement as part of the current method's operation.
                    + " reached space 50 and wins!";
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Sends this value back to the code that called the method and ends the current method.
        return new TurnResult(roll, message);
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getPlayer method or constructor so other classes can use this operation.
    public Player getPlayer() {
        // Sends this value back to the code that called the method and ends the current method.
        return player;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getComputer method or constructor so other classes can use this operation.
    public Player getComputer() {
        // Sends this value back to the code that called the method and ends the current method.
        return computer;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getWinner method or constructor so other classes can use this operation.
    public Player getWinner() {
        // Sends this value back to the code that called the method and ends the current method.
        return winner;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public isGameOver method or constructor so other classes can use this operation.
    public boolean isGameOver() {
        // Sends this value back to the code that called the method and ends the current method.
        return winner != null;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getPlayerWins method or constructor so other classes can use this operation.
    public int getPlayerWins() {
        // Sends this value back to the code that called the method and ends the current method.
        return playerWins;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getComputerWins method or constructor so other classes can use this operation.
    public int getComputerWins() {
        // Sends this value back to the code that called the method and ends the current method.
        return computerWins;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getSpecialSpaces method or constructor so other classes can use this operation.
    public MyLinkedList<SpecialSpace> getSpecialSpaces() {
        // Sends this value back to the code that called the method and ends the current method.
        return specialSpaces;
    // Ends the current method, constructor, loop, conditional, or class block.
    }
// Ends the current method, constructor, loop, conditional, or class block.
}
