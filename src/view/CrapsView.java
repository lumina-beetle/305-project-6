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

public class CrapsView extends JFrame
{
    // files
    private static final String RULES_FILE_NAME = "rules.txt";
    private static final String ABOUT_FILE_NAME = "about.txt";

    // betting
    private static final List<Integer> BET_PRESETS = List.of(1, 5, 10, 50, 100, 500);

    // text
    private static final String WINDOW_TITLE = "Craps!";
    private static final String BANK_LABEL_TEXT = "Bank";
    private static final String SET_BANK_BUTTON_TEXT = "Set Bank";
    private static final String BET_LABEL_TEXT = "Bet";
    private static final String BET_BUTTON_TEXT = "Add to bet";
    private static final String PLAY_AGAIN_BUTTON_TEXT = "Play again";
    private static final String WIN_TOTALS_LABEL_TEXT = "Win totals";
    private static final String PLAYER_LABEL_TEXT = "Player: ";
    private static final String HOUSE_LABEL_TEXT = "House: ";
    private static final String ROLL_BUTTON_TEXT = "Roll";

    // menus
    private static final String HELP_MENU_TEXT = "Help";
    private static final int HELP_MENU_MNEMONIC = KeyEvent.VK_H;
    private static final String ABOUT_STRING = "About";
    private static final String RULES_STRING = "Rules";
    private static final String GAME_MENU_TEXT = "Game";
    private static final int GAME_MENU_MNEMONIC = KeyEvent.VK_G;
    private static final String START_MENU_ITEM_TEXT = "Start";
    private static final String RESET_MENU_ITEM_TEXT = "Reset Session";
    private static final String EXIT_MENU_ITEM_TEXT = "Exit";

    // layout
    private static final int INITIAL_FRAME_WIDTH = 800;
    private static final int INITIAL_FRAME_HEIGHT = 800;
    private static final int MAIN_PADDING_VERTICAL = 15;
    private static final int MAIN_PADDING_HORIZONTAL = 25;
    private static final int LEFT_PANEL_STRUT_HEIGHT = 8;
    private static final int LEFT_PANEL_BUTTONS_MIN_WIDTH = 32;
    private static final int WIN_TOTAL_FIELD_WIDTH = 32;
    private static final int CENTER_PANEL_GAP = 8;
    private static final int CENTER_PANEL_PADDING_VERTICAL = 0;
    private static final int CENTER_PANEL_PADDING_HORIZONTAL = 16;
    private static final int DRAW_PANEL_WIDTH = 320;
    private static final int DRAW_PANEL_HEIGHT = 320;
    private static final int ROLL_BUTTON_WIDTH = 256;
    private static final Font ROLL_RESULT_FONT = new Font(Font.DIALOG, Font.PLAIN, 32);

    private final String myRulesText;
    private final String myAboutText;

    private JMenuItem myStartMenuItem;
    private JMenuItem myResetMenuItem;
    private JLabel myPointLabel;
    private JPanel myDicePanel;
    private JButton myRollButton;
    private JButton myPlayAgainButton;
    private JButton mySetBankButton;
    private JTextField myBankField;
    private JButton myBetButton;
    private JTextField myBetField;
    private JComboBox<UsDollar> myBetOptions;
    private JTextField myPlayerWinTotalField;
    private JTextField myHouseWinTotalField;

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

    public void toggleBetSection(boolean theToggle)
    {
        myBetButton.setEnabled(theToggle);
        myBetOptions.setEnabled(theToggle);
    }

    // all the listeners for the controller to hook into
    public void addStartItemListener(Runnable theRunnable)
    {
        myStartMenuItem.addActionListener(_ ->
                theRunnable.run());
    }

    public void addResetListener(Runnable theRunnable)
    {
        myResetMenuItem.addActionListener(_ ->
                theRunnable.run());
    }

    public void addRollListener(Runnable theRunnable)
    {
        myRollButton.addActionListener(_ ->
                theRunnable.run());
    }

    public void addPlayAgainListener(Runnable theRunnable)
    {
        myPlayAgainButton.addActionListener(_ ->
                theRunnable.run());
    }

    public void addSetBankListener(IntConsumer theConsumer)
    {
        mySetBankButton.addActionListener(_ ->
                theConsumer.accept((Integer.parseInt(myBankField.getText()))));
    }

    public void addBetListener(IntConsumer theConsumer)
    {
        myBetButton.addActionListener(_ ->
                theConsumer.accept(((UsDollar)myBetOptions.getSelectedItem()).myAmount()));
    }

    public void setBank(PropertyChangeEvent theEvent)
    {
        myBankField.setText(theEvent.getNewValue().toString());
    }

    public void updateDiceView(PropertyChangeEvent theEvent)
    {
        // fine right now, probably
        @SuppressWarnings("unchecked")
        List<Integer> list = (List<Integer>) theEvent.getNewValue();

        myDicePanel.add(dicePresentation(
                myDicePanel,
                list
        ));

        myDicePanel.revalidate();
        myDicePanel.repaint();
    }
    public void updateBet(PropertyChangeEvent propertyChangeEvent)
    {
        myBetField.setText(propertyChangeEvent.getNewValue().toString());
    }

    public void runStart()
    {
        toggleBetSection(false);
        myRollButton.setEnabled(true);
    }

    public void showError(String theMessage)
    {
        JOptionPane.showMessageDialog(this,
                theMessage,
                "Oops!",
                JOptionPane.ERROR_MESSAGE);
    }

    public void actorWon(Actor theWinner, int theNewValue)
    {
        JOptionPane.showMessageDialog(
                this,
                theWinner.toString() + " wins!"
        );

        if(theWinner == Actor.PLAYER)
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

    public void updatePoint(PropertyChangeEvent propertyChangeEvent)
    {
        myPointLabel.setText("Point: " + (int)propertyChangeEvent.getNewValue());
    }

    public void disableBank()
    {
        myBankField.setEditable(false);
        mySetBankButton.setEnabled(false);
        toggleBetSection(true);
    }

    public void playAnotherRound()
    {
        toggleBetSection(true);
        myPlayAgainButton.setEnabled(false);
    }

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

    public void updateWinTotals(PropertyChangeEvent theEvent)
    {
        @SuppressWarnings("unchecked")
        List<Integer> list = (List<Integer>) theEvent.getNewValue();

        myHouseWinTotalField.setText(Integer.toString(list.get(0)));
        myPlayerWinTotalField.setText(Integer.toString(list.get(1)));
    }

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