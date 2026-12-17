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

public class CrapsView extends JFrame
{
    private final String myRulesText;
    private final String myAboutText;

    public CrapsView()
    {
        try
        {
            myRulesText = TextLoader.read("rules.txt");
            myAboutText = TextLoader.read("about.txt");
        }
        catch (FileNotFoundException e)
        {
            throw new RuntimeException(e);
        }

        // i dislike jswing

        setTitle("Craps!");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 800);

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
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        add(mainPanel);
        pack();
        setMinimumSize(getSize());
    }

    private JPanel createLeftPanel()
    {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        JLabel bankLabel = new JLabel("Bank");
        bankLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(bankLabel);
        {
            JTextField textField = new JTextField("$XXXX");
            textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, textField.getPreferredSize().height));
            leftPanel.add(textField);
            JButton setBankButton = new JButton("Set Bank");
            leftPanel.add(setBankButton);
        }
        leftPanel.add(Box.createGlue());
        {
            JLabel betLabel = new JLabel("Bet");
            betLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(betLabel);
            JTextField betField = new JTextField("$XXXX");
            betField.setMaximumSize(new Dimension(Integer.MAX_VALUE, betField.getPreferredSize().height));
            leftPanel.add(betField);
        }
        {
            JComboBox<UsDollar> comboBox = new JComboBox<>();
            comboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, comboBox.getPreferredSize().height));
            List<Integer> optionsList = List.of(1, 5, 10, 50, 100, 500);
            for(Integer option : optionsList)
            {
                comboBox.addItem(new UsDollar(option));
            }
            leftPanel.add(comboBox);
            leftPanel.add(Box.createVerticalStrut(8));
            JButton addButton = new JButton("Add");
            addButton.setPreferredSize(
                    new Dimension(20, addButton.getPreferredSize().height)
            );
            leftPanel.add(addButton);
            leftPanel.add(Box.createVerticalStrut(8));
        }
        leftPanel.add(Box.createGlue());
        leftPanel.add(new JButton("Play again"));
        alignChildren(leftPanel, Component.LEFT_ALIGNMENT);

        return leftPanel;
    }

    private JPanel createRightPanel()
    {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.add(new JLabel("Win totals"));
        JPanel playerRow = new JPanel();
        playerRow.add(new JLabel("Player: "));
        JTextField playerTextField = new JTextField("0");
        playerTextField.setEditable(false);
        playerTextField.setPreferredSize(new Dimension(32,
                playerTextField.getPreferredSize().height)
        );
        playerRow.add(playerTextField);
        rightPanel.add(playerRow);
        JPanel houseRow = new JPanel();
        houseRow.add(new JLabel("House: "));
        JTextField houseTextField = new JTextField("0");
        houseTextField.setEditable(false);
        houseTextField.setPreferredSize(new Dimension(32,
                houseTextField.getPreferredSize().height)
        );
        houseRow.add(houseTextField);
        rightPanel.add(houseRow);
        alignChildren(rightPanel, Component.LEFT_ALIGNMENT);

        return rightPanel;
    }

    private JPanel createCenterPanel()
    {
        JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
        JLabel pointLabel = new JLabel("Point: 0");
        JPanel pointWrapper = new JPanel();
        pointWrapper.add(pointLabel);
        centerPanel.add(pointWrapper, BorderLayout.NORTH);

        JPanel drawPanel = new JPanel(new GridBagLayout());
        drawPanel.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
        drawPanel.setPreferredSize(new Dimension(320, 320));
        drawPanel.add(dicePresentation(drawPanel), new GridBagConstraints());
        centerPanel.add(drawPanel, BorderLayout.CENTER);
        JButton rollButton = new JButton("Roll");
        JPanel wrapper = new JPanel();
        rollButton.setPreferredSize(new Dimension(256, rollButton.getPreferredSize().height));
        wrapper.add(rollButton);
        centerPanel.add(wrapper, BorderLayout.SOUTH);

        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 16));
        return centerPanel;
    }

    private JPanel dicePresentation(JPanel drawPanel)
    {
        drawPanel.removeAll();
        JLabel rollResultLabel = new JLabel("Rolled 7");
        rollResultLabel.setFont(new Font("Dialog", Font.PLAIN, 32));
        JPanel resultWrapper = new JPanel();
        resultWrapper.add(rollResultLabel);

        return resultWrapper;
    }

    private JMenu createAboutMenu(Component theParent)
    {
        var helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_H);

        var aboutMenuItem = new JMenuItem("About");
        aboutMenuItem.addActionListener(_ -> {
            JOptionPane.showMessageDialog(theParent,
                    myAboutText,
                    "Rules",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        var rulesMenuItem = new JMenuItem("Rules");
        rulesMenuItem.addActionListener(_ -> {
            JOptionPane.showMessageDialog(theParent,
                    myRulesText,
                    "About",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        helpMenu.add(aboutMenuItem);
        helpMenu.add(rulesMenuItem);

        return helpMenu;
    }

    private JMenu createGameMenu(Component theParent)
    {
        var gameMenu = new JMenu("Game");
        gameMenu.setMnemonic(KeyEvent.VK_G);


        var startMenuItem = new JMenuItem("Start");
        startMenuItem.setMnemonic(KeyEvent.VK_E);
        startMenuItem.setToolTipText("Item1 tooltip");
        startMenuItem.addActionListener(event -> System.out.println("Ran event!"));

        var resetMenuItem = new JMenuItem("Reset Session");

        var exitMenuItem = new JMenuItem("Exit");

        gameMenu.add(startMenuItem);
        gameMenu.add(resetMenuItem);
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
}
