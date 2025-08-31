package ui.tabs;

import java.awt.*;
import java.awt.event.ActionEvent;

import javax.swing.*;

import ui.CollectionGUI;
import model.*;

// Represents a spell tab where you can add a spell card
public class SpellTab extends AddTab {

    JTextArea effectsText;

    // EFFECTS: creates a SpellTab with methods to add a card with all aspects of a
    // spell card
    public SpellTab(CollectionGUI controller, CardsTab cardsTab) {
        super(controller);
        card = new Spell("", 0, "");

        JPanel effectsRow = addEffects();
        JPanel addToDeckRow = addToDeckRow();
        JButton addButton = addButton();
        addButton.addActionListener(new AddSpellListener((Spell) card, cardsTab));

        this.add(effectsRow);
        this.add(addToDeckRow);
        this.add(addButton);
    }

    // EFFECTS: adds a text box to input effects
    private JPanel addEffects() {
        JPanel row = new JPanel(rowLayout);
        row.setPreferredSize(new Dimension(CollectionGUI.WIDTH, ROW_HEIGHT));
        row.setBorder(border);

        JLabel name = new JLabel("Effects: ", LEFT);
        name.setVerticalAlignment(TOP);

        effectsText = addTextBox();
        JScrollPane textScrollPane = new JScrollPane(effectsText);

        row.add(name);
        row.add(textScrollPane);

        return row;
    }

    @Override
    // MODIFIES: this
    // EFFECTS: resets the SpellTab to its original state
    public void reset() {
        super.reset();
        effectsText.setText("");
    }

    // REFERENCE: Listener methods in SmartHome project SettingsTab and ReportTab
    // classes
    // Represents a listener for adding a spell
    protected class AddSpellListener extends SaveButtonListener {
        Spell card;
        CardsTab cardsTab;

        // EFFECTS: constructs an AddSpellListener with a card and a cardsTab to add the
        // card to
        public AddSpellListener(Spell card, CardsTab cardsTab) {
            super(card);
            this.card = card;
            this.cardsTab = cardsTab;
        }

        // MODIFIES: this, card, cardsTab
        // EFFECTS: sets spell's effects to written effects
        @Override
        public void actionPerformed(ActionEvent e) {
            super.actionPerformed(e);
            String buttonPressed = e.getActionCommand();
            if (buttonPressed.equals("Add Card")) {
                card.setEffects(effectsText.getText());
                getController().getCollection().addCardToCollection(card);
                cardsTab.clear();
                cardsTab.add(cardsTab.printCards(), BorderLayout.CENTER);
                reset();
            }
        }

    }

}
