/*
 * TCSS 305 = Assignment 6: Craps!
 */

package tests;

import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

/**
 * A fake random number generator for tests. It returns a fixed sequence of
 * values, looping back to the start when it runs out, so dice rolls can be
 * predicted. Values are given as die faces (1 based) and shifted down by
 * one, since {@link model.Dice} adds one to whatever it is given.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
class RiggedRand implements RandomGenerator
{
    /** The values to return, already shifted down by one. */
    List<Integer> mySequence;
    /** The index of the next value to return. */
    int myCurrentElement;

    /**
     * Creates a generator that always returns the same face.
     *
     * @param theRig the face every roll should land on
     */
    RiggedRand(int theRig)
    {
        this(new ArrayList<>(List.of(theRig)));
    }

    /**
     * Creates a generator that returns the given faces in order, then repeats.
     *
     * @param theRiggedSequence the faces to roll, in order
     */
    RiggedRand(List<Integer> theRiggedSequence)
    {
        theRiggedSequence = new ArrayList<>(theRiggedSequence); // make mutable
        // we shift the integer by one here so we don't have to deal with
        // the mental overhead of it in the tests themselves
        theRiggedSequence.replaceAll(integer -> integer - 1);
        mySequence = theRiggedSequence;
    }

    /**
     * Returns the next value in the sequence.
     *
     * @return the next rigged value
     */
    @Override
    public long nextLong()
    {
        return mySequence.get(currentElement());
    }

    /**
     * Returns the next value in the sequence.
     *
     * @return the next rigged value
     */
    @Override
    public int nextInt()
    {
        return mySequence.get(currentElement());
    }

    /**
     * Moves to the next position in the sequence, looping back to the start
     * after the last value.
     *
     * @return the index of the value to return now
     */
    private int currentElement()
    {
        int current = myCurrentElement++;
        if(myCurrentElement >= mySequence.size())
        {
            myCurrentElement = 0;
        }

        return current;
    }

    /**
     * Returns the next value in the sequence, ignoring the bound.
     *
     * @param bound ignored; the rigged sequence decides the value
     * @return the next rigged value
     */
    @Override
    public int nextInt(int bound)
    {
        return nextInt();
    }
}