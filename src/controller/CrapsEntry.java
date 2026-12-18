/*
 * TCSS 305 = Assignment 6: Craps!
 */

package controller;

import view.CrapsView;

import javax.swing.*;

/**
 * Starts the craps game.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
public class CrapsEntry
{
    /**
     * Creates the controller and view and shows the window.
     *
     * @param theArgs command line arguments, which are ignored
     */
    public static void main(String[] theArgs)
    {
        CrapsController controller = new CrapsController();

        SwingUtilities.invokeLater(() ->
        {
            CrapsView view = new CrapsView();

            view.setLocationRelativeTo(null);
            view.setVisible(true);

            controller.assignView(view);
        });
    }
}
