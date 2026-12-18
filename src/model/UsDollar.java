/*
 * TCSS 305 = Assignment 6: Craps!
 */

package model;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * A whole number of US dollars that displays itself as currency, like "$1,000".
 *
 * @param myAmount the number of dollars
 * @author Sergio Mijares
 * @version Winter 2026
 */
public record UsDollar(int myAmount) implements Comparable<UsDollar>
{
    /** Formats amounts as US currency with no cents. */
    private final static NumberFormat MY_CURRENCY_FORMAT = createFormat();

    /**
     * Formats the amount as US currency.
     *
     * @return the amount with a dollar sign and commas and no cents, like "$1,000"
     */
    @Override
    public String toString()
    {
        return MY_CURRENCY_FORMAT.format(myAmount);
    }

    /**
     * Compares two amounts. Larger amounts are ordered before smaller ones.
     *
     * @param theOtherDollar the amount to compare against
     * @return a negative number if this amount is larger, a positive number
     *         if it is smaller, or 0 if they are equal
     */
    @Override
    public int compareTo(UsDollar theOtherDollar)
    {
        return theOtherDollar.myAmount - myAmount;
    }

    /**
     * Creates the currency format used by {@link #toString()}.
     *
     * @return a US currency format with no cents
     */
    private static NumberFormat createFormat()
    {
        NumberFormat format = NumberFormat.getCurrencyInstance(Locale.US);
        format.setMaximumFractionDigits(0);
        return format;
    }
}
