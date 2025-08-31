package model;

import org.json.JSONObject;

// represtents a spell card in MTG with type SPELL and effects
public class Spell extends Card {

    private String effects;

    public Spell(String name, int cost, String effects) {
        super(name, cost);
        this.type = Type.SPELL;
        this.effects = effects;
    }

    // getters

    public String getEffects() {
        return effects;
    }

    public void setEffects(String effects) {
        this.effects = effects;
    }

    // REFERENCE: toJson method in the Thingy class in JsonSerializationDemo
    // EFFECTS: returns Spell card as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        json.put("effects", effects);
        return json;
    }

}
