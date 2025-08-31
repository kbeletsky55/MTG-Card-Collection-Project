package ui.tabs;

import ui.CollectionGUI;

import javax.swing.*;
import javax.swing.border.Border;
import model.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// REFERENCE: a lot of this class is based off classes in the SmartHome project
// AddTab represents the tab used to add a new card to the collection
public class AddTab extends Tab {

    private static final String ADD_TEXT = "Add a new card below.";

    protected static final int ROW_HEIGHT = 50;
    protected static final int LEFT = SwingConstants.LEFT;
    protected static final int TOP = SwingConstants.TOP;
    protected static final int CENTER = SwingConstants.CENTER;
    private static final int RIGHT_PADDING = 70;
    private static final int LEFT_PADDING = 70;
    private static final int TOP_PADDING = 5;
    private static final int BOTTOM_PADDING = 5;

    protected Card card;
    protected JTextArea nameText;
    protected JSlider costSlider;
    protected JToggleButton black;
    protected JToggleButton blue;
    protected JToggleButton green;
    protected JToggleButton red;
    protected JToggleButton white;
    protected JTextArea deckTextArea;

    protected Border border;
    protected GridLayout rowLayout;

    // REFERENCE: SettingsTab in SmartHome project
    // REQUIRES: controller is CollectionGUI that this tab is part of
    // EFFECTS: creates add tab that can add a card to the collection
    public AddTab(CollectionGUI controller) {
        super(controller);

        card = null;

        border = BorderFactory.createEmptyBorder(TOP_PADDING, LEFT_PADDING, BOTTOM_PADDING, RIGHT_PADDING);
        rowLayout = new GridLayout(1, 2);

        JLabel label = new JLabel(ADD_TEXT);
        this.add(label);

        JPanel nameRow = addName();
        JPanel colourRow = addColour();
        JPanel costRow = addCost();

        this.add(nameRow);
        this.add(costRow);
        this.add(colourRow);

    }

    // EFFECTS: returns JPanel row to select name
    private JPanel addName() {
        JPanel row = new JPanel(rowLayout);
        row.setPreferredSize(new Dimension(CollectionGUI.WIDTH, ROW_HEIGHT));
        row.setBorder(border);

        JLabel name = new JLabel("Name: ", LEFT);
        name.setVerticalAlignment(TOP);

        nameText = addTextBox();
        JScrollPane textScrollPane = new JScrollPane(nameText);

        row.add(name);
        row.add(textScrollPane);

        return row;
    }

    // EFFECTS: returns JPanel row to select cost
    private JPanel addCost() {
        JPanel row = new JPanel(rowLayout);
        row.setPreferredSize(new Dimension(CollectionGUI.WIDTH, ROW_HEIGHT));
        row.setBorder(border);

        JLabel label = new JLabel("Cost: ", LEFT);
        label.setVerticalAlignment(TOP);

        costSlider = addSliderRow(16);

        row.add(label);
        row.add(costSlider);

        return row;
    }

    // REFERENCE: makeOneApplianceControl method in SmartHome project and
    // CheckBoxDemo in Java Using Swing Components tutorial database
    // EFFECTS: returns JPanel row to select colour
    private JPanel addColour() {

        JPanel row = new JPanel();

        JLabel colours = new JLabel("Colours: ");
        colours.setVerticalAlignment(CENTER);

        JPanel togglePanel = getTogglePanel();

        row.add(colours);
        row.add(togglePanel);

        return row;
    }

    // REFERENCE: Images used on the buttons came from
    // https://mtg.fandom.com/wiki/Category:Mana_symbols

    // EFFECTS: makes the checkbox panel with all colour options and returns it
    private JPanel getTogglePanel() {
        String sep = System.getProperty("file.separator");
        ImageIcon blackImage = new ImageIcon(System.getProperty("user.dir") + sep + "images" + sep + "black.png");
        ImageIcon blueImage = new ImageIcon(System.getProperty("user.dir") + sep + "images" + sep + "blue.png");
        ImageIcon greenImage = new ImageIcon(System.getProperty("user.dir") + sep + "images" + sep + "green.png");
        ImageIcon redImage = new ImageIcon(System.getProperty("user.dir") + sep + "images" + sep + "red.png");
        ImageIcon whiteImage = new ImageIcon(System.getProperty("user.dir") + sep + "images" + sep + "white.png");

        JPanel checkBoxPanel = new JPanel();
        black = new JToggleButton(blackImage);
        blue = new JToggleButton(blueImage);
        green = new JToggleButton(greenImage);
        red = new JToggleButton(redImage);
        white = new JToggleButton(whiteImage);

        checkBoxPanel.add(black);
        checkBoxPanel.add(blue);
        checkBoxPanel.add(green);
        checkBoxPanel.add(red);
        checkBoxPanel.add(white);

        return checkBoxPanel;
    }

    // REFERENCE: makeOneApplianceControl method in SmartHome project
    // EFFECTS: creates and returns a JTextArea
    protected JTextArea addTextBox() {

        JTextArea textBox = new JTextArea("", 1, 20);
        textBox.setVisible(true);
        textBox.setLineWrap(true);

        return textBox;
    }

    // REFERENCE: makeOneApplianceControl and getTempSlider methods in SmartHome
    // project
    // EFFECTS: creates and returns a JSlider with specified maximum value
    protected JSlider addSliderRow(int max) {

        JSlider slider = new JSlider(0, max, 0);
        slider.setMajorTickSpacing(Math.round(2));
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);

        return slider;
    }

    // EFFECTS: creates and returns a JButton with text that says "Add Card"
    protected JButton addButton() {
        JButton addButton = new JButton("Add Card");
        return addButton;
    }

    // MODIFIES: this
    // EFFECTS: resets the state of the JPanels (slider, buttons, textarea) to their
    // original state
    protected void reset() {
        costSlider.setValue(0);
        nameText.setText("");
        black.setSelected(false);
        blue.setSelected(false);
        green.setSelected(false);
        red.setSelected(false);
        white.setSelected(false);
        deckTextArea.setText("");
    }

    // EFFECTS: creates and returns a JPanel with a title and a bar to add a deck
    protected JPanel addToDeckRow() {
        JPanel row = new JPanel();

        JLabel title = new JLabel("Add to Deck? Enter exact deck name:");
        deckTextArea = new JTextArea("", 1, 20);

        JScrollPane deckScrollPane = new JScrollPane(deckTextArea);

        row.add(title);
        row.add(deckScrollPane);

        return row;
    }

    // REFERENCE: Listener methods in SmartHome project SettingsTab and ReportTab
    // classes
    // Represents a Listener for the Save button that records information for the
    // basic aspects of a card
    protected class SaveButtonListener implements ActionListener {
        Card card;

        // EFFECTS: creates a SaveButtonListener with the card that it will modify
        public SaveButtonListener(Card card) {
            this.card = card;
        }

        // MODIFIES: card, this
        // EFFECTS: sets card name to input name, adds all selected colours to card
        // colour, and sets the cost to the cost slider value
        @Override
        public void actionPerformed(ActionEvent e) {
            String buttonPressed = e.getActionCommand();
            if (buttonPressed.equals("Add Card")) {
                card.setName(nameText.getText());
                if (black.isSelected()) {
                    card.addColour(Colour.BLACK);
                }
                if (blue.isSelected()) {
                    card.addColour(Colour.BLUE);
                }
                if (green.isSelected()) {
                    card.addColour(Colour.GREEN);
                }
                if (red.isSelected()) {
                    card.addColour(Colour.RED);
                }
                if (white.isSelected()) {
                    card.addColour(Colour.WHITE);
                }
                card.setCost(costSlider.getValue());
                addToDeck(card);
            }
        }

        // MODIFIES: this
        // EFFECTS: adds card to inputted deck if the deck name exists
        private void addToDeck(Card card) {
            for (Deck deck : getController().getCollection().getDecks()) {
                if (deckTextArea.getText().equals(deck.getName())) {
                    deck.addCard(card);
                }
            }
        }
    }

}
