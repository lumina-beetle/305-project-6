package controller;

import model.CrapsModel;
import view.CrapsView;

import javax.swing.*;

public class CrapsController
{
    public static void main(String[] theArgs)
    {
        CrapsModel model = new CrapsModel();

        SwingUtilities.invokeLater(() ->
        {
            CrapsView view = new CrapsView();
            view.setLocationRelativeTo(null);
            view.setVisible(true);
        });

    }
}
