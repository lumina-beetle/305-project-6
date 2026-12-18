/*
 * TCSS 305 = Assignment 6: Craps!
 */

package tests;

import model.UsDollar;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for {@link UsDollar}.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
class UsDollarTest
{
    /** A dollar amount of $2,845. */
    UsDollar myDollar;
    /** A dollar amount of $7. */
    UsDollar mySecondDollar;

    /**
     * Creates the two dollar amounts used by each test.
     */
    @BeforeEach
    void setUp()
    {
        myDollar = new UsDollar(2845);
        mySecondDollar = new UsDollar(7);
    }

    /**
     * Tests that amounts are formatted with a dollar sign and commas.
     */
    @Test
    void toStringTest()
    {
        assertEquals("$2,845", myDollar.toString());
    }

    /**
     * Tests how two different amounts compare.
     */
    @Test
    void compareToTest()
    {
        assertTrue(myDollar.compareTo(mySecondDollar) < 0);
        assertTrue(mySecondDollar.compareTo(myDollar) > 0);
    }

    /**
     * Tests that the stored amount is returned unchanged.
     */
    @Test
    void myAmountTest()
    {
        assertEquals(2845, myDollar.myAmount());
    }
}