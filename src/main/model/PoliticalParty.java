package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

import java.util.ArrayList;


// Represents a political party having a partyName, list of candidates, number of winning
// candidates, total votes received for party and total confidence votes received.
public class PoliticalParty implements Writeable {
    private String partyName;                                   // name of the party
    private List<Candidate> listPartyCandidates;                // list of party candidates
    private int numWinningCandidates;                           // number of winning party candidates
    private int totalPartyVR;                                   // total party votes received
    private List<Constituency> constituencysWon;                 // list of constituencys won by political party

    /*
    * REQUIRES: partyName has non-zero in length
    * EFFECTS: name of party is partyName, winning candidates is set to 0,
    * total votes received for party is set to 0, total confidence votes is set to 0,
    * list of candidates is an empty list.
    */
    public PoliticalParty(String partyName) {
        this.partyName = partyName;
        listPartyCandidates = new ArrayList<>();
        numWinningCandidates = 0;
        totalPartyVR = 0;
        constituencysWon = new ArrayList<>();
    }

    /*
    * REQUIRES: partyName has non-zero in length
    * EFFECTS: name of party is partyName, winning candidates is set to 0,
    * total votes received for party is set to 0, total confidence votes is set to 0,
    * list of candidates is an empty list.
    */
    public PoliticalParty(String partyName,int numWinningCandidates, int totalPartyVR) {
        this.partyName = partyName;
        listPartyCandidates = new ArrayList<>();
        this.numWinningCandidates = numWinningCandidates;
        this.totalPartyVR = totalPartyVR;
        constituencysWon = new ArrayList<>();
    }

    /*
    * REQUIRES: candidate and constituency are initialized and listCompetingCandidates contains
    * candidate and ListCompetingConstituencies contains constituency
    * MODIFIES: this
    * EFFECTS: removes candidate from listPartyCandidates and constituency from listCompetingConstituencies
    */
    public void addWinningConstituency(Constituency winningConstituency) {
        constituencysWon.add(winningConstituency);
    }

    // getters
    public String getPoliticalPartyName() {
        return partyName;
    }

    public int getNumWinningCandidates() {
        return numWinningCandidates;
    }

    public int getTotalPartyVR() {
        return totalPartyVR;
    }
    
    public List<Constituency> getListConstituencyWon() {
        return constituencysWon;
    }

    public List<Candidate> getListPartyCandidates() {
        return listPartyCandidates;
    }

    public void setNumWinningCandidates() {
        this.numWinningCandidates = constituencysWon.size();
    }

    public void setNumWinningCandidates(int winningCandidates) {
        this.numWinningCandidates = winningCandidates;
    }

    public void clearConstituencysWon() {
        constituencysWon.clear();
    }

    public void addCandidateToParty(Candidate candidate) {
        listPartyCandidates.add(candidate);
    }

    public void setTotalPartyVR(int votes) {
        this.totalPartyVR = votes;
    }

    /*
    * REQUIRES: votes are a valid number
    * MODIFIFES: class variable totalPartyVR
    * EFFECTS: Increases total party VR by amount
    */
    public void increaseTotalPartyVR(int votes) {
        int partyVotes = totalPartyVR + votes;
        setTotalPartyVR(partyVotes);
    }

    /*
     * EFFECTS: puts political party name, num winning candidates, total party votes, party candidates 
     *           party constituencies won. returns json object
     */
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("political party name", partyName);
        json.put("number winning candidates", numWinningCandidates);
        json.put("total party votes received", getTotalPartyVR());
        json.put("party candidates", partyCandidatesToJson());
        json.put("party constituencies won", partyConstituenciesWonToJson());

        return json;
    } 

    /*
    * EFFECTS: returns party candidates names in this election as a JSON array
    */
    private JSONArray partyCandidatesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Candidate partyCandidate: listPartyCandidates) {
            jsonArray.put(partyCandidate.getCandidateName());
        }
        return jsonArray;
    }

    /*
    * EFFECTS: returns partys constituencies won names in this election as a JSON array
    */
    private JSONArray partyConstituenciesWonToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Constituency partyConstituencyWon: constituencysWon) {
            jsonArray.put(partyConstituencyWon.getConstituencieName());
        }
        return jsonArray;
    }

}
