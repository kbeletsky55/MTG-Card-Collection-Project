package ui.tabs;

import ui.CollectionGUI;

import javax.swing.*;

import model.Creature;
import model.Spell;

import java.awt.*;

// REFERENCE: Tab class in SmartHome project
// Tab represents a tab in the sidebar of the GUI
public abstract class Tab extends JPanel {

    private final CollectionGUI controller;

    // REFERENCE: Tab constructor in Tab in SmartHome project
    // REQUIRES: controller is the CollectionGUI that holds this tab
    public Tab(CollectionGUI controller) {
        this.controller = controller;
    }

    // REFERENCE: formatButtonRow method in SmartHome project
    // EFFECTS: creates row with button and returns it
    public JPanel formatButtonRow(JButton button) {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        panel.add(button);

        return panel;
    }

    // EFFECTS: returns CollectionGUI controller for the tab
    public CollectionGUI getController() {
        return controller;
    }

    // EFFECTS: returns all creature details in string form
    public String printCreature(Creature creature) {

        String newLine = "\n";
        String name = "Name: " + creature.getName() + newLine;
        String colour = "Colour: " + creature.getColour() + newLine;
        String cost = "Cost: " + creature.getCost() + newLine;
        String powerToughness = "Power/Toughness: " + creature.getPower() + "/" + creature.getToughness() + newLine;
        String abilities = "Abilties: " + creature.getAbilities() + newLine;

        return name.concat(colour).concat(cost).concat(powerToughness).concat(abilities).concat(newLine);
    }

    // EFFECTS: returns all spell details in string form
    public String printSpell(Spell spell) {

        String newLine = "\n";
        String name = "Name: " + spell.getName() + newLine;
        String colour = "Colour: " + spell.getColour() + newLine;
        String cost = "Cost: " + spell.getCost() + newLine;
        String effects = "Effects: " + spell.getEffects() + newLine;

        return name.concat(colour).concat(cost).concat(effects).concat(newLine);
    }
}
