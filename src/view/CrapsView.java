/*
 * TCSS 305 = Assignment 6: Craps!
 */

package view;

import model.Actor;
import model.TextLoader;
import model.UsDollar;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.function.IntConsumer;

/**
 * The window for the craps game. It only displays state and reports user
 * actions; the controller decides what those actions do.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
public class CrapsView extends JFrame
{
    // files
    /** The resources file holding the rules text. */
    private static final String RULES_FILE_NAME = "rules.txt";
    /** The resources file holding the about text. */
    private static final String ABOUT_FILE_NAME = "about.txt";

    // betting
    /** The bet amounts the player can choose from. */
    private static final List<Integer> BET_PRESETS = List.of(1, 5, 10, 50, 100, 500);

    // text
    /** The title of the window. */
    private static final String WINDOW_TITLE = "Craps!";
    /** The label above the bank field. */
    private static final String BANK_LABEL_TEXT = "Bank";
    /** The text of the button that sets the bank. */
    private static final String SET_BANK_BUTTON_TEXT = "Set Bank";
    /** The label above the bet field. */
    private static final String BET_LABEL_TEXT = "Bet";
    /** The text of the button that adds the chosen amount to the bet. */
    private static final String BET_BUTTON_TEXT = "Add to bet";
    /** The text of the button that starts another round. */
    private static final String PLAY_AGAIN_BUTTON_TEXT = "Play again";
    /** The heading above the win totals. */
    private static final String WIN_TOTALS_LABEL_TEXT = "Win totals";
    /** The label beside the player's win total. */
    private static final String PLAYER_LABEL_TEXT = "Player: ";
    /** The label beside the house's win total. */
    private static final String HOUSE_LABEL_TEXT = "House: ";
    /** The text of the roll button. */
    private static final String ROLL_BUTTON_TEXT = "Roll";

    // menus
    /** The name of the help menu. */
    private static final String HELP_MENU_TEXT = "Help";
    /** The keyboard shortcut for the help menu. */
    private static final int HELP_MENU_MNEMONIC = KeyEvent.VK_H;
    /** The name of the about menu item and the title of its dialog. */
    private static final String ABOUT_STRING = "About";
    /** The name of the rules menu item and the title of its dialog. */
    private static final String RULES_STRING = "Rules";
    /** The name of the game menu. */
    private static final String GAME_MENU_TEXT = "Game";
    /** The keyboard shortcut for the game menu. */
    private static final int GAME_MENU_MNEMONIC = KeyEvent.VK_G;
    /** The name of the menu item that starts the game. */
    private static final String START_MENU_ITEM_TEXT = "Start";
    /** The name of the menu item that starts a new session. */
    private static final String RESET_MENU_ITEM_TEXT = "Reset Session";
    /** The name of the menu item that closes the game. */
    private static final String EXIT_MENU_ITEM_TEXT = "Exit";

    // layout
    /** The starting width of the window. */
    private static final int INITIAL_FRAME_WIDTH = 800;
    /** The starting height of the window. */
    private static final int INITIAL_FRAME_HEIGHT = 800;
    /** The empty space above and below the window contents. */
    private static final int MAIN_PADDING_VERTICAL = 15;
    /** The empty space left and right of the window contents. */
    private static final int MAIN_PADDING_HORIZONTAL = 25;
    /** The gap between controls in the left panel. */
    private static final int LEFT_PANEL_STRUT_HEIGHT = 8;
    /** The minimum width of buttons in the left panel. */
    private static final int LEFT_PANEL_BUTTONS_MIN_WIDTH = 32;
    /** The width of each win total field. */
    private static final int WIN_TOTAL_FIELD_WIDTH = 32;
    /** The gap between the sections of the center panel. */
    private static final int CENTER_PANEL_GAP = 8;
    /** The empty space above and below the center panel. */
    private static final int CENTER_PANEL_PADDING_VERTICAL = 0;
    /** The empty space left and right of the center panel. */
    private static final int CENTER_PANEL_PADDING_HORIZONTAL = 16;
    /** The preferred width of the dice area. */
    private static final int DRAW_PANEL_WIDTH = 320;
    /** The preferred height of the dice area. */
    private static final int DRAW_PANEL_HEIGHT = 320;
    /** The preferred width of the roll button. */
    private static final int ROLL_BUTTON_WIDTH = 256;
    /** The font used to show each die. */
    private static final Font ROLL_RESULT_FONT = new Font(Font.DIALOG, Font.PLAIN, 32);

    /** The rules shown by the help menu. */
    private final String myRulesText;
    /** The about text shown by the help menu. */
    private final String myAboutText;

    /** The menu item that starts the game. */
    private JMenuItem myStartMenuItem;
    /** The menu item that starts a new session. */
    private JMenuItem myResetMenuItem;
    /** Shows the current point. */
    private JLabel myPointLabel;
    /** The area that shows the last roll. */
    private JPanel myDicePanel;
    /** Rolls the dice. */
    private JButton myRollButton;
    /** Starts another round after one is won. */
    private JButton myPlayAgainButton;
    /** Sets the bank to the amount in the bank field. */
    private JButton mySetBankButton;
    /** Where the player enters, and then sees, their bank. */
    private JTextField myBankField;
    /** Adds the chosen amount to the bet. */
    private JButton myBetButton;
    /** Shows the current bet. */
    private JTextField myBetField;
    /** The bet amounts the player can choose from. */
    private JComboBox<UsDollar> myBetOptions;
    /** Shows the player's win count. */
    private JTextField myPlayerWinTotalField;
    /** Shows the house's win count. */
    private JTextField myHouseWinTotalField;

    /**
     * Creates the window and lays out all of its controls. Everything starts
     * disabled except the bank controls and the menus.
     *
     * @throws RuntimeException if the rules or about file cannot be found
     */
    public CrapsView()
    {
        try
        {
            myRulesText = TextLoader.read(RULES_FILE_NAME);
            myAboutText = TextLoader.read(ABOUT_FILE_NAME);
        } catch (FileNotFoundException e)
        {
            throw new RuntimeException(e);
        }

        // i dislike jswing

        setTitle(WINDOW_TITLE);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(INITIAL_FRAME_WIDTH, INITIAL_FRAME_HEIGHT);

        JPanel mainPanel = new JPanel(new BorderLayout());
        // menu code
        var menuBar = new JMenuBar();
        menuBar.add(createGameMenu());
        menuBar.add(createHelpMenu(mainPanel));
        setJMenuBar(menuBar);

        // main panels
        JPanel leftPanel = createLeftPanel();
        JPanel centerPanel = createCenterPanel();
        JPanel rightPanel = createRightPanel();

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(rightPanel, BorderLayout.EAST);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(
                MAIN_PADDING_VERTICAL, MAIN_PADDING_HORIZONTAL,
                MAIN_PADDING_VERTICAL, MAIN_PADDING_HORIZONTAL));

        add(mainPanel);
        pack();
        setMinimumSize(getSize());
    }

    /**
     * Creates the panel with the bank, bet and play again controls.
     *
     * @return the left panel
     */
    private JPanel createLeftPanel()
    {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        JLabel bankLabel = new JLabel(BANK_LABEL_TEXT);
        bankLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(bankLabel);
        {
            myBankField = new JTextField("0");
            ViewHelpers.keepIntFieldsValidated(myBankField);
            myBankField.setMaximumSize(new Dimension(Integer.MAX_VALUE, myBankField.getPreferredSize().height));
            leftPanel.add(myBankField);
            mySetBankButton = new JButton(SET_BANK_BUTTON_TEXT);
            mySetBankButton.setMaximumSize(new Dimension(
                    Integer.MAX_VALUE,
                    mySetBankButton.getPreferredSize().height
            ));
            leftPanel.add(mySetBankButton);
        }
        leftPanel.add(Box.createGlue());
        {
            JLabel betLabel = new JLabel(BET_LABEL_TEXT);
            betLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(betLabel);
        }
        {
            myBetField = new JTextField("0");
            ViewHelpers.keepIntFieldsValidated(myBetField);
            myBetField.setMaximumSize(new Dimension(Integer.MAX_VALUE, myBetField.getPreferredSize().height));
            myBetField.setEditable(false);
            leftPanel.add(myBetField);
            JComboBox<UsDollar> comboBox = new JComboBox<>();
            comboBox.setEnabled(false);
            comboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, comboBox.getPreferredSize().height));

            for (Integer option : BET_PRESETS)
            {
                comboBox.addItem(new UsDollar(option));
            }
            myBetOptions = comboBox;
            leftPanel.add(comboBox);
            leftPanel.add(Box.createVerticalStrut(LEFT_PANEL_STRUT_HEIGHT));
            myBetButton = new JButton(BET_BUTTON_TEXT);
            myBetButton.setEnabled(false);
            myBetButton.setMinimumSize(
                    new Dimension(
                            LEFT_PANEL_BUTTONS_MIN_WIDTH,
                            myBetButton.getPreferredSize().height
                    )
            );
            leftPanel.add(myBetButton);
            leftPanel.add(Box.createVerticalStrut(LEFT_PANEL_STRUT_HEIGHT));
        }
        leftPanel.add(Box.createGlue());
        myPlayAgainButton = new JButton(PLAY_AGAIN_BUTTON_TEXT);
        myPlayAgainButton.setEnabled(false);
        leftPanel.add(myPlayAgainButton);
        ViewHelpers.alignChildren(leftPanel, Component.LEFT_ALIGNMENT);

        return leftPanel;
    }

    /**
     * Creates the panel showing the win totals.
     *
     * @return the right panel
     */
    private JPanel createRightPanel()
    {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.add(new JLabel(WIN_TOTALS_LABEL_TEXT));
        JPanel playerRow = new JPanel();
        playerRow.add(new JLabel(PLAYER_LABEL_TEXT));
        myPlayerWinTotalField = new JTextField("0");
        myPlayerWinTotalField.setEditable(false);
        myPlayerWinTotalField.setPreferredSize(new Dimension(WIN_TOTAL_FIELD_WIDTH,
                myPlayerWinTotalField.getPreferredSize().height)
        );
        playerRow.add(myPlayerWinTotalField);
        rightPanel.add(playerRow);
        JPanel houseRow = new JPanel();
        houseRow.add(new JLabel(HOUSE_LABEL_TEXT));
        myHouseWinTotalField = new JTextField("0");
        myHouseWinTotalField.setEditable(false);
        myHouseWinTotalField.setPreferredSize(new Dimension(WIN_TOTAL_FIELD_WIDTH,
                myHouseWinTotalField.getPreferredSize().height)
        );
        houseRow.add(myHouseWinTotalField);
        rightPanel.add(houseRow);
        ViewHelpers.alignChildren(rightPanel, Component.LEFT_ALIGNMENT);

        return rightPanel;
    }

    /**
     * Creates the panel with the point, the dice area and the roll button.
     *
     * @return the center panel
     */
    private JPanel createCenterPanel()
    {
        JPanel centerPanel = new JPanel(new BorderLayout(CENTER_PANEL_GAP, CENTER_PANEL_GAP));
        myPointLabel = new JLabel("Point: 0");
        JPanel pointWrapper = new JPanel();
        pointWrapper.add(myPointLabel);
        centerPanel.add(pointWrapper, BorderLayout.NORTH);

        JPanel drawPanel = new JPanel(new GridBagLayout());
        drawPanel.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
        drawPanel.setPreferredSize(new Dimension(DRAW_PANEL_WIDTH, DRAW_PANEL_HEIGHT));
//        drawPanel.add(
//                dicePresentation(drawPanel, List.of(1, 2)),
//                new GridBagConstraints()
//        );
        myDicePanel = drawPanel;
        centerPanel.add(drawPanel, BorderLayout.CENTER);
        myRollButton = new JButton(ROLL_BUTTON_TEXT);
        myRollButton.setEnabled(false);
        JPanel wrapper = new JPanel();
        myRollButton.setPreferredSize(new Dimension(ROLL_BUTTON_WIDTH, myRollButton.getPreferredSize().height));
        wrapper.add(myRollButton);
        centerPanel.add(wrapper, BorderLayout.SOUTH);

        centerPanel.setBorder(BorderFactory.createEmptyBorder(
                CENTER_PANEL_PADDING_VERTICAL, CENTER_PANEL_PADDING_HORIZONTAL,
                CENTER_PANEL_PADDING_VERTICAL, CENTER_PANEL_PADDING_HORIZONTAL));
        return centerPanel;
    }

    /**
     * Clears the dice area and builds a display of the given dice. The caller
     * must add the returned panel to the dice area.
     *
     * @param drawPanel the dice area to clear
     * @param theNewDiceValues the face of each die
     * @return a panel showing each die's face
     */
    private JPanel dicePresentation(JPanel drawPanel, List<Integer> theNewDiceValues)
    {
        drawPanel.removeAll();
        JPanel resultWrapper = new JPanel();
        resultWrapper.setLayout(new BoxLayout(resultWrapper, BoxLayout.Y_AXIS));
        for(int value : theNewDiceValues)
        {
            JLabel rollResultLabel = new JLabel("Rolled " + value);
            rollResultLabel.setFont(ROLL_RESULT_FONT);
            resultWrapper.add(rollResultLabel);
            resultWrapper.add(Box.createGlue());
        }

        return resultWrapper;
    }

    /**
     * Creates the help menu with the about and rules dialogs.
     *
     * @param theParent the component the dialogs are centered on
     * @return the help menu
     */
    private JMenu createHelpMenu(Component theParent)
    {
        var helpMenu = new JMenu(HELP_MENU_TEXT);
        helpMenu.setMnemonic(HELP_MENU_MNEMONIC);

        var aboutMenuItem = new JMenuItem(ABOUT_STRING);
        aboutMenuItem.addActionListener(_ ->
                JOptionPane.showMessageDialog(theParent,
                        myAboutText,
                        ABOUT_STRING,
                        JOptionPane.INFORMATION_MESSAGE));

        var rulesMenuItem = new JMenuItem(RULES_STRING);
        rulesMenuItem.addActionListener(_ ->
                JOptionPane.showMessageDialog(theParent,
                        myRulesText,
                        RULES_STRING,
                        JOptionPane.INFORMATION_MESSAGE));

        helpMenu.add(aboutMenuItem);
        helpMenu.add(rulesMenuItem);

        return helpMenu;
    }

    /**
     * Creates the game menu with start, reset and exit items. Exit asks for
     * confirmation before closing the window.
     *
     * @return the game menu
     */
    private JMenu createGameMenu()
    {
        var gameMenu = new JMenu(GAME_MENU_TEXT);
        gameMenu.setMnemonic(GAME_MENU_MNEMONIC);


        myStartMenuItem = new JMenuItem(START_MENU_ITEM_TEXT);

        myResetMenuItem = new JMenuItem(RESET_MENU_ITEM_TEXT);


        var exitMenuItem = new JMenuItem(EXIT_MENU_ITEM_TEXT);
        exitMenuItem.addActionListener(_ ->
        {
            int result = JOptionPane.showConfirmDialog(null,
                    "Are you sure?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION);

            if(result == 0)
            {
                dispose();
            }
        });

        gameMenu.add(myStartMenuItem);
        gameMenu.add(myResetMenuItem);
        gameMenu.add(exitMenuItem);

        return gameMenu;
    }

    /**
     * Enables or disables the controls for adding to the bet.
     *
     * @param theToggle true to enable the controls, false to disable them
     */
    public void toggleBetSection(boolean theToggle)
    {
        myBetButton.setEnabled(theToggle);
        myBetOptions.setEnabled(theToggle);
    }

    // all the listeners for the controller to hook into
    /**
     * Runs an action when the player chooses Start from the game menu.
     *
     * @param theRunnable the action to run
     */
    public void addStartItemListener(Runnable theRunnable)
    {
        myStartMenuItem.addActionListener(_ ->
                theRunnable.run());
    }

    /**
     * Runs an action when the player chooses Reset Session from the game menu.
     *
     * @param theRunnable the action to run
     */
    public void addResetListener(Runnable theRunnable)
    {
        myResetMenuItem.addActionListener(_ ->
                theRunnable.run());
    }

    /**
     * Runs an action when the player presses the roll button.
     *
     * @param theRunnable the action to run
     */
    public void addRollListener(Runnable theRunnable)
    {
        myRollButton.addActionListener(_ ->
                theRunnable.run());
    }

    /**
     * Runs an action when the player presses the play again button.
     *
     * @param theRunnable the action to run
     */
    public void addPlayAgainListener(Runnable theRunnable)
    {
        myPlayAgainButton.addActionListener(_ ->
                theRunnable.run());
    }

    /**
     * Runs an action when the player presses the set bank button.
     *
     * @param theConsumer receives the amount in the bank field
     */
    public void addSetBankListener(IntConsumer theConsumer)
    {
        mySetBankButton.addActionListener(_ ->
                theConsumer.accept((Integer.parseInt(myBankField.getText()))));
    }

    /**
     * Runs an action when the player presses the add to bet button.
     *
     * @param theConsumer receives the chosen bet amount
     */
    public void addBetListener(IntConsumer theConsumer)
    {
        myBetButton.addActionListener(_ ->
                theConsumer.accept(((UsDollar)myBetOptions.getSelectedItem()).myAmount()));
    }

    /**
     * Shows a new bank amount.
     *
     * @param theEvent a bank event whose new value is the bank
     */
    public void setBank(PropertyChangeEvent theEvent)
    {
        myBankField.setText(theEvent.getNewValue().toString());
    }

    /**
     * Shows the dice from a new roll.
     *
     * @param theEvent a roll event whose new value is the list of faces
     */
    public void updateDiceView(PropertyChangeEvent theEvent)
    {
        // fine right now, probably
        @SuppressWarnings("unchecked")
        List<Integer> list = (List<Integer>) theEvent.getNewValue();

        myDicePanel.add(dicePresentation(
                myDicePanel,
                list
        ));

        AudioHelpers.playSound("dice_roll.wav");
        myDicePanel.revalidate();
        myDicePanel.repaint();
    }
    /**
     * Shows a new bet.
     *
     * @param propertyChangeEvent a bet event whose new value is the bet
     */
    public void updateBet(PropertyChangeEvent propertyChangeEvent)
    {
        myBetField.setText(propertyChangeEvent.getNewValue().toString());
    }

    /** Locks the bet controls and enables rolling once the game starts. */
    public void runStart()
    {
        toggleBetSection(false);
        myRollButton.setEnabled(true);
    }

    /**
     * Shows an error dialog.
     *
     * @param theMessage the message to show
     */
    public void showError(String theMessage)
    {
        JOptionPane.showMessageDialog(this,
                theMessage,
                "Oops!",
                JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Announces the winner of a round, updates their win total, and switches
     * from rolling to playing again.
     *
     * @param theWinner who won the round
     * @param theNewValue the winner's new win count
     */
    public void actorWon(Actor theWinner, int theNewValue)
    {
        boolean playerWon = theWinner == Actor.PLAYER;
        String soundToPlay = playerWon ? "victory.wav" : "bwomp.wav";
        AudioHelpers.playSound(soundToPlay);
        JOptionPane.showMessageDialog(
                this,
                theWinner.toString() + " wins!"
        );

        if(playerWon)
        {
            myPlayerWinTotalField.setText(Integer.toString(theNewValue));
        }
        else
        {
            myHouseWinTotalField.setText(Integer.toString(theNewValue));
        }

        myRollButton.setEnabled(false);
        myPlayAgainButton.setEnabled(true);
    }

    /**
     * Shows a new point.
     *
     * @param propertyChangeEvent a point event whose new value is the point
     */
    public void updatePoint(PropertyChangeEvent propertyChangeEvent)
    {
        myPointLabel.setText("Point: " + (int)propertyChangeEvent.getNewValue());
    }

    /** Locks the bank controls and enables betting once the bank is set. */
    public void disableBank()
    {
        myBankField.setEditable(false);
        mySetBankButton.setEnabled(false);
        toggleBetSection(true);
    }

    /** Enables betting for a new round and disables the play again button. */
    public void playAnotherRound()
    {
        toggleBetSection(true);
        myPlayAgainButton.setEnabled(false);
    }

    /**
     * Asks the player whether to start a new session. Answering no closes the
     * window; anything else, including closing the dialog, starts a new session.
     *
     * @param propertyChangeEvent the game over event
     * @param theResetMethod the action that starts a new session
     */
    public void gameOver(PropertyChangeEvent propertyChangeEvent, Runnable theResetMethod)
    {
        int result = JOptionPane.showConfirmDialog(this,
                """
                Game over! Would you like to start a new session?
                Saying 'no' will close the game.
                """,
                "Game Over!",
                JOptionPane.YES_NO_OPTION);

        if(result == 1)
            dispose();

        else
            theResetMethod.run();
    }

    /**
     * Shows both win totals at once.
     *
     * @param theEvent a win totals event whose new value is a list of the
     *        house wins followed by the player wins
     */
    public void updateWinTotals(PropertyChangeEvent theEvent)
    {
        @SuppressWarnings("unchecked")
        List<Integer> list = (List<Integer>) theEvent.getNewValue();

        myHouseWinTotalField.setText(Integer.toString(list.get(0)));
        myPlayerWinTotalField.setText(Integer.toString(list.get(1)));
    }

    /**
     * Puts the controls back to how they are when the window opens, so a
     * new bank can be set.
     */
    public void setToDefaultState()
    {
        myRollButton.setEnabled(false);
        myPlayAgainButton.setEnabled(false);
        myBetButton.setEnabled(false);
        myBetOptions.setEnabled(false);

        mySetBankButton.setEnabled(true);
        myBankField.setEditable(true);
        myDicePanel.removeAll();
        myDicePanel.revalidate();
        myDicePanel.repaint();
    }
}