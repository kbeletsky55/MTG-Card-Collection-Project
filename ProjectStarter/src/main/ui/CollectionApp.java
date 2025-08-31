package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Ability;
import model.Card;
import model.Collection;
import model.Colour;
import model.Creature;
import model.Deck;
import model.Spell;
import persistence.JsonReader;
import persistence.JsonWriter;

// REFERENCE: The code in this class is based on the TellerApp class in the Teller reference project
//    Methods that are based on specific methods from the Teller program will have a reference 
//    written above them specifying which method I based the code off of

// App for a user's Collection
public class CollectionApp {

    private static final String JSON_FILE = "./data/collection.json";
    private Collection collection;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // REFERENCE: based on the TellerApp method and the WorkRoomApp method in
    // JsonSerializationDemo
    // EFFECTS: starts running the program
    public CollectionApp() throws FileNotFoundException {
        jsonWriter = new JsonWriter(JSON_FILE);
        jsonReader = new JsonReader(JSON_FILE);
        runProgram();
    }

    // REFERENCE: based on the runTeller method
    // MODIFIES: this
    // EFFECTS: runs the program and keeps up with user input, and gives option to
    // load previous collection from file
    private void runProgram() {
        boolean programRunning = true;
        String key = null;

        // Card card = new Spell("name", 4, "effects");
        // Spell card2 = card;

        setUp();
        giveLoadOption();

        while (programRunning) {
            showHomescreen();
            key = input.next();
            key = key.toLowerCase();

            if (key.equals("quit")) {
                programRunning = false;
            } else {
                processKey(key);
            }
        }

        System.out.println("\nThank you for visiting your collection!");
    }

    // REFERENCE: based on the processCommand method
    // EFFECTS: processes the user's key input
    public void processKey(String key) {
        if (key.equals("cards")) {
            viewCardNames();
        } else if (key.equals("decks")) {
            viewDeckNames();
        } else if (key.equals("add")) {
            add();
        } else if (key.equals("search")) {
            search();
        } else if (key.equals("save")) {
            saveCollection();
        } else {
            System.out.println("\nSorry, this selection is not an option.");
        }
    }

    // REFERENCE: based on the init method
    // MODIFIES: this
    // EFFECTS: sets up the user's collection as a new collection
    public void setUp() {
        System.out.println("Welcome to your card collection!");

        collection = new Collection();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }

    // REFERENCE: based on the displayMenu method
    // EFFECTS: shows the initial options of the user
    public void showHomescreen() {
        System.out.println("\nTo view all your cards, please enter 'cards'");
        System.out.println("To view all your decks, please enter 'decks'");
        System.out.println("To add a new card or deck to your collection, please enter 'add'");
        System.out.println("To search for a card in your collection to view, please enter 'search'");
        System.out.println("To save your collection, please enter 'save'");
        System.out.println("To quit, type 'quit'");
    }

    // EFFECTS: displays all the names of the cards in the collection and gives
    // option to see all card specs
    public void viewCardNames() {
        String key = "";
        if (collection.getAllCardNames().isEmpty()) {
            System.out.println("\nThere are no cards in your collection yet...");
        } else {
            System.out.println("\nThe names of all your cards are:");
            for (String name : collection.getAllCardNames()) {
                System.out.println(name);
            }

            while (!(key.equals("yes") || key.equals("no"))) {
                System.out.println("\nSee all card specifications? Enter 'yes' or 'no'");
                key = input.next();
                key = key.toLowerCase();
            }
            if (key.equals("yes")) {
                seeAllCardSpecs(collection.getAllCards());
            }
        }
    }

    // EFFECTS: shows the specifications of all cards in given list (prints them out
    // nicely)
    public void seeAllCardSpecs(List<Card> cardsToPrint) {
        for (Card card : cardsToPrint) {
            printCard(card);
        }
    }

    // EFFECTS: displays names of all decks in the collection, gives option to view
    // all names of cards in a deck
    public void viewDeckNames() {
        String key = "";

        if (collection.getDecks().isEmpty()) {
            System.out.println("\nThere have been no decks made yet...");
        } else {
            System.out.println("\nHere are all your deck names:");
            for (String deckName : collection.getAllDeckNames()) {
                System.out.println(deckName);
            }

            while (!(key.equals("yes") || key.equals("no"))) {
                System.out.println("\nView all card names in a deck? Enter 'yes' or 'no'");
                key = input.next();
                key = key.toLowerCase();
            }

            if (key.equals("yes")) {
                displayCardsInDeck();
            }
        }
    }

    // EFFECTS: displays all card names in a deck that matches the name of the user
    // input
    // if no deck is found, allows user to search again
    // if there are no cards in deck, says there are no cards
    public void displayCardsInDeck() {
        String key = "";

        System.out.println("\nPlease enter the name of the deck you would like to see the cards in:");
        key = input.next();

        if (collection.getAllDeckNames().contains(key)) {
            for (Deck deck : collection.getDecks()) {
                if (deck.getName().equals(key)) {
                    showCardNames(deck);
                }
            }
        } else {
            System.out.println("\nThere were no deck names that matched.");
        }
        while (!(key.equals("yes") || key.equals("no"))) {
            System.out.println("\nWould you like to search again? Enter 'yes' or 'no'");
            key = input.next();
            key = key.toLowerCase();
        }

        if (key.equals("yes")) {
            displayCardsInDeck();
        }

    }

    // EFFECTS: prints out the names of all the cards in a deck, if there are no
    // cards, tells user this
    public void showCardNames(Deck deck) {
        if (deck.getCards().isEmpty()) {
            System.out.println("\nSorry, this deck is empty...");
        } else {
            System.out.println("\nThe cards in " + deck.getName() + " are:");
            for (Card card : deck.getCards()) {
                System.out.println(card.getName());
            }
        }
    }

    // REFERENCE: based on the selectAccount method
    // MODIFIES: this
    // EFFECTS: adds a new card or deck to the collection
    public void add() {
        String key = "";

        while (!(key.equals("c") || key.equals("d"))) {
            System.out.println("\nTo add a card to your general collection, enter 'c'");
            System.out.println("To add a deck to your collection, enter 'd'");
            key = input.next();
            key = key.toLowerCase();
        }

        if (key.equals("c")) {
            collection.addCardToCollection(makeCard());
            System.out.println("\nYour new card has been added to the collection!");
        } else {
            collection.addDeck(makeDeck());
            System.out.println("\nYour new deck has been added to the collection!");
        }

    }

    // EFFECTS: makes new card depending on user inputs
    public Card makeCard() {
        String key = "";
        String name;
        int cost;
        List<Colour> colour;

        while (!(key.equals("c") || key.equals("s"))) {
            System.out.println("\nTo add a creature card, enter 'c'");
            System.out.println("To add a spell card, enter 's'");
            key = input.next();
            key = key.toLowerCase();
        }

        System.out.println("\nPlease enter a name for your card:");
        name = input.next();

        System.out.println("\nPlease enter the mana cost for your card:");
        cost = input.nextInt();

        colour = addColours(new ArrayList<Colour>());

        if (key.equals("c")) {
            return makeCreature(name, cost, colour);
        } else {
            return makeSpell(name, cost, colour);
        }
    }

    // MODIFIES: selectedColours
    // EFFECTS: displays options of colours to add, then passes list of colours
    // elsewhere to add colours or not
    public List<Colour> addColours(List<Colour> selectedColours) {

        System.out.println("\nPlease enter the card colour:");
        if (!selectedColours.contains(Colour.BLACK)) {
            System.out.println("To add black, enter 'black'");
        }
        if (!selectedColours.contains(Colour.BLUE)) {
            System.out.println("To add blue, enter 'blue'");
        }
        if (!selectedColours.contains(Colour.GREEN)) {
            System.out.println("To add green, enter 'green'");
        }
        if (!selectedColours.contains(Colour.RED)) {
            System.out.println("To add red, enter 'red'");
        }
        if (!selectedColours.contains(Colour.WHITE)) {
            System.out.println("To add white, enter 'white'");
        }
        if (selectedColours.isEmpty()) {
            System.out.println("For a colourless card, enter 'c'");
        }

        return handleColourReturn(selectedColours);

    }

    // MODIFIES: selectedColours
    // EFFECTS: based on user input, decides whether to add colour or not
    // adds colour if colour is picked, otherwise if colourless is chosen,
    // does not give card any colours, returns final card with all colours
    // gives user option to add another colour to the card
    public List<Colour> handleColourReturn(List<Colour> selectedColours) {
        String key = "";

        key = input.next();
        if (!key.equals("c")) {
            addColourToList(selectedColours, key);
        } else {
            return selectedColours;
        }
        return addAnotherColourOption(selectedColours);
    }

    // MODIFIES: selectedColours
    // EFFECTS: adds user's choice of colour to the list
    public void addColourToList(List<Colour> selectedColours, String key) {

        if (key.equals("black")) {
            selectedColours.add(Colour.BLACK);
            System.out.println("\nColour added!");
        } else if (key.equals("blue")) {
            selectedColours.add(Colour.BLUE);
            System.out.println("\nColour added!");
        } else if (key.equals("green")) {
            selectedColours.add(Colour.GREEN);
            System.out.println("\nColour added!");
        } else if (key.equals("red")) {
            selectedColours.add(Colour.RED);
            System.out.println("\nColour added!");
        } else if (key.equals("white")) {
            selectedColours.add(Colour.WHITE);
            System.out.println("\nColour added!");
        } else {
            System.out.println("\nThis is not a valid colour.");
        }
    }

    // MODIFIES: selectedColours
    // EFFECTS: gives the option to add another colour
    // if the user chooses to add another colour, adds the colours wanted
    // if the user does not want to add another, returns the original list
    public List<Colour> addAnotherColourOption(List<Colour> selectedColours) {
        String key = "";

        while (!(key.equals("yes") || key.equals("no"))) {
            System.out.println("Would you like to add another colour? Enter 'yes' or 'no'");
            key = input.next();
        }
        if (key.equals("yes")) {
            return addColours(selectedColours);
        } else {
            return selectedColours;
        }
    }

    // EFFECTS: constructs creature card based on user input
    public Card makeCreature(String name, int cost, List<Colour> colour) {

        String key = "";
        Creature card;
        int power;
        int toughness;

        System.out.println("\nPlease enter the power of your creature card:");
        power = input.nextInt();

        System.out.println("\nPlease enter the toughness of your creature card:");
        toughness = input.nextInt();

        card = new Creature(name, cost, power, toughness);
        card.setColour(colour);

        while (!(key.equals("yes") || key.equals("no"))) {
            System.out.println("\nDoes this creature have abilities? Enter 'yes' or 'no'");
            key = input.next();
            key = key.toLowerCase();
        }

        if (key.equals("yes")) {
            displayAddAbilities(card);
        }

        addToDeckOption(card);
        return card;
    }

    // MODIFIES: given card
    // EFFECTS: displays the abilities available to add to card and adds
    // based on user input
    public void displayAddAbilities(Creature card) {

        if (!card.hasAbility(Ability.DEATHTOUCH)) {
            System.out.println("To add Deathtouch, enter 'deathtouch'");
        }
        if (!card.hasAbility(Ability.FLASH)) {
            System.out.println("To add Flash, enter 'flash'");
        }
        if (!card.hasAbility(Ability.FLYING)) {
            System.out.println("To add Flying, enter 'flying'");
        }
        if (!card.hasAbility(Ability.REACH)) {
            System.out.println("To add Reach, enter 'reach'");
        }
        if (!card.hasAbility(Ability.TRAMPLE)) {
            System.out.println("To add Trample, enter 'trample'");
        }
        if (!card.hasAbility(Ability.VIGILANCE)) {
            System.out.println("To add Vigilance, enter 'vigilance'");
        }

        addAbilities(card);
    }

    // MODIFIES: given card
    // EFFECTS: adds abilities to the creature card based on user input
    public void addAbilities(Creature card) {
        String key = "";
        key = input.next();
        key = key.toLowerCase();

        addAbilityIfKeyEquals(key, "deathtouch", Ability.DEATHTOUCH, card);
        addAbilityIfKeyEquals(key, "flash", Ability.FLASH, card);
        addAbilityIfKeyEquals(key, "flying", Ability.FLYING, card);
        addAbilityIfKeyEquals(key, "reach", Ability.REACH, card);
        addAbilityIfKeyEquals(key, "trample", Ability.TRAMPLE, card);
        addAbilityIfKeyEquals(key, "vigilance", Ability.VIGILANCE, card);

        while (!(key.equals("yes") || key.equals("no"))) {
            System.out.println("Would you like to add any other abilities? Enter 'yes' or 'no'");
            key = input.next();
            key = key.toLowerCase();
        }
        if (key.equals("yes")) {
            displayAddAbilities(card);
        }
    }

    // MODIFIES: given creature
    // EFFECTS: if the given key is equal to an ability name, add that ability to
    // the given creature
    // if not, do nothing
    public void addAbilityIfKeyEquals(String key, String abilityName, Ability ability, Creature creature) {
        if (key.equals(abilityName)) {
            creature.addAbility(ability);
            System.out.println("\nAbility added!");
        }
    }

    // MODIFIES: this
    // EFFECTS: gives the user an option to add the newly made card to a deck
    // if the user chooses to add the card to the deck, it will be added to the deck
    // with the same name as the one they enter
    // if the user does not want to add the card to the deck, does nothing
    public void addToDeckOption(Card card) {
        String key = "";

        while (!(key.equals("yes") || key.equals("no"))) {
            System.out.println("\nWould you like to add this card to a deck? Enter 'yes' or 'no'");
            key = input.next();
            key = key.toLowerCase();
        }

        if (key.equals("yes")) {

            if (collection.getDecks().isEmpty()) {
                System.out.println("\nLooks like there are no decks to add to.");

            } else {
                addToDeck(card);
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: displays all the deck names, and then adds card to deck with the
    // name that matches the input, gives option to add to deck again
    public void addToDeck(Card card) {
        String key = "";

        System.out.println("\nHere are the decks that you can add this card to:");
        for (Deck deck : collection.getDecks()) {
            if (!deck.getCards().contains(card)) {
                System.out.println(deck.getName());
            }

        }

        while (!(collection.getAllDeckNames().contains(key))) {
            System.out.println("\nPlease enter the exact name of the deck you would like to add your card to:");
            key = input.next();
        }

        for (Deck deck : collection.getDecks()) {
            if (deck.getName().equals(key)) {
                deck.addCard(card);
                System.out.println("\nCard added!");
            }
        }
        addToDeckAgainOption(card);
    }

    // MODIFIES: this
    // EFFECTS: gives the option to add the given card to a deck again
    // adds card to deck if user chooses to
    public void addToDeckAgainOption(Card card) {
        String key = "";

        while (!(key.equals("yes") || key.equals("no"))) {
            System.out.println("\nAdd this card to another deck? Enter 'yes' or 'no'");
            key = input.next();
            key = key.toLowerCase();
        }

        if (key.equals("yes")) {
            addToDeck(card);
        }
    }

    // EFFECTS: constructs spell card based on user input
    public Card makeSpell(String name, int cost, List<Colour> colour) {
        String effects;
        Spell card;

        System.out.println("\nPlease enter any effects of your spell:");
        effects = input.next();

        card = new Spell(name, cost, effects);
        card.setColour(colour);

        addToDeckOption(card);
        return card;
    }

    // EFFECTS: makes new deck with name provided by user input
    public Deck makeDeck() {
        String key = "";

        while (key.equals("")) {
            System.out.println("\nPlease enter a name for your deck:");
            key = input.next();
        }
        return new Deck(key);
    }

    // EFFECTS: searches for a card name based on user input
    // if a card with the searched for name is in the collection, it returns the
    // card AND its specifics (returns all cards that satisfy search)
    // if there is no such card, returns a message saying so
    public void search() {
        String key;

        System.out.println("\nPlease search for a card by name to see its specifics:");
        key = input.next();

        while (key.equals("")) {
            System.out.println("Please enter a valid search...");
            key = input.next();
        }
        if (!collection.searchCollection(key).isEmpty()) {
            System.out.println("\nHere are all the matches!");
            for (Card card : collection.searchCollection(key)) {
                printCard(card);
            }
        } else {
            System.out.println("\nSorry, there were no matches found.");
        }

        while (!(key.equals("yes") || key.equals("no"))) {
            System.out.println("\nWould you like to search again? Enter 'yes' or 'no'");
            key = input.next();
            key.toLowerCase();
        }

        if (key.equals("yes")) {
            search();
        }
    }

    // EFFECTS: prints the card's information in a nice format
    public void printCard(Card card) {

        System.out.println("\nName: " + card.getName());
        System.out.println("Colour: " + card.getColour());
        System.out.println("Mana cost: " + card.getCost());

        if (card instanceof Creature) {
            printCreatureSpecs((Creature) card);
        } else {
            printSpellSpecs((Spell) card);
        }
    }

    // EFFECTS: prints creature-specific information, including power, toughness,
    // and abilities
    public void printCreatureSpecs(Creature card) {
        System.out.println("Power/Toughness: " + card.getPower() + "/" + card.getToughness());
        System.out.println("Abilities: " + card.getAbilities());
    }

    // EFFECTS: prints spell-specific information, which is its effects
    public void printSpellSpecs(Spell card) {
        System.out.println("Effects: " + card.getEffects());
    }

    // REFERENCE: saveWorkRoom method in JsonSerializationDemo
    // EFFECTS: saves the state of the collection to file
    private void saveCollection() {
        try {
            jsonWriter.open();
            jsonWriter.write(collection);
            jsonWriter.close();
            System.out.println("\nYour collection has been saved to " + JSON_FILE + "!");
        } catch (IOException e) {
            System.out.println("\nCannot write to " + JSON_FILE);
        }
    }

    // REFERENCE: loadWorkRoom method in JsonSerializationDemo
    // MODIFIES: this
    // EFFECTS: loads the workroom from file
    private void loadCollection() {
        try {
            collection = jsonReader.read();
            System.out.println("\nLoaded collection from " + JSON_FILE + "!");
        } catch (IOException e) {
            System.out.println("\nCannot read from " + JSON_FILE);
        }
    }

    // MODIFIES: this
    // EFFECTS: gives user option to load previous collection from file
    private void giveLoadOption() {
        String key = "";

        while (!(key.equals("yes") || key.equals("no"))) {
            System.out.println("Would you like to load your previous collection? \n"
                    + "Please enter 'yes' or 'no'");
            key = input.next();
            key = key.toLowerCase();
        }

        if (key.equals("yes")) {
            loadCollection();
        }
    }

}
