package persistence;

import org.json.JSONObject;
import model.ElectionSimulation;
import java.io.*;

// Represents a writer that writes a JSON representation of election simulation to file
// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    public JsonWriter(String destination) {
        this.destination = destination;
    }

    /*
     * MODIFIES: this
     * EFFECTS: opens writer, will throw a file not found exception if destination file cannot be opened for writing
     */
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    /*
     * MODIFIES: this
     * EFFECTS: writes a json representation of election simulation to file
     */
    public void write(ElectionSimulation electionSimulation) {
        if (electionSimulation == null) {
            throw new IllegalArgumentException("ElectionSimulation instance is null.");
        }
        JSONObject json = electionSimulation.toJson();
        savetoFile(json.toString(TAB));
    }

    /*
     * MODIFIES: this
     * EFFECTS: closes writer
     */
    public void close() {
        writer.close();
    }

    /*
     * MODIFIES: this
     * EFFECTS: wites string to json file
     */
    private void savetoFile(String json) {
        writer.print(json);
    }
}
