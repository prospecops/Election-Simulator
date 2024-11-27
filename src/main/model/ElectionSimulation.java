package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

import java.util.ArrayList;

// Represents all elections that have been generated for a simulation.
public class ElectionSimulation implements Writeable {
    private List<Election> listElections; // list of all elections created
    private String simulationName; // the simulation name
    private static ElectionSimulation electionSimulation; // instance of the simulation

    /*
     * REQUIRES: simulationName has non-zero length
     * EFFECTS: listElections is an empty list
     */
    public ElectionSimulation(String simulationName) {
        this.simulationName = simulationName;
        listElections = new ArrayList<>();
    }

    /*
     * REQUIRES: simulationName has non-zero length
     * MODIFIES: this
     * EFFECTS: creates instance of electionSimulation if it's not instantiated
     * before returning it, adds to the event log.
     */
    public static synchronized ElectionSimulation getInstance(String simulationName) {
        if (electionSimulation == null) {
            electionSimulation = new ElectionSimulation(simulationName);
            EventLog.getInstance().logEvent(new Event("Created and named Simulation " + simulationName));
        }
        return electionSimulation;
    }

    /*
     * REQUIRES: election is not null
     * MODIFIES: this
     * EFFECTS: adds election to the electionSimulation and adds creation and addition of election to event log.
     */
    public void addElection(Election election) {
        listElections.add(election);
        EventLog.getInstance()
                .logEvent(new Event("Created and added election " + election.getElectionName() + " to simulation "));

    }

    /*
     * REQUIRES: listElections contains election
     * MODIFIES: this
     * EFFECTS: removes election from listElections
     */
    public void removeElection(Election election) {
        listElections.remove(election);
    }

    // getters
    public String getSimulationName() {
        return simulationName;
    }

    public List<Election> getListElections() {
        return listElections;
    }

    /*
     * MODIFIES: this
     * EFFECTS: removes the election specifiec at the index from the list of
     * elections,
     * returns null if input is invalid or not within range
     */
    public Election getElectionByIndex(String index) {
        try {
            int num = Integer.valueOf(index);

            if (num >= 0 && num < listElections.size()) {
                return listElections.get(num);
            } else {
                return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /*
     * EFFECTS: returns a list of the election names in the simulation
     * with a number at the beginning indicating their index.
     */
    public List<String> getListElectionsNames() {
        List<String> listElectionNames = new ArrayList<>();
        int counter = 0;

        for (Election i : getListElections()) {
            listElectionNames.add(Integer.toString(counter) + " - " + i.getElectionName());
            counter++;
        }
        return listElectionNames;
    }

    public static ElectionSimulation getSimulationInstance() {
        return electionSimulation;
    }

    /*
     * MODIFIES: this
     * EFFECTS: resets the electionSimulation by setting it to null.
     */
    public static void resetInstance() {
        electionSimulation = null;
    }

    /*
     * EFFECTS: puts the simulation name and calls method to put elections into json
     * object. returns json object
     */
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("simulation name", simulationName);
        json.put("election", electionsToJson());
        return json;
    }

    /*
     * EFFECTS: returns elections in this simulation as a JSON array
     */
    private JSONArray electionsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Election election : listElections) {
            jsonArray.put(election.toJson());
        }
        return jsonArray;
    }

}
