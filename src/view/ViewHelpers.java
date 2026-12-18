package view;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Arrays;

public class ViewHelpers
{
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

    public static int parseTextfieldInt(JTextField theField)
    {
        String textToParse = theField.getText();
        return Integer.parseInt(textToParse);
    }

    public static void validateIntTextField(JTextField theField)
    {
        String original = theField.getText();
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

    public static void keepIntFieldsValidated(JTextField theField)
    {
        ViewHelpers.validateIntTextField(theField);
        theField.addActionListener(event -> {
                ViewHelpers.validateIntTextField(theField);
        });

        theField.addFocusListener(new FocusAdapter()
        {
            @Override
            public void focusLost(FocusEvent e)
            {
                super.focusLost(e);
                ViewHelpers.validateIntTextField(theField);
            }
        });
    }
}
