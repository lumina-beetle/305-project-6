package model;

import java.util.List;
import java.util.random.RandomGenerator;
import java.util.stream.Collectors;

public class Dice
{
    private final RandomGenerator myRandom;
    final private int mySize;
    private int myLastResult;

    public Dice(int theSize, RandomGenerator theRandom)
    {
        mySize = theSize;
        myRandom = theRandom;
    }

    public int roll()
    {
        myLastResult = myRandom.nextInt(mySize) + 1;
        return myLastResult;
    }

    public static int rollAll(List<Dice> theListOfDice)
    {
        int sum = 0;
        for(Dice dice : theListOfDice)
        {
            sum += dice.roll();
        }

        return sum;
    }

    public static List<Integer> getDiceValuesAsArrayList(List<Dice> theListOfDice)
    {
        return theListOfDice.stream()
                .map(d -> d.myLastResult)
                .collect(Collectors.toList());
    }
}
