/*
 * TCSS 305 = Assignment 6: Craps!
 */

package tests;

import model.Dice;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;
import java.util.random.RandomGenerator;

import static org.junit.jupiter.api.Assertions.*;


class DiceTest
{
    final static int DICE_SIZE = 6;
    List<Dice> myRiggedDice;

    @BeforeEach
    void setUp()
    {
        RiggedRand rig1 = new RiggedRand(3);
        RiggedRand rig2 = new RiggedRand(2);
        RiggedRand rig3 = new RiggedRand(5);
        Dice dice1 = new Dice(DICE_SIZE, rig1);
        Dice dice2 = new Dice(DICE_SIZE, rig2);
        Dice dice3 = new Dice(DICE_SIZE, rig3);

        // dice 1 always rolls 4, dice 2 always rolls 3, and dice 5 always rolls 6
        myRiggedDice = List.of(dice1, dice2, dice3);
    }

    @Test
    void hitAllSidesText()
    {
        for (int i = 0; i < DICE_SIZE; i++)
        {
            RiggedRand rig = new RiggedRand(i);
            Dice dice = new Dice(DICE_SIZE, rig);

            assertEquals(i + 1, dice.roll(), "Roll not equal to expected");
        }
    }

    @Test
    void rollAllTest()
    {
        assertEquals(
                13,
                Dice.rollAll(myRiggedDice),
                "Rolling all dice does not equal expected!"
        );
    }

    @Test
    void diceValuesAsArrayListTest()
    {
        Dice.rollAll(myRiggedDice); // dice need to have values first
        List<Integer> actual = Dice.getDiceValuesAsArrayList(myRiggedDice);
        List<Integer> expected = List.of(4, 3, 6);
        assertEquals(expected,
                actual,
                "Actual array does not match expected!");
    }
}