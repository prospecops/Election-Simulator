// JsonReader.java

package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Candidate;
import model.Constituency;
import model.Election;
import model.ElectionSimulation;
import model.PoliticalParty; 

// Represents a reader that reads election simulation from JSON data stored in a file
// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class JsonReader {
    private String source;
    private Map<String, PoliticalParty> partyMap; 
    private Map<String, Constituency> constituencyMap; 

    /*
     * EFFECTS: constructs a reader to read form the source file
     */
    public JsonReader(String source) {
        // TODO: Implement method
    }

    /*
     * EFFECTS: reads the election simulation from the file and will return it;
     *  will throw an IOException if there is a error while reading data from the file
     */
    public ElectionSimulation read() throws IOException {
        // TODO: Implement method
        return null;
    }

    /*
     * EFFECTS: reads the source file as a string and returns it
     */
    private String readFile(String source) throws IOException {
        // TODO: Implement method
        return null;
    }

    /*
     * EFFECTS: parses election simulation from JSON object and returns it
     */
    private ElectionSimulation parseElectionSimulation(JSONObject jsonObject) {
        // TODO: Implement method
        return null;
    }

    /*
     * MODIFIES: electionSimulation
     * EFFECTS: parses elections from JSON object and adds them to election simulation
     */
    private void addElections(ElectionSimulation electionSimulation, JSONObject jsonObject) {
        // TODO: Implement method
    }

    /*
     * EFFECTS: parses a single election from JSON and returns it
     */
    private Election parseElection(JSONObject jsonObject) {
        // TODO: Implement method
        return null;
    }

    /*
     * MODIFIES: election
     * EFFECTS: finds the winning party and sets it as the election winner
     */
    private void setWinningParty(Election election, JSONObject jsonObject) {
        // TODO: Implement method
    }

    /*
     * MODIFIES: Election
     * EFFECTS: parses political parties from JSON and adds them to the election
     */
    private void addPoliticalParties(Election election, JSONObject jsonObject) {
        // TODO: Implement method
    }

    /*
     * MODIFIES: Election
     * EFFECTS: parses constituency from JSON and adds them to the election
     */
    private void addConstituencies(Election election, JSONObject jsonObject) {
        // TODO: Implement method
    }

    /*
     * MODIFIES: Constituency
     * EFFECTS: adds political parties to the given constituency
     */
    private void addPoliticalPartiesToConstituency(Constituency constituency, JSONArray politicalPartyNames, 
                                                   Election election) {
        // TODO: Implement method
    }

    /*
     * MODIFIES: Election
     * EFFECTS: parses candidates from JSON and adds them to the election
     */
    private void addCandidates(Election election, JSONObject jsonObject) {
        // TODO: Implement method
    }

    /*
     * EFFECTS: Parses a single candidate from JSON and returns it.
     */
    private Candidate parseCandidate(JSONObject jsonObject, Election election) {
        // TODO: Implement method
        return null;
    }

    /*
     * MODIFIES: PoliticalParty
     * EFFECTS: If the candidate is marked as a winner, adds their constituency to the party's 
     * winning constituencies list.
     */
    private void setWinningCandidate(Candidate candidate) {
        // TODO: Implement method
    }
}
