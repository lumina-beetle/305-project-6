package controller;

import view.CrapsView;

import javax.swing.*;

public class CrapsEntry
{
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
