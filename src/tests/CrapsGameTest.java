/*
 * TCSS 305 = Assignment 6: Craps!
 */

package tests;

import model.Actor;
import model.CrapsGame;
import model.Dice;
import model.GameProperties;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for {@link CrapsGame}, using rigged dice so the outcome of each
 * round is known ahead of time.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
class CrapsGameTest
{
    /** The number of sides on each test die. */
    private static final int DICE_SIZE = 6;
    /** A game whose dice always roll 1 and 4. */
    CrapsGame myGame;

    /**
     * Creates a game whose dice always roll 1 and 4.
     */
    @BeforeEach
    void setUp()
    {
        RiggedRand rig1 = new RiggedRand(1); // rolls 1 always
        RiggedRand rig2 = new RiggedRand(4); // rolls 4 always

        Dice dice1 = new Dice(DICE_SIZE, rig1);
        Dice dice2 = new Dice(DICE_SIZE, rig2);

        myGame = new CrapsGame();
        myGame.setDice(List.of(dice1, dice2));
    }

    /**
     * Tests setting and getting the player's bank.
     */
    @Test
    void bankTests()
    {
        myGame.setBankHeld(myGame.getBankHeld() - 100);
        CrapsGame otherGame = new CrapsGame();
        otherGame.setBankHeld(2845);

        assertEquals(-100, myGame.getBankHeld());
        assertEquals(2845, otherGame.getBankHeld());
    }

    /**
     * Tests setting a bet directly and moving a bet out of the bank.
     */
    @Test
    void betTests()
    {
        CrapsGame adjustGame = new CrapsGame();

        myGame.setBankHeld(1000);
        myGame.setBet(300);
        adjustGame.setBankHeld(1000);
        adjustGame.adjustBetFromBank(300);

        assertEquals(1000, myGame.getBankHeld());
        assertEquals(300, myGame.getBet());
        assertEquals(700, adjustGame.getBankHeld());
        assertEquals(300, adjustGame.getBet());
    }

    /**
     * Tests that rolling the dice returns the sum of both faces.
     */
    @Test
    void diceRollTest()
    {
        assertEquals(5,
                myGame.rollDice(),
                "Actual roll sum not as expected!"
        );
    }

    /**
     * Tests that the player wins on a come-out roll of 7.
     */
    @Test
    void winOnSevenTest()
    {
        CrapsGame game = new CrapsGame();
        List<Dice> riggedDice = List.of(
                new Dice(DICE_SIZE, new RiggedRand(4)),
                new Dice(DICE_SIZE, new RiggedRand(3))
        );

        game.setDice(riggedDice);
        game.playRound();
        int win = game.getNumberOfWins(Actor.PLAYER);

        assertEquals(1, win, "Player did not win when they should've!");
    }

    /**
     * Tests that the player wins on a come-out roll of 11.
     */
    @Test
    void winOnElevenTest()
    {
        CrapsGame game = new CrapsGame();
        List<Dice> riggedDice = List.of(
                new Dice(DICE_SIZE, new RiggedRand(6)),
                new Dice(DICE_SIZE, new RiggedRand(5))
        );

        game.setDice(riggedDice);
        game.playRound();
        int win = game.getNumberOfWins(Actor.PLAYER);

        assertEquals(1, win, "Player did not win when they should've!");
    }

    /**
     * Tests that the house wins on a come-out roll of 2.
     */
    @Test
    void loseOnTwoTest()
    {
        CrapsGame game = new CrapsGame();
        List<Dice> riggedDice = List.of(
                new Dice(DICE_SIZE, new RiggedRand(1)),
                new Dice(DICE_SIZE, new RiggedRand(1))
        );

        game.setDice(riggedDice);
        game.playRound();
        int loss = game.getNumberOfWins(Actor.HOUSE);

        assertEquals(1, loss, "Player did not lose when they should've!");
    }

    /**
     * Tests that the house wins on a come-out roll of 3.
     */
    @Test
    void loseOnThreeTest()
    {
        CrapsGame game = new CrapsGame();
        List<Dice> riggedDice = List.of(
                new Dice(DICE_SIZE, new RiggedRand(2)),
                new Dice(DICE_SIZE, new RiggedRand(1))
        );

        game.setDice(riggedDice);
        game.playRound();
        int loss = game.getNumberOfWins(Actor.HOUSE);

        assertEquals(1, loss, "Player did not lose when they should've!");
    }

    /**
     * Tests that the house wins on a come-out roll of 12.
     */
    @Test
    void loseOnTwelveTest()
    {
        CrapsGame game = new CrapsGame();
        List<Dice> riggedDice = List.of(
                new Dice(DICE_SIZE, new RiggedRand(6)),
                new Dice(DICE_SIZE, new RiggedRand(6))
        );

        game.setDice(riggedDice);
        game.playRound();
        int loss = game.getNumberOfWins(Actor.HOUSE);

        assertEquals(1, loss, "Player did not lose when they should've!");
    }

    /**
     * Tests that a come-out roll of 8 sets the point to 8.
     */
    @Test
    void pointGetsGivenTest()
    {
        CrapsGame game = new CrapsGame();
        List<Dice> riggedDice = List.of(
                new Dice(DICE_SIZE, new RiggedRand(List.of(5, 5))),
                new Dice(DICE_SIZE, new RiggedRand(List.of(3, 3)))
        );

        AtomicInteger point = new AtomicInteger();
        game.addPropertyChangeListener(
                GameProperties.POINT_UPDATED,
                event ->
                        point.set((Integer) event.getNewValue())
        );
        game.setDice(riggedDice);
        game.playRound();

        assertEquals(8, point.get(), "Point did not match expected!");
    }

    /**
     * Tests that the player wins and the point is cleared when the point is
     * rolled again.
     */
    @Test
    void enterPointWinOnPointTest()
    {
        CrapsGame game = new CrapsGame();
        List<Dice> riggedDice = List.of(
                new Dice(DICE_SIZE, new RiggedRand(List.of(5, 5))),
                new Dice(DICE_SIZE, new RiggedRand(List.of(3, 3)))
        );

        AtomicInteger point = new AtomicInteger();
        game.addPropertyChangeListener(
                GameProperties.POINT_UPDATED,
                event ->
                        point.set((Integer) event.getNewValue())
        );
        game.setDice(riggedDice);
        game.playRound();
        game.playRound();
        int win = game.getNumberOfWins(Actor.PLAYER);

        assertEquals(0, point.get(), "Point did not match expected!");
        assertEquals(1, win, "Player did not win when they should've!");
    }

    /**
     * Tests that the house wins and the point is cleared when a 7 is rolled
     * after the point is set.
     */
    @Test
    void enterPointLoseOnSevenTest()
    {
        CrapsGame game = new CrapsGame();
        List<Dice> riggedDice = List.of(
                new Dice(DICE_SIZE, new RiggedRand(List.of(5, 4))),
                new Dice(DICE_SIZE, new RiggedRand(List.of(3, 3)))
        );

        AtomicInteger point = new AtomicInteger();
        game.addPropertyChangeListener(
                GameProperties.POINT_UPDATED,
                event ->
                        point.set((Integer) event.getNewValue())
        );
        game.setDice(riggedDice);
        game.playRound();
        game.playRound();
        int loss = game.getNumberOfWins(Actor.HOUSE);

        assertEquals(0, point.get(), "Point did not match expected!");
        assertEquals(1, loss, "Player did not win when they should've!");
    }
}