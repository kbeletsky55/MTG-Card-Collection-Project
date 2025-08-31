package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;

import persistence.Writable;

// represents a Magic the Gathering card with a name, colour, type and cost
public abstract class Card implements Writable {

    protected String name;
    protected List<Colour> colour; // MTG cards can be multicoloured, hence the list
    protected Type type;
    protected int cost;

    // REQUIRES: 0 < mana cost <= 16, name is not a null string
    // EFFECTS: sets card to given name and mana cost that is colourless (this is
    // also possible in MTG)
    public Card(String name, int cost) {
        this.name = name;
        this.cost = cost;
        this.colour = new ArrayList<>();
    }

    // getters

    public String getName() {
        return name;
    }

    public List<Colour> getColour() {
        return colour;
    }

    public Type getType() {
        return type;
    }

    public int getCost() {
        return cost;
    }

    // setters

    public void setName(String name) {
        this.name = name;
    }

    public void setColour(List<Colour> colour) {
        this.colour = colour;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    // EFFECTS: returns true if the card is of colour c, false if not
    public Boolean isColour(Colour colour) {
        return this.colour.contains(colour);
    }

    // EFFECTS: returns true if name contains given string, accepts all lowercase
    // (missing capitals)
    public Boolean nameContains(String search) {
        if (name.toLowerCase().contains(search.toLowerCase())) {
            return true;
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: adds given colour to the card's list of colours if is not already
    // this colour
    public void addColour(Colour colour) {
        if (!isColour(colour)) {
            this.colour.add(colour);
        }
    }

    // EFFECTS: returns true if the card has the given mana cost
    public Boolean costEqualTo(int cost) {
        return this.cost == cost;
    }

    // EFFECTS: returns the general parts of a card as a JSONObject
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("cost", cost);
        json.put("colour", colour);
        json.put("type", type);
        return json;
    }

}
