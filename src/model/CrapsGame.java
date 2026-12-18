package model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class CrapsGame
{
    public static final Set<Integer> FIRST_ROUND_PLAYER_WIN_NUMBERS = Set.of(7, 11);
    public static final Set<Integer> FIRST_ROUND_HOUSE_WIN_NUMBERS = Set.of(2, 3, 12);
    public static final int SECOND_ROUND_HOUSE_WINNING_NUMBER = 7;

    private final PropertyChangeSupport myPcs = new PropertyChangeSupport(this);
    private List<Dice> myGameDice = new ArrayList<>();
    private int myBankHeld;
    private int myBet;

    private int myPlayerWins;
    private int myHouseWins;
    private int myCurrentPoint;

    public CrapsGame()
    {
        setBankHeld(0);
    }

    public void setBankHeld(int theAmount)
    {
        int oldHeld = myBankHeld;
        myBankHeld = theAmount;
        myPcs.firePropertyChange(GameProperties.BANK_HELD_CHANGED, oldHeld, myBankHeld);
    }

    public int getBankHeld()
    {
        return myBankHeld;
    }

    public void setBet(int theNewBet)
    {
        myBet = theNewBet;
        myPcs.firePropertyChange(GameProperties.BET_ADJUSTED, null, myBet);
    }
    public boolean tryAdjustBet(int theNewBet)
    {
        if(myBankHeld - theNewBet < 0)
        {
            return false;
        }

        int oldBet = myBet;
        myBet += theNewBet;
        setBankHeld(myBankHeld - theNewBet);

        myPcs.firePropertyChange(GameProperties.BET_ADJUSTED, oldBet, myBet);
        return true;
    }

    public void addPropertyChangeListener(String theProperty, PropertyChangeListener theListener)
    {
        myPcs.addPropertyChangeListener(theProperty, theListener);
    }

    public void addPropertyChangeListener(PropertyChangeListener theListener) {
        myPcs.addPropertyChangeListener(theListener);
    }

    public void removePropertyChangeListener(PropertyChangeListener theListener) {
        myPcs.removePropertyChangeListener(theListener);
    }

    public void removePropertyChangeListener(String theProperty, PropertyChangeListener theListener)
    {
        myPcs.removePropertyChangeListener(theProperty, theListener);

    }

    public void playRound()
    {
        int sum = rollDice();
        if(myCurrentPoint == 0)
        {
            if (FIRST_ROUND_PLAYER_WIN_NUMBERS.contains(sum))
            {
                actorWins(Actor.PLAYER);
                return;
            } else if (FIRST_ROUND_HOUSE_WIN_NUMBERS.contains(sum))
            {
                actorWins(Actor.HOUSE);
                return;
            }

            setPoint(sum);
        }
        else
        {
            if (sum != myCurrentPoint &&
                    sum != SECOND_ROUND_HOUSE_WINNING_NUMBER)
                return;

            Actor winningActor = sum == myCurrentPoint ? Actor.PLAYER : Actor.HOUSE;
            actorWins(winningActor);
            setPoint(0);
        }

    }

    private void setPoint(int sum)
    {
        myCurrentPoint = sum;
        myPcs.firePropertyChange(
                GameProperties.POINT_UPDATED,
                null,
                myCurrentPoint
        );
    }

    private int rollDice()
    {
        List<Integer> previous = Dice.getDiceValuesAsArrayList(myGameDice);
        int sum = Dice.rollAll(myGameDice);
        myPcs.firePropertyChange(
                GameProperties.DICE_ROLLED,
                null, // if the dice rolls the same then the event doesn't fire
                Dice.getDiceValuesAsArrayList(myGameDice)
        );

        return sum;
    }


    private void actorWins(Actor theActor)
    {
        boolean playerWon = theActor == Actor.PLAYER;

        int oldWins = playerWon ? myPlayerWins : myHouseWins;
        int newWins;
        if(playerWon)
        {
            setBankHeld(myBankHeld + (myBet * 2));

            myPlayerWins++;
            newWins = myPlayerWins;
        }
        else
        {
            myHouseWins++;
            newWins = myHouseWins;
        }

        String winnerProperty = playerWon ?
                GameProperties.PLAYER_WON :
                GameProperties.HOUSE_WON;

        myPcs.firePropertyChange(winnerProperty,
                oldWins,
                newWins);

        if(myBankHeld <= 0)
        {
            myPcs.firePropertyChange(GameProperties.GAME_OVER,
                    null,
                    null);
        }
    }

    public void setDice(List<Dice> theDice)
    {
        myGameDice.clear();
        myGameDice.addAll(theDice);
    }

    public void reset()
    {
        setBankHeld(0);
        myPlayerWins = 0;
        myHouseWins = 0;

        setWins(0, 0);
        setPoint(0);
        setBet(0);
    }

    private void setWins(int theHouseWins, int thePlayerWins)
    {
        myHouseWins = theHouseWins;
        myPlayerWins = thePlayerWins;

        List<Integer> wins = List.of(theHouseWins, thePlayerWins);
        myPcs.firePropertyChange(GameProperties.WIN_TOTALS_CHANGED,
                null,
                wins);
    }

    public int getBet()
    {
        return myBet;
    }

}
