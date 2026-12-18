/*
 * TCSS 305 = Assignment 6: Craps!
 */

package model;

/**
 * The property names fired by {@link CrapsGame}. Listeners use these names
 * to subscribe to the events they care about.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
public class GameProperties
{
    /** Fired when the bank changes. The old and new values are the bank amounts. */
    public static final String BANK_HELD_CHANGED = "bank_held_changed";

    /**
     * Fired when the win totals are set all at once, such as on a reset.
     * The new value is a list of the house wins followed by the player wins.
     */
    public static final String WIN_TOTALS_CHANGED = "win_totals_changed";

    /** Fired on every roll. The new value is a list of each die's face. */
    public static final String DICE_ROLLED = "dice_rolled";

    /** Fired when the bet changes. The new value is the current bet. */
    public static final String BET_ADJUSTED = "bet_adjusted";

    /** Fired when the player wins. The old and new values are the player's win count. */
    public static final String PLAYER_WON = "player_won";

    /** Fired when the house wins. The old and new values are the house's win count. */
    public static final String HOUSE_WON = "house_won";

    /** Fired when the point changes. The new value is the point, or 0 if there is no point. */
    public static final String POINT_UPDATED = "point_updated";

    /** Fired after a round is won if the player has no money left. Carries no values. */
    public static final String GAME_OVER = "game_over";
}
