package tests;

import model.CrapsGame;
import model.Dice;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CrapsGameTest
{
    private static final int DICE_SIZE = 6;
    CrapsGame myGame;

    @BeforeEach
    void setUp()
    {
        RiggedRand rig1 = new RiggedRand(0); // rolls 1
        RiggedRand rig2 = new RiggedRand(3); // rolls 4
        RiggedRand rig3 = new RiggedRand(2); // rolls 3
        RiggedRand rig4 = new RiggedRand(3); // rolls 4

        Dice dice1 = new Dice(DICE_SIZE, rig1);
        Dice dice2 = new Dice(DICE_SIZE, rig2);
        Dice dice3 = new Dice(DICE_SIZE, rig3);
        Dice dice4 = new Dice(DICE_SIZE, rig4);

        myGame = new CrapsGame();
        myGame.setDice(List.of(dice1, dice2, dice3, dice4));
    }

    @Test
    void bankTests()
    {
        myGame.setBankHeld(myGame.getBankHeld() - 100);
        CrapsGame otherGame = new CrapsGame();
        otherGame.setBankHeld(2845);

        assertEquals(-100, myGame.getBankHeld());
        assertEquals(2845, otherGame.getBankHeld());
    }

    @Test
    void diceRollTest()
    {
        assertEquals(12, myGame.rollDice(), "");
    }

    @Test
    void playerWinsTest()
    {
    }

    @Test
    void setBankHeld()
    {
    }

    @Test
    void getBankHeld()
    {
    }

    @Test
    void setBet()
    {
    }

    @Test
    void tryAdjustBet()
    {
    }

    @Test
    void addPropertyChangeListener()
    {
    }

    @Test
    void testAddPropertyChangeListener()
    {
    }

    @Test
    void removePropertyChangeListener()
    {
    }

    @Test
    void testRemovePropertyChangeListener()
    {
    }

    @Test
    void playRound()
    {
    }

    @Test
    void setDice()
    {
    }

    @Test
    void reset()
    {
    }

    @Test
    void getBet()
    {
    }
}