package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;

// represents an MTG creature card with (card with type CREATURE) a power, toughness, abilities as well as 
// the regular card qualities of name, colour, and cost
public class Creature extends Card {

    int power; // power is the creature's strength or the amount of damage that it can do
    int toughness; // toughness is the creature's life count or health
    List<Ability> abilities; // different creatures have different abilities

    // EFFECTS: makes a creature card with given name, cost, power and
    // toughness and no abilities or colour
    public Creature(String name, int cost, int power, int toughness) {
        super(name, cost);
        this.type = Type.CREATURE;
        this.power = power;
        this.toughness = toughness;
        this.abilities = new ArrayList<>();
    }

    // getters

    public int getPower() {
        return power;
    }

    public int getToughness() {
        return toughness;
    }

    public List<Ability> getAbilities() {
        return abilities;
    }

    // setters

    public void setPower(int power) {
        this.power = power;
    }

    public void setToughness(int toughness) {
        this.toughness = toughness;
    }

    public void setAbilities(List<Ability> abilities) {
        this.abilities = abilities;
    }

    // MODIFIES: this
    // EFFECTS: adds ability to creature's abilities if creature does not already
    // have this ability, returns true if successful, false if not
    public Boolean addAbility(Ability ability) {
        if (!hasAbility(ability)) {
            abilities.add(ability);
            return true;
        }
        return false;
    }

    // EFFECTS: returns true if the creature has this ability
    public Boolean hasAbility(Ability ability) {
        return this.abilities.contains(ability);
    }

    // REFERENCE: toJson method in the Thingy class in JsonSerializationDemo
    // EFFECTS: returns creature card as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        json.put("power", power);
        json.put("toughness", toughness);
        json.put("abilities", abilities);
        return json;
    }

}
