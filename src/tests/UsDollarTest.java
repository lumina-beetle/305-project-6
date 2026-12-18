/*
 * TCSS 305 = Assignment 6: Craps!
 */

package tests;

import model.UsDollar;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsDollarTest
{
    UsDollar myDollar;
    UsDollar mySecondDollar;

    @BeforeEach
    void setUp()
    {
        myDollar = new UsDollar(2845);
        mySecondDollar = new UsDollar(7);
    }

    @Test
    void toStringTest()
    {
        assertEquals("$2,845", myDollar.toString());
    }

    @Test
    void compareToTest()
    {
        assertTrue(myDollar.compareTo(mySecondDollar) < 0);
        assertTrue(mySecondDollar.compareTo(myDollar) > 0);
    }

    @Test
    void myAmountTest()
    {
        assertEquals(2845, myDollar.myAmount());
    }
}