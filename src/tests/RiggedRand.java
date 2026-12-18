package tests;

import java.util.random.RandomGenerator;

class RiggedRand implements RandomGenerator
{
    int myRig;

    RiggedRand(int theRig)
    {
        myRig = theRig;
    }

    @Override
    public long nextLong()
    {
        return myRig;
    }

    @Override
    public int nextInt()
    {
        return myRig;
    }

    @Override
    public int nextInt(int bound)
    {
        return nextInt();
    }
}