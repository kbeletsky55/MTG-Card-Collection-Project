package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// a Collection represents a user's personal collection, including:
//    * all the cards that a user has added 
//        this "general" section of the collection contains all the cards that are in the decks,
//        and have been added anywhere to the program
//        there may also be cards that are in the general collection that are not in any decks
//    * all the decks that the user has created (different decks may contain the same cards)
//        there are no cards in any deck that are not in the general collection section (for
//        testing purposes, this may not hold)
public class Collection implements Writable {

    List<Card> cardCollection;
    List<Deck> decks;

    // EFFECTS: makes a new collection with no decks and no cards added
    public Collection() {
        this.cardCollection = new ArrayList<>();
        this.decks = new ArrayList<>();
    }

    // getters

    public List<Card> getAllCards() {
        return cardCollection;
    }

    public List<Deck> getDecks() {
        return decks;
    }

    // MODIFIES: this
    // EFFECTS: adds given deck to the deck list and logs as event
    public void addDeck(Deck deck) {
        EventLog.getInstance().logEvent(new Event("Added " + deck.getName() + " deck to Collection"));
        decks.add(deck);
    }

    // MODIFIES: this
    // EFFECTS: adds a new card to the general collection, but not to any decks, and
    // logs as event
    public void addCardToCollection(Card card) {
        if (card.getType().equals(Type.CREATURE)) {
            EventLog.getInstance().logEvent(new Event("Added Creature card " + card.getName() + " to Collection"));
        } else {
            EventLog.getInstance().logEvent(new Event("Added Spell card " + card.getName() + " to Collection"));
        }
        cardCollection.add(card);
    }

    // MODIFIES: the given deck
    // EFFECTS: adds given card to given deck as well as to the general collection
    // section for cards if it is not already there
    public void addCardToDeck(Card card, Deck deck) {
        if (!cardCollection.contains(card)) {
            addCardToCollection(card);
        }
        deck.addCard(card);
    }

    // EFFECTS: returns a list of all card names in the regular collection
    // if there are no cards in the collection, returns an empty list
    public List<String> getAllCardNames() {
        List<String> cardNameList = new ArrayList<>();
        for (Card card : cardCollection) {
            cardNameList.add(card.getName());
        }
        return cardNameList;
    }

    // EFFECTS: returns a list of all deck names
    // if there are no decks in the collection, returns an empty list
    public List<String> getAllDeckNames() {
        List<String> deckNameList = new ArrayList<>();
        for (Deck deck : decks) {
            deckNameList.add(deck.getName());
        }
        return deckNameList;
    }

    // EFFECTS: searches the collection for a card that has matches to the given
    // name and returns a list of cards that have matches
    public List<Card> searchCollection(String name) {
        List<Card> cardMatches = new ArrayList<>();
        for (Card card : cardCollection) {
            if (card.nameContains(name)) {
                cardMatches.add(card);
            }
        }
        return cardMatches;
    }

    // REFERENCE: toJson method in WorkRoom class in JsonSerializationDemo
    // EFFECTS: returns the collection as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("cards", cardsToJson());
        json.put("decks", decksToJson());
        return json;
    }

    // REFERENCE: thingiesToJson method in WorkRoom class in JsonSerializationDemo
    // EFFECTS: returns cards in the collection as a JSON array
    private JSONArray cardsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Card card : cardCollection) {
            if (card instanceof Creature) {
                jsonArray.put(((Creature) card).toJson());
            } else {
                jsonArray.put(((Spell) card).toJson());
            }
        }
        return jsonArray;
    }

    // REFERENCE: thingiesToJson method in WorkRoom class in JsonSerializationDemo
    // EFFECTS: returns decks in the collection as a JSON array
    private JSONArray decksToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Deck deck : decks) {
            jsonArray.put(deck.toJson());
        }
        return jsonArray;
    }

}
