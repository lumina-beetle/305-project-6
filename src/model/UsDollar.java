package model;

import java.text.NumberFormat;
import java.util.Locale;

public record UsDollar(int myAmount) implements Comparable<UsDollar>
{
    private final static NumberFormat MY_CURRENCY_FORMAT = createFormat();

    @Override
    public String toString()
    {
        return MY_CURRENCY_FORMAT.format(myAmount);
    }

    @Override
    public int compareTo(UsDollar theOtherDollar)
    {
        return theOtherDollar.myAmount - myAmount;
    }

    private static NumberFormat createFormat()
    {
        NumberFormat format = NumberFormat.getCurrencyInstance(Locale.US);
        format.setMaximumFractionDigits(0);
        return format;
    }
}
