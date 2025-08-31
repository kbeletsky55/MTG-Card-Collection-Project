package ui.tabs;

import javax.swing.JTabbedPane;

import ui.CollectionGUI;

// Represents a DeckTab with two tabs in its sidebar, one where you can
// add a deck, and another where you can view the cards in a specific deck
public class DeckTab extends Tab {

    private JTabbedPane sidebar;
    private AddDeckTab addDeckTab;

    // REQUIRES: controller is the CollectionGUI that holds this tab
    // EFFECTS: creates a DeckTab with one AddDeckTab and one ViewCardsTab
    public DeckTab(CollectionGUI controller) {
        super(controller);

        addDeckTab = new AddDeckTab(controller);
        ViewCardsTab viewCardsTab = new ViewCardsTab(controller);
        sidebar = new JTabbedPane(JTabbedPane.LEFT);

        sidebar.add(addDeckTab, 0);
        sidebar.setTitleAt(0, "Add Deck");

        sidebar.add(viewCardsTab, 1);
        sidebar.setTitleAt(1, "View Cards");

        this.add(sidebar);
    }

    public AddDeckTab getAddDeckTab() {
        return addDeckTab;
    }

}
