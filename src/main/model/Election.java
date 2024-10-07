package model;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import model.interfaces.CandidateManager;
import model.interfaces.ConstituencyManager;
import model.interfaces.PoliticalPartyManager;

// Represents an election having an election name (year of election is part of name), total number of 
// registered voters, total votes received, list of constituencies, list of political parties, party
// with confidence (confidence is when a party receives a majority of confidence votes) and list of Candidates.
// 
public class Election implements CandidateManager, PoliticalPartyManager, ConstituencyManager{
    private String electionName;                            // name of the election
    private int totalElectionRV;                            // total election registered voters
    private int totalElectionVR;                            // total election votes received
    private List<Constituency> listConstituencies;          // list of constituencies in election
    private List<PoliticalParty> listPoliticalParties;      // list of political parties in election
    private PoliticalParty partyWithConfidence;             // political party with confidence in election
    private List<Candidate> listElectionCandidates;         // list of candidates in election


    /*
     * REQUIRES: electionName has non-zero length
     * EFFECTS: name of election is set to electionName; total number of registered voters and total
     * votes received is set to 0, list of constituencies and list of political parties are empty lists,
     * party with confidence is not set to any party and list of candidates in election is empty.
     */
    public Election(String electionName){
        this.electionName = electionName;
        totalElectionRV = 0;
        totalElectionVR = 0;
        listConstituencies = new ArrayList<>();
        listPoliticalParties = new ArrayList<>();
        partyWithConfidence = null;
        listElectionCandidates = new ArrayList<>();
    }

    /*
     * REQUIRES: an election that has been initialized
     * EFFECTS: returns a list of political parties with the number of winning
     * candidates in each party.
     */
    public List<String> numPoliticalPartiesWinners() {
        return null;
    }
    
    //getters
    public String getElectionName(){
        return electionName;
    }
    
    public int getTotalRegisteredVoters(){
        return totalElectionRV;
    }
    
    public int getTotalElectionVotes(){
        return totalElectionVR;
    }
    
    
    
    public List<Candidate> getListElectionCandidates(){
        // TODO: Initialization logic goes here
        return null;
    }
    
    public PoliticalParty getPoliticalPartyWithConfidence(){
        // TODO: Initialization logic goes here
        return null;   
    }
    
    public void setPoliticalPartyWithConfidence(PoliticalParty partyWithConfidence){
        // TODO: Initialization logic goes here
    }
    /*
    * REQUIRES: constituency is initialized, listConstituencies does not contain constituencie.
    * MODIFIES: this
    * EFFECTS: adds constituency to list of constituency 
    */
    @Override
    public void addConstituency(Constituency constituencie){
        // TODO: Initialization logic goes here 
    }
    
    /*
    * REQUIRES: list constituencies contains constituencie
    * MODIFIES: this
    * EFFECTS: removes constituency from listConstituency
    */
    @Override
    public void removeConstituency(Constituency constituencie){
        // TODO: Initialization logic goes here 
    }
    
    /*
     * EFFECTS: returns list of constituencies
     */
    @Override
    public List<Constituency> getListConstituencies(){
        // TODO: Initialization logic goes here
        return null;
    }

    /*
    * REQUIRES: politicalParty is initialized and listPoliticalParties does not already contain politicalParty
    * MODIFIES: this
    * EFFECTS: adds politicalParty to list of PoliticalParties
    */
    @Override
    public void addPoliticalParty(PoliticalParty politicalParty){
        listPoliticalParties.add(politicalParty);
    }
    
    /*
    * REQUIRES: listPoliticalParties contains politicalParty
    * MODIFIES: this
    * EFFECTS: removes politicalParty from list of PoliticalParties
    */
    @Override
    public void removePoliticalParty(PoliticalParty politicalParty){
        listPoliticalParties.remove(politicalParty);
    }
    
    /*
     * EFFECTS: returns list of candidates
     */
    @Override
    public List<PoliticalParty> getListPoliticalParties(){
        return listPoliticalParties;
    }
    
    /*
    * REQUIRES: Candidate is initialized 
    * MODIFIES: this
    * EFFECTS: adds candidate to list of candidates
    */
    @Override
    public void addCandidate(Candidate candidate) {
        listElectionCandidates.add(candidate);
    }
    
    /*
    * REQUIRES: Candidate is initialized 
    * MODIFIES: this
    * EFFECTS: removes candidate from list of Constituencys
    */
    @Override
    public void removeCandidate(Candidate candidate) {
        listElectionCandidates.remove(candidate);
    }
    
    /*
    * EFFECTS: returns list of candidates
    */
    @Override
    public List<Candidate> getListCandidates() {
        return listElectionCandidates;
    }

    
}
