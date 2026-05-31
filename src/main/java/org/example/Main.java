package org.example;

import org.example.Presentation.Controller;
import org.example.Presentation.View;

/**
 * Entry point of the application.
 * Starts the GUI using Swing and initializes the MVC components.
 */
public class Main {

    /**
     * Launches the application.
     * Creates the View and Controller and displays the main window.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            View view = new View();
            Controller controller = new Controller(view);
            view.setVisible(true);
        });
    }
}