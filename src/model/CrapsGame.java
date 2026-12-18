/*
 * TCSS 305 = Assignment 6: Craps!
 */

package model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * The rules and state of a game of craps. Changes are announced to listeners
 * using the property names in {@link GameProperties}.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
public class CrapsGame
{
    /** Sums that win for the player on the come out roll. */
    public static final Set<Integer> FIRST_ROUND_PLAYER_WIN_NUMBERS = Set.of(7, 11);

    /** Sums that win for the house on the come out roll. */
    public static final Set<Integer> FIRST_ROUND_HOUSE_WIN_NUMBERS = Set.of(2, 3, 12);

    /** The sum that wins for the house once a point has been set. */
    public static final int SECOND_ROUND_HOUSE_WINNING_NUMBER = 7;

    /** Sends property change events to listeners. */
    private final PropertyChangeSupport myPcs = new PropertyChangeSupport(this);

    /** The dice rolled each round. */
    private List<Dice> myGameDice = new ArrayList<>();

    /** The money the player has that is not being bet. */
    private int myBankHeld;

    /** The money the player currently has bet. */
    private int myBet;

    /** The number of rounds the player has won. */
    private int myPlayerWins;

    /** The number of rounds the house has won. */
    private int myHouseWins;

    /** The point the player is trying to roll, or 0 if there is no point. */
    private int myCurrentPoint;

    /**
     * Creates a game with an empty bank, no bet, no dice and no point.
     */
    public CrapsGame()
    {
        setBankHeld(0);
    }

    /**
     * Replaces the player's bank and fires {@link GameProperties#BANK_HELD_CHANGED}.
     *
     * @param theAmount the new bank amount
     */
    public void setBankHeld(int theAmount)
    {
        int oldHeld = myBankHeld;
        myBankHeld = theAmount;
        myPcs.firePropertyChange(GameProperties.BANK_HELD_CHANGED, oldHeld, myBankHeld);
    }

    /**
     * Gets the money the player has that is not being bet.
     *
     * @return the bank amount
     */
    public int getBankHeld()
    {
        return myBankHeld;
    }

    /**
     * Replaces the bet without touching the bank, and fires
     * {@link GameProperties#BET_ADJUSTED}.
     *
     * @param theNewBet the new bet
     */
    public void setBet(int theNewBet)
    {
        myBet = theNewBet;
        myPcs.firePropertyChange(GameProperties.BET_ADJUSTED, null, myBet);
    }

    /**
     * Moves money from the bank onto the bet. If the bank does not have
     * enough money, nothing changes.
     *
     * @param theNewBet the amount to add to the bet
     * @return true if the bet was added, false if the bank could not cover it
     */
    public boolean adjustBetFromBank(int theNewBet)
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

    /**
     * Adds a listener for a single property.
     *
     * @param theProperty the property to listen for, from {@link GameProperties}
     * @param theListener the listener to add
     */
    public void addPropertyChangeListener(String theProperty, PropertyChangeListener theListener)
    {
        myPcs.addPropertyChangeListener(theProperty, theListener);
    }

    /**
     * Adds a listener for every property.
     *
     * @param theListener the listener to add
     */
    public void addPropertyChangeListener(PropertyChangeListener theListener) {
        myPcs.addPropertyChangeListener(theListener);
    }

    /**
     * Removes a listener that was added for every property.
     *
     * @param theListener the listener to remove
     */
    public void removePropertyChangeListener(PropertyChangeListener theListener) {
        myPcs.removePropertyChangeListener(theListener);
    }

    /**
     * Removes a listener that was added for a single property.
     *
     * @param theProperty the property the listener was added for
     * @param theListener the listener to remove
     */
    public void removePropertyChangeListener(String theProperty, PropertyChangeListener theListener)
    {
        myPcs.removePropertyChangeListener(theProperty, theListener);

    }

    /**
     * Rolls the dice once and applies the rules of craps.
     * <p>
     * With no point, a 7 or 11 wins for the player, a 2, 3 or 12 wins for the
     * house, and any other sum becomes the point. With a point, rolling the
     * point wins for the player, rolling a 7 wins for the house, and any other
     * sum does nothing. The point is cleared once someone wins it.
     */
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
            setPoint(0);
            actorWins(winningActor);
        }

    }

    /**
     * Sets the point and fires {@link GameProperties#POINT_UPDATED}.
     *
     * @param thePoint the new point, or 0 to clear it
     */
    private void setPoint(int thePoint)
    {
        myCurrentPoint = thePoint;
        myPcs.firePropertyChange(
                GameProperties.POINT_UPDATED,
                null,
                myCurrentPoint
        );
    }

    /**
     * Rolls every die and fires {@link GameProperties#DICE_ROLLED}.
     *
     * @return the sum of the dice
     */
    public int rollDice()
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


    /**
     * Gives a round to the winner. A player win pays twice the bet into the
     * bank. Fires {@link GameProperties#PLAYER_WON} or
     * {@link GameProperties#HOUSE_WON}, then {@link GameProperties#GAME_OVER}
     * if the bank is empty.
     *
     * @param theActor the winner of the round
     */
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

    /**
     * Replaces the dice used by the game. The list is copied, so later changes
     * to it do not affect the game.
     *
     * @param theDice the dice to roll each round
     */
    public void setDice(List<Dice> theDice)
    {
        myGameDice.clear();
        myGameDice.addAll(theDice);
    }

    /**
     * Starts a new session. Empties the bank and the bet, sets both win counts
     * to 0 and clears the point, firing an event for each.
     */
    public void reset()
    {
        setBankHeld(0);
        myPlayerWins = 0;
        myHouseWins = 0;

        setWins(0, 0);
        setPoint(0);
        setBet(0);
    }

    /**
     * Sets both win counts and fires {@link GameProperties#WIN_TOTALS_CHANGED}.
     *
     * @param theHouseWins the house's new win count
     * @param thePlayerWins the player's new win count
     */
    private void setWins(int theHouseWins, int thePlayerWins)
    {
        myHouseWins = theHouseWins;
        myPlayerWins = thePlayerWins;

        List<Integer> wins = List.of(theHouseWins, thePlayerWins);
        myPcs.firePropertyChange(GameProperties.WIN_TOTALS_CHANGED,
                null,
                wins);
    }

    /**
     * Gets the money the player currently has bet.
     *
     * @return the bet
     */
    public int getBet()
    {
        return myBet;
    }

    /**
     * Gets the number of wins from either the player or the house.
     * @param theActorToGet the actor to get the wins of
     * @return the wins of the provided actor
     */
    public int getNumberOfWins(Actor theActorToGet)
    {
        return theActorToGet == Actor.PLAYER ? myPlayerWins : myHouseWins;
    }
}
