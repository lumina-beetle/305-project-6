/*
 * TCSS 305 = Assignment 6: Craps!
 */

package view;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Arrays;

/**
 * Small utilities for laying out and validating Swing components.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
public class ViewHelpers
{
    /**
     * Gives every direct child of a panel the same horizontal alignment, so
     * that BoxLayout lines them up instead of staggering them.
     *
     * @param theParent the panel whose children are aligned
     * @param theAlignment the alignment to use, such as {@link java.awt.Component#LEFT_ALIGNMENT}
     */
    public static void alignChildren(JComponent theParent, float theAlignment)
    {
        // align every component that allows it to the given alignment of the parent
        // did you know that set alignment doesn't actually align a component inside
        // a container but defines which point on a component lines up with the others
        // and, because of it, it means that if all the components are NOT of the same
        // alignment then it just decides to misalign itself for fun
        // do you hate jswing too? we can't be friends if you don't
        Arrays.stream(theParent.getComponents())
                .filter(c -> c instanceof JComponent) //
                .forEach(j -> ((JComponent) j).setAlignmentX(
                        theAlignment)
                );
    }

    /**
     * Reads a text field as an integer.
     *
     * @param theField the field to read
     * @return the field's text as an integer
     * @throws NumberFormatException if the text is not an integer
     */
    public static int parseTextfieldInt(JTextField theField)
    {
        String textToParse = theField.getText();
        return Integer.parseInt(textToParse);
    }

    /**
     * Checks that a text field holds an integer. If it does not, shows an
     * error dialog and sets the field to 0.
     *
     * @param theField the field to check
     */
    public static void validateIntTextField(JTextField theField)
    {
        try
        {
            parseTextfieldInt(theField);
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(null,
                    "Not an integer!",
                    "NumberFormatException",
                    JOptionPane.ERROR_MESSAGE
            );

            theField.setText("0");
        }
    }

    /**
     * Validates a text field now, and again whenever the user presses enter
     * in it or it loses focus.
     *
     * @param theField the field to keep validated
     * @see #validateIntTextField(JTextField)
     */
    public static void keepIntFieldsValidated(JTextField theField)
    {
        ViewHelpers.validateIntTextField(theField);
        theField.addActionListener(_ -> ViewHelpers.validateIntTextField(theField));

        theField.addFocusListener(new FocusAdapter()
        {
            /**
             * Validates the field when the user leaves it.
             *
             * @param e the focus event
             */
            @Override
            public void focusLost(FocusEvent e)
            {
                super.focusLost(e);
                ViewHelpers.validateIntTextField(theField);
            }
        });
    }
}
