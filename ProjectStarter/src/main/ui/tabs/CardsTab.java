package ui.tabs;

import java.awt.*;

import javax.swing.*;

import model.*;
import ui.CollectionGUI;

// Represents the cards tab with the specifications of cards displayed on the page
public class CardsTab extends Tab {

    // REQUIRES: controller is the CollectionGUI that holds this tab
    // EFFECTS: creates a CardsTab with a text box that shows all creature
    // specifications
    public CardsTab(CollectionGUI controller) {
        super(controller);

        JScrollPane scrollPane = printCards();

        this.add(scrollPane, BorderLayout.CENTER);
    }

    // REFERENCE: ReportTab constructor in SmartHome project
    // EFFECTS: creates and returns a scrollPane textbox that has all creature
    // specifications
    public JScrollPane printCards() {
        JScrollPane scrollPane = new JScrollPane(new JTextArea(25, 50));
        JTextArea cardText = new JTextArea(25, 50);
        String cardStrings = "";

        for (Card card : getController().getCollection().getAllCards()) {
            if (card.getType().equals(Type.CREATURE)) {
                cardStrings = cardStrings.concat(printCreature((Creature) card));
            } else {
                cardStrings = cardStrings.concat(printSpell((Spell) card));
            }
        }

        cardText.setText(cardStrings);
        cardText.setEditable(false);
        scrollPane.setViewportView(cardText);

        return scrollPane;
    }

    // MODIFIES: this
    // EFFECTS: clears everything from the tab
    public void clear() {
        this.removeAll();
    }

}
