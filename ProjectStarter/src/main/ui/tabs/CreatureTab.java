package ui.tabs;

import java.awt.*;
import java.awt.event.ActionEvent;

import javax.swing.*;

import model.*;
import ui.CollectionGUI;

// Represents an add tab where you can add a creature card
public class CreatureTab extends AddTab {

    private JSlider powerSlider;
    private JSlider toughnessSlider;
    private JCheckBox flash;
    private JCheckBox reach;
    private JCheckBox vigilance;
    private JCheckBox flying;
    private JCheckBox deathtouch;
    private JCheckBox trample;

    // EFFECTS: Creates a CreatureTab with methods to add all aspects of a creature
    // card
    public CreatureTab(CollectionGUI controller, CardsTab cardsTab) {
        super(controller);

        card = new Creature("", 0, 0, 0);

        JPanel powerRow = addPower();
        JPanel toughnessRow = addToughness();
        JPanel abilitiesRow = addAbilities();
        JPanel addToDeckRow = addToDeckRow();

        JButton addButton = addButton();
        addButton.addActionListener(new AddCreatureListener((Creature) card, cardsTab));

        this.add(powerRow);
        this.add(toughnessRow);
        this.add(abilitiesRow);
        this.add(addToDeckRow);
        this.add(addButton);
    }

    // REFERENCE: getTempSlider method in SmartHome project in SettingsTab class
    // EFFECTS: creates and returns a JPanel with a power slider
    private JPanel addPower() {
        JPanel row = new JPanel(rowLayout);
        row.setPreferredSize(new Dimension(CollectionGUI.WIDTH, ROW_HEIGHT));
        row.setBorder(border);

        JLabel label = new JLabel("Power: ", LEFT);
        label.setVerticalAlignment(TOP);

        powerSlider = addSliderRow(15);

        row.add(label);
        row.add(powerSlider);

        return row;
    }

    // REFERENCE: getTempSlider method in SmartHome project in SettingsTab class
    // EFFECTS: creates and returns a JPanel with a toughness slider
    private JPanel addToughness() {
        JPanel row = new JPanel(rowLayout);
        row.setPreferredSize(new Dimension(CollectionGUI.WIDTH, ROW_HEIGHT));
        row.setBorder(border);

        JLabel label = new JLabel("Toughness: ", LEFT);
        label.setVerticalAlignment(TOP);

        toughnessSlider = addSliderRow(15);

        row.add(label);
        row.add(toughnessSlider);

        return row;
    }

    // EFFECTS: creates and returns a JPanel row with abilities that can be added to
    // the creature
    private JPanel addAbilities() {
        JPanel row = new JPanel();

        JLabel label = new JLabel("Abilities: ");
        label.setVerticalAlignment(CENTER);

        JPanel checkBoxPanel = getCheckBoxPanel();

        row.add(label);
        row.add(checkBoxPanel);

        return row;
    }

    // EFFECTS: creates and returns a JPanel row with checkboxes for each ability
    private JPanel getCheckBoxPanel() {
        JPanel row = new JPanel();

        flash = new JCheckBox("Flash");
        reach = new JCheckBox("Reach");
        vigilance = new JCheckBox("Vigilance");
        flying = new JCheckBox("Flying");
        deathtouch = new JCheckBox("Deathtouch");
        trample = new JCheckBox("Trample");

        row.add(deathtouch);
        row.add(flash);
        row.add(flying);
        row.add(reach);
        row.add(trample);
        row.add(vigilance);

        return row;
    }

    // MODIFIES: this
    // EFFECTS: resets the CreatureTab to its original state
    @Override
    public void reset() {
        super.reset();
        powerSlider.setValue(0);
        toughnessSlider.setValue(0);
        flash.setSelected(false);
        reach.setSelected(false);
        vigilance.setSelected(false);
        flying.setSelected(false);
        deathtouch.setSelected(false);
        trample.setSelected(false);
    }

    // REFERENCE: Listener methods in SmartHome project SettingsTab and ReportTab
    // classes
    // Represents a listener for adding a creature
    protected class AddCreatureListener extends SaveButtonListener {
        Creature card;
        CardsTab cardsTab;

        // EFFECTS: constructs an AddCreatureListener with a card to modify and a
        // cardsTab to add the card to
        public AddCreatureListener(Creature card, CardsTab cardsTab) {
            super(card);
            this.card = card;
            this.cardsTab = cardsTab;
        }

        // MODIFIES: this, card, cardsTab
        // EFFECTS: sets creature's power, toughness, and abilities based on input
        @Override
        public void actionPerformed(ActionEvent e) {
            super.actionPerformed(e);
            String buttonPressed = e.getActionCommand();
            if (buttonPressed.equals("Add Card")) {
                card.setPower(powerSlider.getValue());
                card.setToughness(toughnessSlider.getValue());
                addAbilities();
                getController().getCollection().addCardToCollection(card);
                cardsTab.clear();
                cardsTab.add(cardsTab.printCards(), BorderLayout.CENTER);
                reset();
            }
        }

        // MODIFIES: card
        // EFFECTS: adds abilities that have their boxes selected
        private void addAbilities() {
            if (flash.isSelected()) {
                card.addAbility(Ability.FLASH);
            }
            if (reach.isSelected()) {
                card.addAbility(Ability.REACH);
            }
            if (vigilance.isSelected()) {
                card.addAbility(Ability.VIGILANCE);
            }
            if (flying.isSelected()) {
                card.addAbility(Ability.FLYING);
            }
            if (deathtouch.isSelected()) {
                card.addAbility(Ability.DEATHTOUCH);
            }
            if (trample.isSelected()) {
                card.addAbility(Ability.TRAMPLE);
            }
        }

    }

}
