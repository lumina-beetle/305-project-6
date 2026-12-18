/*
 * TCSS 305 = Assignment 6: Craps!
 */

package model;

import java.util.List;
import java.util.random.RandomGenerator;
import java.util.stream.Collectors;

/**
 * A single die that remembers the last face it rolled.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
public class Dice
{
    /** The source of randomness used for every roll. */
    private final RandomGenerator myRandom;

    /** The number of sides on this die. */
    final private int mySize;

    /** The face shown by the most recent roll, or 0 if the die has not been rolled. */
    private int myLastResult;

    /**
     * Creates a die.
     *
     * @param theSize the number of sides on the die
     * @param theRandom the generator used to pick each roll
     */
    public Dice(int theSize, RandomGenerator theRandom)
    {
        mySize = theSize;
        myRandom = theRandom;
    }

    /**
     * Rolls the die and remembers the result.
     *
     * @return the face rolled, from 1 to the number of sides
     */
    public int roll()
    {
        myLastResult = myRandom.nextInt(mySize) + 1;
        return myLastResult;
    }

    /**
     * Rolls every die in the list.
     *
     * @param theListOfDice the dice to roll
     * @return the sum of all the faces rolled, or 0 if the list is empty
     */
    public static int rollAll(List<Dice> theListOfDice)
    {
        int sum = 0;
        for(Dice dice : theListOfDice)
        {
            sum += dice.roll();
        }

        return sum;
    }

    /**
     * Gets the last face each die rolled, without rolling them.
     *
     * @param theListOfDice the dice to read
     * @return each die's last face in the same order as the given list,
     *         with 0 for any die that has not been rolled
     */
    public static List<Integer> getDiceValuesAsArrayList(List<Dice> theListOfDice)
    {
        return theListOfDice.stream()
                .map(d -> d.myLastResult)
                .collect(Collectors.toList());
    }
}
