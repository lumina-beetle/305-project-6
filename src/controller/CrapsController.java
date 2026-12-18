/*
 * TCSS 305 = Assignment 6: Craps!
 */

package controller;

import model.Actor;
import model.CrapsGame;
import model.Dice;
import model.GameProperties;
import view.CrapsView;

import javax.swing.*;
import java.util.List;
import java.util.Random;

/**
 * Connects the craps game to its window. Turns user actions in the view into
 * calls on the game, and game events into updates on the view.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
public class CrapsController
{
    /** The number of sides on each die. */
    private static final int NUMBER_OF_DICE_SIDES = 6;

    /** The game being played. */
    private CrapsGame myGame;

    /** The window showing the game. */
    private CrapsView myView;

    /** The source of randomness shared by the dice. */
    private Random myRandom;


    /**
     * Creates a controller with a new game. A view must be given with
     * {@link #assignView(CrapsView)} before the game can be played.
     */
    public CrapsController()
    {
        myRandom = new Random();
        myGame = new CrapsGame();
    }

    /**
     * Connects a view to the game in both directions.
     *
     * @param theView the window to control
     */
    public void assignView(CrapsView theView)
    {
        myView = theView;

        myView.addStartItemListener(this::tryStartGame);
        myView.addRollListener(myGame::playRound);
        myView.addPlayAgainListener(this::playAgain);
        myView.addSetBankListener(this::setBankHeld);
        myView.addBetListener(amount -> {
            myGame.tryAdjustBet(amount);
        });
        myView.addResetListener(this::reset);

        wireGameListeners();
    }

    /**
     * Starts a new session in both the game and the view.
     */
    private void reset()
    {
        myGame.reset();
        myView.setToDefaultState();
    }

    /**
     * Sets the player's bank and locks the bank controls. Shows an error
     * instead if the amount is not positive.
     *
     * @param theAmount the bank the player entered
     */
    private void setBankHeld(int theAmount)
    {
        if(theAmount <= 0)
        {
            myView.showError("Bank must be more than 0!");
            return;
        }

        myGame.setBankHeld(theAmount);
        myView.disableBank();
    }

    /**
     * Subscribes the view to every game event it displays.
     */
    private void wireGameListeners()
    {
        myGame.addPropertyChangeListener(
                GameProperties.BANK_HELD_CHANGED,
                myView::setBank
        );
        myGame.addPropertyChangeListener(
                GameProperties.DICE_ROLLED,
                myView::updateDiceView
        );
        myGame.addPropertyChangeListener(
                GameProperties.BET_ADJUSTED,
                myView::updateBet
        );
        myGame.addPropertyChangeListener(
                GameProperties.PLAYER_WON,
                event -> myView.actorWon(Actor.PLAYER, (int)event.getNewValue())
        );
        myGame.addPropertyChangeListener(
                GameProperties.HOUSE_WON,
                event -> myView.actorWon(Actor.HOUSE, (int)event.getNewValue())
        );
        myGame.addPropertyChangeListener(
                GameProperties.POINT_UPDATED,
                myView::updatePoint
        );
        myGame.addPropertyChangeListener(
                GameProperties.GAME_OVER,
                event -> myView.gameOver(event, myGame::reset)
        );
        myGame.addPropertyChangeListener(
                GameProperties.WIN_TOTALS_CHANGED,
                myView::updateWinTotals
        );
    }

    /**
     * Starts the game if a bank and a bet are set. Gives the game two new
     * dice and enables rolling. Shows an error instead if either is missing.
     */
    public void tryStartGame()
    {
        if(myGame.getBankHeld() <= 0)
        {
            if(myGame.getBet() <= 0)
            {
                myView.showError("Bank must be set to start the game!");
                return;
            }
        }

        if(myGame.getBet() <= 0)
        {
            myView.showError("Bet must be set to start the game!");
            return;
        }

        myGame.setDice(List.of(
                new Dice(NUMBER_OF_DICE_SIDES, myRandom),
                new Dice(NUMBER_OF_DICE_SIDES, myRandom)
        ));
        myView.runStart();
    }

    /**
     * Clears the bet and lets the player bet on another round.
     */
    public void playAgain()
    {
        myGame.setBet(0);
        myView.playAnotherRound();
    }

    /**
     * Does nothing yet. Bets are currently placed through
     * {@link CrapsGame#tryAdjustBet(int)} from the view's bet listener.
     *
     * @param theAmountToAdd the amount to add to the bet
     */
    public void bet(int theAmountToAdd)
    {

    }
}
