/*
 * TCSS 305 = Assignment 6: Craps!
 */

package tests;

import model.Dice;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for {@link Dice}, using rigged dice so rolls are predictable.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
class DiceTest
{
    /** The number of sides on each test die. */
    final static int DICE_SIZE = 6;
    /** Three dice that always roll 4, 3, and 6. */
    List<Dice> myRiggedDice;

    /**
     * Creates three dice that always roll 4, 3, and 6.
     */
    @BeforeEach
    void setUp()
    {
        RiggedRand rig1 = new RiggedRand(4);
        RiggedRand rig2 = new RiggedRand(3);
        RiggedRand rig3 = new RiggedRand(6);
        Dice dice1 = new Dice(DICE_SIZE, rig1);
        Dice dice2 = new Dice(DICE_SIZE, rig2);
        Dice dice3 = new Dice(DICE_SIZE, rig3);

        // dice 1 always rolls 4, dice 2 always rolls 3, and dice 5 always rolls 6
        myRiggedDice = List.of(dice1, dice2, dice3);
    }

    /**
     * Tests that a die returns whatever value its generator gives it.
     */
    @Test
    void hitAllSidesText()
    {
        for (int i = 0; i < DICE_SIZE; i++)
        {
            RiggedRand rig = new RiggedRand(i);
            Dice dice = new Dice(DICE_SIZE, rig);

            assertEquals(i, dice.roll(), "Roll not equal to expected");
        }
    }

    /**
     * Tests that rolling all the dice returns the sum of their faces.
     */
    @Test
    void rollAllTest()
    {
        assertEquals(
                13,
                Dice.rollAll(myRiggedDice),
                "Rolling all dice does not equal expected!"
        );
    }

    /**
     * Tests that each die's last roll is reported in order.
     */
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