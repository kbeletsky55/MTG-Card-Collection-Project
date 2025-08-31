package ui.tabs;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import model.*;
import ui.CollectionGUI;

// Represents a tab where you can view all the cards in a specified deck
public class ViewCardsTab extends Tab {

    JTextArea cardsText;

    // EFFECTS: construct a ViewCardsTab with a window to view the cards in a deck
    // and a text area to enter the deck name that wants to be searched
    public ViewCardsTab(CollectionGUI controller) {
        super(controller);
        this.add(addComponents());
    }

    // EFFECTS: creates and returns a JPanel with a scrollpane and a section to
    // input a deck name
    private JPanel addComponents() {

        JPanel panel = new JPanel(new GridLayout(2, 1));
        JScrollPane scrollPane = setUpScrollPane();
        JPanel addDeckRow = specifyDeckFunction();

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(addDeckRow, BorderLayout.CENTER);

        return panel;
    }

    // EFFECTS: creates and returns a scrollpane to display cards
    private JScrollPane setUpScrollPane() {
        JScrollPane scrollPane = new JScrollPane(new JTextArea(25, 40));
        cardsText = new JTextArea(20, 40);

        cardsText.setEditable(false);
        scrollPane.setViewportView(cardsText);

        return scrollPane;
    }

    // EFFECTS: creates and returns a JPanel with a search bar and a button to
    // search
    private JPanel specifyDeckFunction() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        JTextArea textBox = new JTextArea("", 1, 20);
        textBox.setVisible(true);
        textBox.setLineWrap(true);

        JScrollPane addScrollPane = new JScrollPane(textBox);

        panel.add(addScrollPane);
        panel.add(getSearchDeckButton(textBox));

        return panel;
    }

    // REFERENCE: Listener methods in SmartHome project SettingsTab and ReportTab
    // classes
    // EFFECTS: creates and returns a button which changes the cards that are
    // displayed to the cards that are in the inputted deck
    private JButton getSearchDeckButton(JTextArea textBox) {
        JButton addSearchDeckButton = new JButton("Search Deck");
        addSearchDeckButton.addActionListener(e -> {
            String cardStrings = "";
            if (!textBox.getText().equals("")) {
                for (Deck deck : getController().getCollection().getDecks()) {
                    if (deck.getName().equals(textBox.getText())) {
                        for (Card card : deck.getCards()) {
                            if (card.getType().equals(Type.CREATURE)) {
                                cardStrings = cardStrings.concat(printCreature((Creature) card));
                            } else {
                                cardStrings = cardStrings.concat(printSpell((Spell) card));
                            }
                        }
                    }
                }
            }
            textBox.setText("");
            cardsText.setText(cardStrings);
        });
        return addSearchDeckButton;
    }

}
