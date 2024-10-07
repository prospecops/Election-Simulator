package model;

import java.util.List;
import java.util.ArrayList;


// Represents a political party having a partyName, list of candidates, number of winning
// candidates, total votes received for party and total confidence votes received.
public class PoliticalParty {
    private String partyName;                                   // name of the party
    private List<Candidate> listPartyCandidates;                // list of party candidates
    private int numWinningCandidates;                           // number of winning party candidates
    private int totalPartyVR;                                   // total party votes received
    private int totalPartyCV;                                   // total party confidence votes

    /*
     * REQUIRES: partyName has non-zero in length
     * EFFECTS: name of party is partyName, winning candidates is set to 0,
     * total votes received for party is set to 0, total confidence votes is set to 0,
     * list of candidates is an empty list.
     */
    public PoliticalParty(String partyName){
        this.partyName = partyName;
        listPartyCandidates = new ArrayList<>();
        numWinningCandidates = 0;
        totalPartyVR = 0;
        totalPartyCV = 0;
    }

    /*
     * REQUIRES: candidate and constituency are initialized and listCompetingCandidates does not
     * contain candidate listCompetingConstituencies does not contain constituency
     * MODIFIES: this
     * EFFECTS: adds candidate to listPartyCandidates and constituency to listCompetingConstituencies
     */
    public void addPartyCandidate(Candidate candidate, Constituency constituency){
        // TODO: Initialization logic goes here 
    }

    /*
     * REQUIRES: candidate and constituency are initialized and listCompetingCandidates contains
     * candidate and ListCompetingConstituencies contains constituency
     * MODIFIES: this
     * EFFECTS: removes candidate from listPartyCandidates and constituency from listCompetingConstituencies
     */
    public void removePartyCandidate(Candidate candidate, Constituency constituency){
        // TODO: Initialization logic goes here 
    }

    // getters
    public String getPoliticalPartyName(){
        return partyName;
    }

    public int getNumWinningCandidates(){
        return numWinningCandidates;
    }

    public int getTotalPartyVR(){
        return totalPartyVR;
    }

    public int getTotalPartyCV(){
        return totalPartyCV;
    }

    public List<Candidate> getListPartyCandidates(){
        return listPartyCandidates;
    }

    public void setNumWinningCandidates(int numWinningCandidates){
        // TODO: Initialization logic goes here
    }

    public void setTotalPartyVR(int totalPartyVR){
        // TODO: Initialization logic goes here
    }

    public void setTotalPartyCV(int totalPartyCV){
        // TODO: Initialization logic goes here
    }
}
