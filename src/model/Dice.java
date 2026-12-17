package model;

import java.util.Random;
import java.util.random.RandomGenerator;

public class Dice
{
    private final RandomGenerator myRandom;
    private int mySize;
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
}
