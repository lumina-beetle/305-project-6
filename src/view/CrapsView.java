package view;

import model.TextLoader;
import model.UsDollar;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntConsumer;

public class CrapsView extends JFrame
{
    // files
    private static final String RULES_FILE_NAME = "rules.txt";
    private static final String ABOUT_FILE_NAME = "about.txt";

    // betting
    private static final List<Integer> BET_PRESETS = List.of(1, 5, 10, 50, 100, 500);
    private static final int PLACEHOLDER_BANK_AMOUNT = 1;

    // text
    private static final String WINDOW_TITLE = "Craps!";
    private static final String BANK_LABEL_TEXT = "Bank";
    private static final String BANK_FIELD_DEFAULT_TEXT = "$XXXX";
    private static final String SET_BANK_BUTTON_TEXT = "Set Bank";
    private static final String BET_LABEL_TEXT = "Bet";
    private static final String BET_BUTTON_TEXT = "Add";
    private static final String PLAY_AGAIN_BUTTON_TEXT = "Play again";
    private static final String WIN_TOTALS_LABEL_TEXT = "Win totals";
    private static final String PLAYER_LABEL_TEXT = "Player: ";
    private static final String HOUSE_LABEL_TEXT = "House: ";
    private static final String INITIAL_WIN_TOTAL_TEXT = "0";
    private static final String INITIAL_POINT_TEXT = "Point: 0";
    private static final String ROLL_BUTTON_TEXT = "Roll";
    private static final String INITIAL_ROLL_RESULT_TEXT = "Rolled 7";

    // menus
    private static final String HELP_MENU_TEXT = "Help";
    private static final int HELP_MENU_MNEMONIC = KeyEvent.VK_H;
    private static final String ABOUT_MENU_ITEM_TEXT = "About";
    private static final String ABOUT_DIALOG_TITLE = "Rules";
    private static final String RULES_MENU_ITEM_TEXT = "Rules";
    private static final String RULES_DIALOG_TITLE = "About";
    private static final String GAME_MENU_TEXT = "Game";
    private static final int GAME_MENU_MNEMONIC = KeyEvent.VK_G;
    private static final String START_MENU_ITEM_TEXT = "Start";
    private static final int START_MENU_ITEM_MNEMONIC = KeyEvent.VK_E;
    private static final String RESET_MENU_ITEM_TEXT = "Reset Session";
    private static final String EXIT_MENU_ITEM_TEXT = "Exit";

    // layout
    private static final int INITIAL_FRAME_WIDTH = 800;
    private static final int INITIAL_FRAME_HEIGHT = 800;
    private static final int MAIN_PADDING_VERTICAL = 15;
    private static final int MAIN_PADDING_HORIZONTAL = 25;
    private static final int LEFT_PANEL_STRUT_HEIGHT = 8;
    private static final int BET_BUTTON_PREFERRED_WIDTH = 20;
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
    private JButton myRollButton;
    private JButton myPlayAgainButton;
    private JButton mySetBankButton;
    private JTextField myBankField;
    private JButton myBetButton;
    private JTextField myBetField;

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
        menuBar.add(createGameMenu(mainPanel));
        menuBar.add(createAboutMenu(mainPanel));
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
            myBankField = new JTextField(BANK_FIELD_DEFAULT_TEXT);
            myBankField.setMaximumSize(new Dimension(Integer.MAX_VALUE, myBankField.getPreferredSize().height));
            leftPanel.add(myBankField);
            mySetBankButton = new JButton(SET_BANK_BUTTON_TEXT);
            leftPanel.add(mySetBankButton);
        }
        leftPanel.add(Box.createGlue());
        {
            JLabel betLabel = new JLabel(BET_LABEL_TEXT);
            betLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(betLabel);
        }
        {
            myBetField = new JTextField(BET_PRESETS.getFirst().toString());
            myBetField.setMaximumSize(new Dimension(Integer.MAX_VALUE, myBetField.getPreferredSize().height));
            leftPanel.add(myBetField);
            JComboBox<UsDollar> comboBox = new JComboBox<>();
            comboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, comboBox.getPreferredSize().height));

            for (Integer option : BET_PRESETS)
            {
                comboBox.addItem(new UsDollar(option));
            }
            comboBox.addItemListener(event -> {
                UsDollar dollars = (UsDollar)event.getItem();
                myBetField.setText(Integer.toString(dollars.myAmount()));
            });
            leftPanel.add(comboBox);
            leftPanel.add(Box.createVerticalStrut(LEFT_PANEL_STRUT_HEIGHT));
            myBetButton = new JButton(BET_BUTTON_TEXT);
            myBetButton.setPreferredSize(
                    new Dimension(BET_BUTTON_PREFERRED_WIDTH, myBetButton.getPreferredSize().height)
            );
            leftPanel.add(myBetButton);
            leftPanel.add(Box.createVerticalStrut(LEFT_PANEL_STRUT_HEIGHT));
        }
        leftPanel.add(Box.createGlue());
        myPlayAgainButton = new JButton(PLAY_AGAIN_BUTTON_TEXT);
        leftPanel.add(myPlayAgainButton);
        alignChildren(leftPanel, Component.LEFT_ALIGNMENT);

        return leftPanel;
    }

    private JPanel createRightPanel()
    {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.add(new JLabel(WIN_TOTALS_LABEL_TEXT));
        JPanel playerRow = new JPanel();
        playerRow.add(new JLabel(PLAYER_LABEL_TEXT));
        JTextField playerTextField = new JTextField(INITIAL_WIN_TOTAL_TEXT);
        playerTextField.setEditable(false);
        playerTextField.setPreferredSize(new Dimension(WIN_TOTAL_FIELD_WIDTH,
                playerTextField.getPreferredSize().height)
        );
        playerRow.add(playerTextField);
        rightPanel.add(playerRow);
        JPanel houseRow = new JPanel();
        houseRow.add(new JLabel(HOUSE_LABEL_TEXT));
        JTextField houseTextField = new JTextField(INITIAL_WIN_TOTAL_TEXT);
        houseTextField.setEditable(false);
        houseTextField.setPreferredSize(new Dimension(WIN_TOTAL_FIELD_WIDTH,
                houseTextField.getPreferredSize().height)
        );
        houseRow.add(houseTextField);
        rightPanel.add(houseRow);
        alignChildren(rightPanel, Component.LEFT_ALIGNMENT);

        return rightPanel;
    }

    private JPanel createCenterPanel()
    {
        JPanel centerPanel = new JPanel(new BorderLayout(CENTER_PANEL_GAP, CENTER_PANEL_GAP));
        JLabel pointLabel = new JLabel(INITIAL_POINT_TEXT);
        JPanel pointWrapper = new JPanel();
        pointWrapper.add(pointLabel);
        centerPanel.add(pointWrapper, BorderLayout.NORTH);

        JPanel drawPanel = new JPanel(new GridBagLayout());
        drawPanel.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
        drawPanel.setPreferredSize(new Dimension(DRAW_PANEL_WIDTH, DRAW_PANEL_HEIGHT));
        drawPanel.add(dicePresentation(drawPanel), new GridBagConstraints());
        centerPanel.add(drawPanel, BorderLayout.CENTER);
        myRollButton = new JButton(ROLL_BUTTON_TEXT);
        JPanel wrapper = new JPanel();
        myRollButton.setPreferredSize(new Dimension(ROLL_BUTTON_WIDTH, myRollButton.getPreferredSize().height));
        wrapper.add(myRollButton);
        centerPanel.add(wrapper, BorderLayout.SOUTH);

        centerPanel.setBorder(BorderFactory.createEmptyBorder(
                CENTER_PANEL_PADDING_VERTICAL, CENTER_PANEL_PADDING_HORIZONTAL,
                CENTER_PANEL_PADDING_VERTICAL, CENTER_PANEL_PADDING_HORIZONTAL));
        return centerPanel;
    }

    private JPanel dicePresentation(JPanel drawPanel)
    {
        drawPanel.removeAll();
        JLabel rollResultLabel = new JLabel(INITIAL_ROLL_RESULT_TEXT);
        rollResultLabel.setFont(ROLL_RESULT_FONT);
        JPanel resultWrapper = new JPanel();
        resultWrapper.add(rollResultLabel);

        return resultWrapper;
    }

    private JMenu createAboutMenu(Component theParent)
    {
        var helpMenu = new JMenu(HELP_MENU_TEXT);
        helpMenu.setMnemonic(HELP_MENU_MNEMONIC);

        var aboutMenuItem = new JMenuItem(ABOUT_MENU_ITEM_TEXT);
        aboutMenuItem.addActionListener(_ ->
        {
            JOptionPane.showMessageDialog(theParent,
                    myAboutText,
                    ABOUT_DIALOG_TITLE,
                    JOptionPane.INFORMATION_MESSAGE);
        });

        var rulesMenuItem = new JMenuItem(RULES_MENU_ITEM_TEXT);
        rulesMenuItem.addActionListener(_ ->
        {
            JOptionPane.showMessageDialog(theParent,
                    myRulesText,
                    RULES_DIALOG_TITLE,
                    JOptionPane.INFORMATION_MESSAGE);
        });

        helpMenu.add(aboutMenuItem);
        helpMenu.add(rulesMenuItem);

        return helpMenu;
    }

    private JMenu createGameMenu(Component theParent)
    {
        var gameMenu = new JMenu(GAME_MENU_TEXT);
        gameMenu.setMnemonic(GAME_MENU_MNEMONIC);


        myStartMenuItem = new JMenuItem(START_MENU_ITEM_TEXT);
        myStartMenuItem.setMnemonic(START_MENU_ITEM_MNEMONIC);

        myResetMenuItem = new JMenuItem(RESET_MENU_ITEM_TEXT);


        var exitMenuItem = new JMenuItem(EXIT_MENU_ITEM_TEXT);

        gameMenu.add(myStartMenuItem);
        gameMenu.add(myResetMenuItem);
        gameMenu.add(exitMenuItem);

        return gameMenu;
    }

    private void alignChildren(JComponent theParent, float theAlignment)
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

    public void addStartItemListener(Runnable theRunnable)
    {
        myStartMenuItem.addActionListener(event -> {
            theRunnable.run();
        });
    }

    public void addResetListener(Runnable theRunnable)
    {
        myResetMenuItem.addActionListener(event -> {
            theRunnable.run();
        });
    }

    public void addRollListener(Runnable theRunnable)
    {
        myRollButton.addActionListener(_ -> {
            theRunnable.run();
        });
    }

    public void addPlayAgainListener(Runnable theRunnable)
    {
        myPlayAgainButton.addActionListener(_ -> {
            theRunnable.run();
        });
    }

    public void addSetBankListener(IntConsumer theConsumer)
    {
        mySetBankButton.addActionListener(_ -> {
            theConsumer.accept(PLACEHOLDER_BANK_AMOUNT); // TODO MAKE NOT PLACEHOLDER
        });
    }

    public void addBetListener(IntConsumer theConsumer)
    {
        myBetButton.addActionListener(_ -> {
            theConsumer.accept(Integer.parseInt(myBetField.getText()));
        });
    }
}