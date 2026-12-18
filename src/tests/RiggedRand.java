package tests;

import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

class RiggedRand implements RandomGenerator
{
    List<Integer> mySequence;
    int myCurrentElement;

    RiggedRand(int theRig)
    {
        this(new ArrayList<>(List.of(theRig)));
    }

    RiggedRand(List<Integer> theRiggedSequence)
    {
        theRiggedSequence = new ArrayList<>(theRiggedSequence); // make mutable
        // we shift the integer by one here so we don't have to deal with
        // the mental overhead of it in the tests themselves
        theRiggedSequence.replaceAll(integer -> integer - 1);
        mySequence = theRiggedSequence;
    }

    @Override
    public long nextLong()
    {
        return mySequence.get(currentElement());
    }

    @Override
    public int nextInt()
    {
        return mySequence.get(currentElement());
    }

    private int currentElement()
    {
        int current = myCurrentElement++;
        if(myCurrentElement >= mySequence.size())
        {
            myCurrentElement = 0;
        }

        return current;
    }

    @Override
    public int nextInt(int bound)
    {
        return nextInt();
    }
}