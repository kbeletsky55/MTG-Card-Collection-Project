package ui.tabs;

import java.awt.*;

import javax.swing.*;

import model.*;
import ui.CollectionGUI;

// Represents a DeckTab where you can see all the decks and add a new deck
public class AddDeckTab extends Tab {

    // REQUIRES: controller is the CollectionGUI that holds this tab
    // EFFECTS: creates a new DeckTab with a pane which shows all deck names and
    // allows user to add new deck with typed name
    public AddDeckTab(CollectionGUI controller) {
        super(controller);

        this.add(formatWindowAndBar());
    }

    // EFFECTS: creates and returns a JPanel with a scrollpane and text area to
    // input deck name
    public JPanel formatWindowAndBar() {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        JScrollPane scrollPane = printDecks();
        JPanel addDeckRow = addDeckFunction();

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(addDeckRow, BorderLayout.CENTER);

        return panel;
    }

    // EFFECTS: creates and returns a JScrollPane with all deck names printed on it
    public JScrollPane printDecks() {
        JScrollPane scrollPane = new JScrollPane(new JTextArea(25, 40));
        JTextArea deckText = new JTextArea(20, 40);
        String deckStrings = "";

        for (String deckName : getController().getCollection().getAllDeckNames()) {
            deckStrings = deckStrings.concat(deckName + "\n");
        }
        deckText.setText(deckStrings);
        deckText.setEditable(false);
        scrollPane.setViewportView(deckText);

        return scrollPane;
    }

    // MODIFIES: this
    // EFFECTS: removes all elements from this, then prints all decks (effectively
    // resets and updates everything)
    public void update() {
        this.removeAll();
        this.add(formatWindowAndBar());
    }

    // EFFECTS: creates and returns a JPanel with a button to add a deck and an area
    // to type a deck name
    private JPanel addDeckFunction() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        JTextArea textBox = new JTextArea("", 1, 20);
        textBox.setVisible(true);
        textBox.setLineWrap(true);

        JScrollPane addScrollPane = new JScrollPane(textBox);

        panel.add(addScrollPane);
        panel.add(getAddDeckButton(textBox));

        return panel;
    }

    // MODIFIES: this
    // EFFECTS: creates and returns a JButton to add the deck to the collection
    private JButton getAddDeckButton(JTextArea textBox) {
        JButton addDeckButton = new JButton("Add Deck");
        addDeckButton.addActionListener(e -> {
            if (!textBox.getText().equals("")
                    && !getController().getCollection().getAllDeckNames().contains(textBox.getText())) {
                getController().getCollection().addDeck(new Deck(textBox.getText()));
            }
            update();
        });
        return addDeckButton;
    }

}
