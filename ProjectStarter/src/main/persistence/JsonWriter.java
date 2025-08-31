package persistence;

import java.io.*;

import org.json.JSONObject;

import model.Collection;

// REFERENCE: JsonWriter class in the JsonSerializationDemo
// This represents the writer which writes the JSON state of the collection to file
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // REFERENCE: JsonWriter method in JsonSerializationDemo
    // EFFECTS: makes a new writer with destination file set to given destination
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // REFERENCE: open method in JsonSerializationDemo
    // MODIFIES: this
    // EFFECTS: opens the writer
    // if the file cannot be opened, throws FileNotFoundException
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // REFERENCE: write method in JsonSerializationDemo
    // MODIFIES: this
    // EFFECTS: writes the JSON representation of the collection to file
    public void write(Collection collection) {
        JSONObject json = collection.toJson();
        saveToFile(json.toString(TAB));
    }

    // REFERENCE: close method in JsonSerializationDemo
    // MODIFIES: this
    // EFFECTS: closes the writer
    public void close() {
        writer.close();
    }

    // REFERENCE: saveToFile method in JsonSerializationDemo
    // MODIFIES: this
    // EFFECTS: writes string to file
    public void saveToFile(String json) {
        writer.print(json);
    }

}
