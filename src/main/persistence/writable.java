package persistence;

import org.json.JSONObject;

// source - code structure for data persistence attributed to workroom example provided with phase2.
public interface writable {
    /*
     * EFFECTS: returns this as a JSON object
     */
    JSONObject toJson();

}
