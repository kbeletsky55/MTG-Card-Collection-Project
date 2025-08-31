package ui.tabs;

import java.awt.*;
import java.io.IOException;

import javax.swing.*;

import persistence.JsonReader;
import persistence.JsonWriter;
import ui.CollectionGUI;

// Represents the tab where you can save and load your collection to/from file
public class SaveLoadTab extends Tab {

    private static final String TITLE_TEXT = "Would you like to save or load your collection?";
    private static final String JSON_FILE = "./data/collection.json";

    private JLabel text;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: creates a SaveLoadTab where you can save or load your collection
    public SaveLoadTab(CollectionGUI controller, CardsTab cardsTab, AddDeckTab deckTab) {
        super(controller);
        jsonWriter = new JsonWriter(JSON_FILE);
        jsonReader = new JsonReader(JSON_FILE);

        setLayout(new GridLayout(5, 1));

        this.add(new JPanel());
        placeImage();
        placeText();
        placeButtons(cardsTab, deckTab);

    }

    // REFERENCE: placeGreeting method in HomeTab class in SmartHome project
    // MODIFIES: this
    // EFFECTS: puts text at the top of the console
    private void placeText() {
        text = new JLabel(TITLE_TEXT, JLabel.CENTER);
        text.setSize(WIDTH, HEIGHT / 2);
        this.add(text);
    }

    // REFERENCE: placeHomeButtons method in HomeTab class in SmartHome project
    // MODIFIES: cardsTab, this
    // EFFECTS: creates Save and Load buttons that save and load the collection
    // to/from file
    private void placeButtons(CardsTab cardsTab, AddDeckTab deckTab) {

        JButton saveButton = getSaveButton();
        JButton loadButton = getLoadButton(cardsTab, deckTab);

        JPanel buttonRow = formatButtonRow(saveButton);
        buttonRow.add(loadButton);

        this.add(buttonRow);
    }

    // EFFECTS: creates and returns the save button with the listener
    public JButton getSaveButton() {
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            try {
                jsonWriter.open();
                jsonWriter.write(getController().getCollection());
                jsonWriter.close();
                text.setText("Collection Saved!");
            } catch (IOException exc) {
                text.setText("Could not save to file...");
            }
        });
        return saveButton;
    }

    // MODIFIES: cardsTab, this
    // EFFECTS: creates and returns the load button with the listener
    public JButton getLoadButton(CardsTab cardsTab, AddDeckTab deckTab) {
        JButton loadButton = new JButton("Load");
        loadButton.addActionListener(e -> {
            try {
                getController().setCollection(jsonReader.read());
                cardsTab.clear();
                cardsTab.add(cardsTab.printCards(), BorderLayout.CENTER);
                deckTab.update();
                text.setText("Collection Loaded!");
            } catch (IOException exc) {
                text.setText("Could not load file...");
            }
        });
        return loadButton;
    }

    // REFERENCE: Lab1-PhotoViewer PhotoViewer constructor
    // The link where I got this image is:
    // https://preview.redd.it/what-is-this-symbol-v0-prumqfwu4j3c1
    // .png?auto=webp&s=804c23a90d89afb10d572fa251fd41157b9757a4

    // MODIFIES: this
    // EFFECTS: adds an image to the tab
    public void placeImage() {
        JPanel panel = new JPanel();
        String sep = System.getProperty("file.separator");
        ImageIcon bgImage = new ImageIcon(System.getProperty("user.dir") + sep + "images" + sep + "MTGSymbol.png");
        JLabel background = new JLabel(bgImage);

        panel.add(background);
        this.add(panel);
    }

}
