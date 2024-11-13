package persistence;

import org.json.JSONObject;

// represents an interface with toJson method
// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public interface Writeable {
    /*
     * EFFECTS: returns this as a JSON object
     */
    JSONObject toJson();

}
