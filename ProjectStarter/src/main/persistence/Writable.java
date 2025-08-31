package persistence;

import org.json.JSONObject;

// REFERENCE: This interface is the same as the JsonSerializationDemo's Writable interface
// Interface for classes that are writable to a JSON object
public interface Writable {
    // EFFECTS: returns this as a JSON object
    JSONObject toJson();
}
