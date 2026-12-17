package model;

public class Bank
{
    private int myStoredCash;

    public Bank(int theStoredCash)
    {
        setStoredCash(theStoredCash);
    }

    public void setStoredCash(int theNewValue)
    {
        myStoredCash = theNewValue;
    }

    public void adjustStoredCash(int theAmount)
    {
        setStoredCash(myStoredCash - theAmount);
    }
}
