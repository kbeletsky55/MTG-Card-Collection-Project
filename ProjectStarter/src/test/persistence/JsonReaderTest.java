package persistence;

import java.io.IOException;

import model.Collection;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.*;

// REFERENCE: JsonReaderTest in JsonSerializationDemo
public class JsonReaderTest extends JsonTest {

    @Test
    // REFERENCE: testReaderNonExistentFile in JsonSerializationDemo
    public void testReaderNoFileFound() {
        JsonReader reader = new JsonReader("./data/wrongFileName.json");
        try {
            Collection collection = reader.read();
            fail("Expect IOException");
        } catch (IOException e) {
            // expect this thrown
        }
    }

    @Test
    // REFERENCE: testReaderEmptyWorkRoom in JsonSerializationDemo
    public void testReaderEmptyCollection() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCollection.json");
        try {
            Collection collection = reader.read();
            assertEquals(0, collection.getAllCards().size());
            assertEquals(0, collection.getAllCardNames().size());
            assertEquals(0, collection.getDecks().size());
            assertEquals(0, collection.getAllDeckNames().size());
        } catch (IOException e) {
            fail("Did not expect this exception...");
        }
    }

    @Test
    // REFERENCE: testReaderGeneralWorkRoom in JsonSerializationDemo
    public void testReaderTestCollection() {
        JsonReader reader = new JsonReader("./data/testReaderTestCollection.json");
        try {
            Collection collection = reader.read();
            checkCollection(collection);

        } catch (IOException e) {
            fail("Did not expect this exception...");
        }
    }

}
