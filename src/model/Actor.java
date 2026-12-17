package model;

public class Actor
{
    private String myName;
    private int myNumberOfWins;

    public Actor(String theName)
    {
        myName = theName;
        myNumberOfWins = 0;
    }

    public int getNumberOfWins()
    {
        return myNumberOfWins;
    }

    public void reset()
    {
        myNumberOfWins = 0;
    }
}
