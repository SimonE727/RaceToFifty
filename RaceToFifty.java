// Declares the package containing the Race to Fifty application classes.
package com.mycompany.racetofifty;

// Imports JavaFX's Application class, which provides the application launch mechanism.
import javafx.application.Application;

// Begins the existing documentation comment for this class.
/**
 // Explains that this class remains the original project entry point.
 * Keeps the original project entry-point class.
 // Clarifies that the actual JavaFX application startup is delegated to the Main class.
 * The JavaFX application is launched from Main.
 // Ends the documentation comment.
 */
// Declares the RaceToFifty class, preserving the original class name used by the project.
public class RaceToFifty {

    // Declares the program's main method, which the Java runtime calls when this class is started.
    public static void main(String[] args) {
        // Launches the JavaFX application by passing Main.class as the application class and forwarding the command-line arguments.
        Application.launch(Main.class, args);
    // Closes the main method.
    }
// Closes the RaceToFifty class.
}
