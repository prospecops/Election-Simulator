package persistence;
import org.json.JSONObject;

import model.ElectionSimulation;
import java.io.*;

// Represents a writer that writes a JSON representation of election simulation to file
// source - code structure to save to json file attributed to workroom example provided with phase2.
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    public JsonWriter(String destination) {
        // TODO: Implement method
    }

    /*
     * MODIFIES: this
     * EFFECTS: opens writer, will throw a file not found exception if destination file cannot be opened for writing
     */
    public void open() throws FileNotFoundException {
        // TODO: Implement method
    }

    /*
     * MODIFIES: this
     * EFFECTS: writes a json representation of election simulation to file
     */
    public void write(ElectionSimulation electionSimulation) {
        // TODO: Implement method
    }

    /*
     * MODIFIES: this
     * EFFECTS: closes writer
     */
    public void close() {
        // TODO: Implement method
    }

    /*
     * MODIFIES: this
     * EFFECTS: writes string to json file
     */
    private void savetoFile(String json) {
        // TODO: Implement method
    }
}
