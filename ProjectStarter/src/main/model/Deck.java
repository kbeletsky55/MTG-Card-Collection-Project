package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// represents a deck of cards in MTG which has a name and cards in it
public class Deck implements Writable {

    String name;
    List<Card> cards;

    // EFFECTS: constructs a deck of cards with a name no cards in it yet
    public Deck(String name) {
        this.name = name;
        this.cards = new ArrayList<>();
    }

    // getters

    public String getName() {
        return name;
    }

    // EFFECTS: returns cards and logs as event
    public List<Card> getCards() {
        EventLog.getInstance().logEvent(new Event("Viewed cards in " + name + " deck"));
        return cards;
    }

    // setters

    public void setName(String name) {
        this.name = name;
    }

    // MODIFIES: this
    // EFFECTS: adds given card to this deck if it is not in the deck already
    // returns true if adding the card is successful
    // returns false if the card is already in the deck, and does not add card
    // logs as event
    public Boolean addCard(Card card) {
        if (!cards.contains(card)) {
            if (card.getType().equals(Type.CREATURE)) {
                EventLog.getInstance()
                        .logEvent(new Event("Added Creature card " + card.getName() + " to " + name + " deck"));
            } else {
                EventLog.getInstance()
                        .logEvent(new Event("Added Spell card " + card.getName() + " to " + name + " deck"));
            }
            cards.add(card);
            return true;
        }
        return false;
    }

    // EFFECTS: looks through the cards in the deck and returns all the colours of
    // the cards,
    // if there are no cards in the deck, returns null
    // if the cards are colourless, returns empty list
    public List<Colour> getDeckColour() {
        if (cards.isEmpty()) {
            return null;
        }
        List<Colour> colourList = new ArrayList<>();
        for (Card card : cards) {
            for (Colour colour : card.getColour()) {
                if (!colourList.contains(colour)) {
                    colourList.add(colour);
                }
            }
        }
        return colourList;
    }

    // EFFECTS: looks through the deck, and returns all the cards in the deck that
    // have the given
    // search in their name
    // if there are no cards in the deck that match, returns the empty list
    public List<Card> searchDeck(String search) {
        List<Card> cardsWithName = new ArrayList<>();
        for (Card card : cards) {
            if (card.nameContains(search)) {
                cardsWithName.add(card);
            }
        }
        return cardsWithName;
    }

    // EFFECTS: returns the number of cards in the deck
    public int getNumCards() {
        return cards.size();
    }

    // REFERENCE: toJson method in the Thingy class in JsonSerializationDemo
    // EFFECTS: returns deck as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", name);
        JSONArray cardsToJson = new JSONArray();
        for (Card card : cards) {
            if (card instanceof Creature) {
                cardsToJson.put(((Creature) card).toJson());
            } else {
                cardsToJson.put(((Spell) card).toJson());
            }
        }
        jsonObject.put("cards", cardsToJson);
        return jsonObject;
    }

}
