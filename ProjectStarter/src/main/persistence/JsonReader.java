package persistence;

import model.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.*;

// REFERENCE: this class is based on the JsonReader class in the JsonSerializationDemo
// Represents a reader of JSON files of the collection
public class JsonReader {
    private String source;

    // REFERENCE: based on JsonReader constructor in JsonSerializationDemo
    // EFFECTS: constructs a JSON reader to read from a source file
    public JsonReader(String source) {
        this.source = source;
    }

    // REFERENCE: based on read method in JsonSerializationDemo
    // EFFECTS: reads the collection from file and returns it
    // if an error occurs while reading the file, throws IOException
    public Collection read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseCollection(jsonObject); // stub
    }

    // REFERENCE: readFile method in JsonSerializationDemo
    // EFFECTS: reads file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source))) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // REFERENCE: parseWorkRoom in JsonSerializationDemo
    // EFFECTS: parses the collection for JSON object and returns it
    private Collection parseCollection(JSONObject jsonObject) {
        Collection collection = new Collection();
        addCardsAndDecks(collection, jsonObject);
        return collection;
    }

    // REFERENCE: addThingies in JsonSerializationDemo
    // MODIFIES: collection
    // EFFECTS: parses cards and decks from JSON object and add to the collection
    private void addCardsAndDecks(Collection collection, JSONObject jsonObject) {
        JSONArray jsonArrayCards = jsonObject.getJSONArray("cards");
        JSONArray jsonArrayDecks = jsonObject.getJSONArray("decks");
        for (Object json : jsonArrayCards) {
            JSONObject nextCard = (JSONObject) json;
            addCardObjectToCollection(collection, nextCard);
        }
        for (Object json : jsonArrayDecks) {
            JSONObject nextDeck = (JSONObject) json;
            addDeckObject(collection, nextDeck);
        }
    }

    // MODIFIES: collection
    // EFFECTS: adds the card found by parsing to the collection
    private void addCardObjectToCollection(Collection collection, JSONObject jsonCardObject) {

        collection.addCardToCollection(makeCardObject(jsonCardObject));

    }

    // EFFECTS: makes a card object from parsing JSON file and returns the card
    private Card makeCardObject(JSONObject jsonCardObject) {
        String name = jsonCardObject.getString("name");
        int cost = jsonCardObject.getInt("cost");
        List<Colour> colour = new ArrayList<>();
        JSONArray colourArray = jsonCardObject.getJSONArray("colour");
        for (Object object : colourArray) {
            colour.add(Colour.valueOf(object.toString()));
        }

        if (Type.valueOf(jsonCardObject.getString("type")).equals(Type.CREATURE)) {
            return makeCreatureObject(name, cost, colour, jsonCardObject);
        }
        return makeSpellObject(name, cost, colour, jsonCardObject);
    }

    // EFFECTS: makes a creature card object from parsing JSON file and returns the
    // creature
    private Creature makeCreatureObject(String name, int cost, List<Colour> colour, JSONObject jsonCardObject) {
        int power = jsonCardObject.getInt("power");
        int toughness = jsonCardObject.getInt("toughness");
        Creature newCreature = new Creature(name, cost, power, toughness);
        newCreature.setColour(colour);
        List<Ability> abilities = new ArrayList<>();
        JSONArray abilityArray = jsonCardObject.getJSONArray("abilities");
        for (Object object : abilityArray) {
            abilities.add(Ability.valueOf(object.toString()));
        }
        newCreature.setAbilities(abilities);
        return newCreature;
    }

    // EFFECTS: makes a spell card object from parsing JSON file and returns that
    // spell
    private Spell makeSpellObject(String name, int cost, List<Colour> colour, JSONObject jsonCardObject) {
        String effects = jsonCardObject.getString("effects");
        Spell newSpell = new Spell(name, cost, effects);
        newSpell.setColour(colour);
        return newSpell;
    }

    // MODIFIES: collection
    // EFFECTS: makes a deck object from parsing JSON file and adds to collection
    private void addDeckObject(Collection collection, JSONObject jsonDeckObject) {
        String name = jsonDeckObject.getString("name");
        List<Card> cardsInDeck = new ArrayList<>();
        JSONArray jsonCardsInDeck = jsonDeckObject.getJSONArray("cards");
        for (Object json : jsonCardsInDeck) {
            JSONObject nextCard = (JSONObject) json;
            cardsInDeck.add(makeCardObject(nextCard));
        }
        Deck newDeck = new Deck(name);
        for (Card card : cardsInDeck) {
            newDeck.addCard(card);
        }
        collection.addDeck(newDeck);
    }

}
