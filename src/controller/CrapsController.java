package controller;

import model.Game;
import view.CrapsView;

import javax.swing.*;

public class CrapsController
{

    private static CrapsController instance;
    private static CrapsView myView;

    public CrapsController()
    {
        if(instance == null)
        {
            instance = this;
        }
    }

    public static void main(String[] theArgs)
    {
        Game model = new Game();
        CrapsController instance = new CrapsController();

        SwingUtilities.invokeLater(() ->
        {
            myView = new CrapsView();
            myView.setLocationRelativeTo(null);
            myView.setVisible(true);

            myView.addStartItemListener(instance::startGame);
            myView.addRollListener(instance::roll);
            myView.addPlayAgainListener(instance::playAgain);
            myView.addSetBankListener(instance::setBank);
            myView.addBetListener(instance::bet);
            myView.addResetListener(instance::reset);
        });

    }

    public void startGame()
    {
        System.out.println("Hello world");
    }

    public void roll()
    {

    }

    public void playAgain()
    {

    }

    public void setBank(int theBankAmount)
    {

    }

    public void bet(int theAmountToAdd)
    {

    }

    public void reset()
    {

    }
}
