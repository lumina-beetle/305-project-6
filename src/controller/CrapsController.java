package controller;

import model.Actor;
import model.CrapsGame;
import model.Dice;
import model.GameProperties;
import view.CrapsView;

import javax.swing.*;
import java.util.List;
import java.util.Random;

public class CrapsController
{
    private static final int NUMBER_OF_DICE_SIDES = 6;

    private CrapsGame myGame;
    private CrapsView myView;
    private Random myRandom;


    public CrapsController()
    {
        myRandom = new Random();
        myGame = new CrapsGame();
    }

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

    private void reset()
    {
        myGame.reset();
        myView.setToDefaultState();
    }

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

    public void playAgain()
    {
        myGame.setBet(0);
        myView.playAnotherRound();
    }

    public void bet(int theAmountToAdd)
    {

    }
}
