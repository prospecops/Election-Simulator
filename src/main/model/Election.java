package model;
import java.util.ArrayList;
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
    * REQUIRES: constituency is initialized, listConstituencies does not contain constituencie with same name
    * MODIFIES: this
    * EFFECTS: adds constituency to list of constituency and return true if successful
    */
    @Override
    public boolean addConstituency(Constituency Constituency){
        return false;
    }
    
    
    /*
    * REQUIRES: list constituencies contains constituency
    * MODIFIES: this
    * EFFECTS: removes constituency from listConstituency
    */
    @Override
    public void removeConstituency(Constituency constituency){
        listConstituencies.remove(constituency);
    }
    

    /*
     * REQUIRES: Index is valid string representation of an interger >= 0
     * EFFECTS: returns the constituency at the specified index or Null if the specified index is invalid or not in range
     */
    public Constituency getConstituencyByIndex(String index) {
        return null;
    }
    

    @Override
    public List<Constituency> getListConstituencies(){
        return listConstituencies;
    }

    /*
     * EFFECTS: returns a list of the constituency names in the election with a number at the beginning indicating their index.
     */
    public List<String> getListConstituenciesNames(){
        return null;
    }

    /*
    * REQUIRES: political party is initialized, listpolitical partys does not contain political party with same name
    * MODIFIES: this
    * EFFECTS: adds political party to list of political partys and returns true if successful
    */
    @Override
    public boolean addPoliticalParty(PoliticalParty politicalParty) {
        return false;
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
     * REQUIRES: Index is valid string representation of an interger >= 0
     * EFFECTS: returns the political party at the specified index or Null if the specified index is invalid or not in range
     */
    public PoliticalParty getPoliticalPartyByIndex(String index) {
        return null;
    }
    
    
    /*
     * EFFECTS: returns list of candidates
     */
    @Override
    public List<PoliticalParty> getListPoliticalParties(){
        return listPoliticalParties;
    }
    

    /*
     * EFFECTS: returns a list of the Political Party names in the election with a number at the beginning indicating their index.
     */
    public List<String> getListPoliticalPartyNames(){
        return null;
    }
    
    /*
    * REQUIRES: candidate is initialized, listcandidates does not contain candidate with same name
    * MODIFIES: this
    * EFFECTS: adds candidate to list of candidates and returns true if successful
    */
    @Override
    public boolean addCandidate(Candidate candidate) {
        return false;
    }
    
    /*
    * REQUIRES: listCandidates contains candidate
    * MODIFIES: this
    * EFFECTS: removes candidate from listCandidates
    */
    @Override
    public void removeCandidate(Candidate candidate) {
        listElectionCandidates.remove(candidate);
    }

    /*
     * REQUIRES: Index is valid string representation of an interger >= 0
     * EFFECTS: returns the candidate at the specified index or Null if the specified index is invalid or not in range
     */
    public Candidate getCandidateByIndex(String index) {
        return null;
    }
    
    /*
    * EFFECTS: returns list of candidates
    */
    @Override
    public List<Candidate> getListCandidates() {
        return listElectionCandidates;
    }

    /*
     * EFFECTS: returns a list of the candidates names in the election with a number at the beginning indicating their index.
     */
    public List<String> getListCandidateNames(){
        return null;
    }


    /*
     * EFFECTS: returns a list of the candidates names in the election with a number at the beginning indicating their index.
     */
    public List<String> getCandidateInfo(){
        return null;
    
}
