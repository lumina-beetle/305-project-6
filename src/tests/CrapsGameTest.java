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

class CrapsGameTest
{
    private static final int DICE_SIZE = 6;
    CrapsGame myGame;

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

    @Test
    void diceRollTest()
    {
        assertEquals(5,
                myGame.rollDice(),
                "Actual roll sum not as expected!"
        );
    }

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

        assertTrue(win == 1, "Player did not win when they should've!");
    }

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

        assertTrue(win == 1, "Player did not win when they should've!");
    }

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

        assertTrue(loss == 1, "Player did not lose when they should've!");
    }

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

        assertTrue(loss == 1, "Player did not lose when they should've!");
    }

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

        assertTrue(loss == 1, "Player did not lose when they should've!");
    }

    @Test
    void pointGetsGivenTest()
    {
        CrapsGame game = new CrapsGame();
        List<Dice> riggedDice = List.of(
                new Dice(DICE_SIZE, new RiggedRand(List.of(5, 5))),
                new Dice(DICE_SIZE, new RiggedRand(List.of(3, 3)))
        );

        AtomicInteger point = new AtomicInteger();
        int win = game.getNumberOfWins(Actor.PLAYER);
        game.addPropertyChangeListener(
                GameProperties.POINT_UPDATED,
                event ->
                        point.set((Integer) event.getNewValue())
        );
        game.setDice(riggedDice);
        game.playRound();

        assertEquals(8, point.get(), "Point did not match expected!");
    }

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