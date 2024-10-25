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
        this.source = source;
        this.partyMap = new HashMap<>();
        this.constituencyMap = new HashMap<>();
    }

    /*
     * EFFECTS: reads the election simulation from the file and will return it;
     *  will throw an IOException if there is a error while reading data from the file
     */
    public ElectionSimulation read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseElectionSimulation(jsonObject);
    }

    /*
     * EFFECTS: reads the source file as a string and returns it
     */
    private String readFile(String source) throws IOException {
        StringBuilder contenStringBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contenStringBuilder.append(s));
        }
        return contenStringBuilder.toString();
    }

    /*
     * EFFECTS: parses election simulation from JSON object and returns it
     */
    private ElectionSimulation parseElectionSimulation(JSONObject jsonObject) {
        String simulationName = jsonObject.getString("simulation name");
        ElectionSimulation es = new ElectionSimulation(simulationName);
        addElections(es, jsonObject);
        return es;
    }

    /*
     * MODIFIES: electionSimulation
     * EFFECTS: parses elections from JSON object and adds them to election simulation
     */
    private void addElections(ElectionSimulation electionSimulation, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("election");
        for (Object electionObj : jsonArray) {
            JSONObject electionJson = (JSONObject) electionObj;
            Election election = parseElection(electionJson);
            electionSimulation.addElection(election);
        }
    }

    /*
     * EFFECTS: parses a single election fromJSON and returns it
     */
    private Election parseElection(JSONObject jsonObject) {
        String electionName = jsonObject.getString("election name");
        Election election = new Election(electionName);
        election.setElectionStatus(jsonObject.getString("election status"));
        election.setTotalElectionVR(jsonObject.getInt("total election votes received"));
        addPoliticalParties(election, jsonObject);
        addConstituencies(election, jsonObject);
        addCandidates(election, jsonObject);
        if (election.getElectionStatus().equals("Winner")) {
            setWinningParty(election, jsonObject);
        }
        return election;
    }

    /*
     * MODIFIES: election
     * EFFECTS: finds the winning party and sets it as the election winner
     */
    private void setWinningParty(Election election, JSONObject jsonObject) {
        Object winningPartyObj = jsonObject.get("winning political party");
        String winningPartyName = (String) winningPartyObj;
        PoliticalParty winningParty = partyMap.get(winningPartyName);
        election.setWinningParty(winningParty);
    }

    /*
    * MODIFIES: Election
    * EFFECTS: parses political parties from JSON and adds them to the election
    */
    private void addPoliticalParties(Election election, JSONObject jsonObject) {
        JSONArray politicalPartiesArray = jsonObject.getJSONArray("political partys");
        for (Object partyObj : politicalPartiesArray) {
            JSONObject partyJson = (JSONObject) partyObj;

            String partyName = partyJson.getString("political party name");
            int numWinningCandidates = partyJson.getInt("number winning candidates");
            int totalVotesReceived = partyJson.getInt("total party votes received");

            PoliticalParty party = new PoliticalParty(partyName, numWinningCandidates, totalVotesReceived);
            election.addPoliticalParty(party);
            partyMap.put(partyName, party);
        }
    }

    /*
    * MODIFIES: Election
    * EFFECTS: parses constituency from JSON and adds them to the election
    */
    private void addConstituencies(Election election, JSONObject jsonObject) {
        JSONArray constituenciesArray = jsonObject.getJSONArray("constituencies");

        for (Object constituencyObj : constituenciesArray) {
            JSONObject constituencyJson = (JSONObject) constituencyObj;
            Constituency constituency = new Constituency(constituencyJson.getString("constituency name"));
            election.addConstituency(constituency);
            constituencyMap.put(constituency.getConstituencieName(), constituency);

            JSONArray politicalPartyNames = constituencyJson.getJSONArray("constituency political partys");
            addPoliticalPartiesToConstituency(constituency, politicalPartyNames, election);
        }
    }

    /*
    * MODIFIES: Constituency
    * EFFECTS: adds political parties to the given constituency
    */
    private void addPoliticalPartiesToConstituency(Constituency constituency, JSONArray politicalPartyNames, 
                Election election) {
        for (Object partyNameObj : politicalPartyNames) {
            String partyName = (String) partyNameObj;
            PoliticalParty party = partyMap.get(partyName);
            constituency.addTolistConstituencyPoliticalPartys(party);

        }
    }

    /*
    * MODIFIES: Election
    * EFFECTS: parses candidates from JSON and adds them to the election
    */
    private void addCandidates(Election election, JSONObject jsonObject) {
        JSONArray candidatesArray = jsonObject.getJSONArray("candidates");

        for (Object obj : candidatesArray) {
            JSONObject candidateJson = (JSONObject) obj;
            Candidate candidate = parseCandidate(candidateJson, election);

            election.addCandidate(candidate);
            if (candidate.getCandidateWinningStatus().equals("Winner")) {
                setWinningCandidate(candidate);
            }
        }
    }

    /*
    * EFFECTS: Parses a single candidate from JSON and returns it.
    */
    private Candidate parseCandidate(JSONObject jsonObject, Election election) {
        String name = jsonObject.getString("candidate name");
        String partyName = jsonObject.getString("political party");
        String constituencyName = jsonObject.getString("constituency");
        int votes = jsonObject.getInt("total candidate votes received");
        String status = jsonObject.getString("winning status");

        PoliticalParty party = partyMap.get(partyName);

        Constituency constituency = constituencyMap.get(constituencyName);
        return new Candidate(name, party, constituency, votes, status);
    }


    /*
    * MODIFIES: PoliticalParty
    * EFFECTS: If the candidate is marked as a winner, adds their constituency to the party's 
    * winning constituencies list.
    */
    private void setWinningCandidate(Candidate candidate) {
        Constituency constituency = candidate.getCandidateConstituency();
        PoliticalParty party = candidate.getCandidatePoliticalParty();
        party.addWinningConstituency(constituency);
        constituency.setConstituencyWinner(candidate);
    }
}